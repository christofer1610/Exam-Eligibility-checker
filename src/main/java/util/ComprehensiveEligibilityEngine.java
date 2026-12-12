package util;

import model.ComprehensiveEligibilityResult;
import model.ComprehensiveEligibilityResult.Tier;
import model.Exam;
import model.StudentProfile;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class ComprehensiveEligibilityEngine {

    /**
     * Evaluates a candidate profile against an entire list of exams.
     */
    public static List<ComprehensiveEligibilityResult> evaluateAll(StudentProfile student, List<Exam> exams) {
        List<ComprehensiveEligibilityResult> results = new ArrayList<>();
        if (student == null || exams == null) return results;

        for (Exam exam : exams) {
            results.add(evaluate(student, exam));
        }

        // Sort: ELIGIBLE first, then POSSIBLY_ELIGIBLE, then NOT_ELIGIBLE
        results.sort((a, b) -> {
            int rankA = a.getTier() == Tier.ELIGIBLE ? 1 : (a.getTier() == Tier.POSSIBLY_ELIGIBLE ? 2 : 3);
            int rankB = b.getTier() == Tier.ELIGIBLE ? 1 : (b.getTier() == Tier.POSSIBLY_ELIGIBLE ? 2 : 3);
            if (rankA != rankB) {
                return Integer.compare(rankA, rankB);
            }
            return a.getExam().getExamName().compareToIgnoreCase(b.getExam().getExamName());
        });

        return results;
    }

    /**
     * Evaluates a single candidate profile against a single exam.
     */
    public static ComprehensiveEligibilityResult evaluate(StudentProfile student, Exam exam) {
        ComprehensiveEligibilityResult result = new ComprehensiveEligibilityResult(exam);

        if (student == null || exam == null) {
            result.setTier(Tier.NOT_ELIGIBLE);
            result.addExactReason("Incomplete candidate or examination profile data.");
            return result;
        }

        // 1. Age Determination
        LocalDate cutoffDate = exam.getCutoffLocalDate();
        int currentYear = LocalDate.now().getYear();
        if (cutoffDate == null || cutoffDate.getYear() > currentYear + 2 || cutoffDate.getYear() < currentYear - 5) {
            cutoffDate = LocalDate.of(currentYear, 7, 1);
        }
        int age = student.calculateEffectiveAge(cutoffDate);
        result.setCalculatedAge(age);
        result.setMinAge(exam.getMinAge());

        int maxAllowedAge = exam.getMaxAgeForCategory(student.getCategory());
        result.setMaxAllowedAge(maxAllowedAge);
        result.setCandidateCategory(student.getCategory());

        // Category Relaxation text
        String relText = exam.getCategoryRelaxationText(student.getCategory());
        result.setCategoryRelaxationText(relText);

        boolean ageValid = true;
        if (age < exam.getMinAge()) {
            ageValid = false;
            result.addExactReason("Underage: Candidate age is " + age + " years, but required minimum age as on cutoff date (" + cutoffDate + ") is " + exam.getMinAge() + " years.");
            result.addMissingRequirement("Minimum Age of " + exam.getMinAge() + " years not yet attained (current: " + age + ").");
        } else if (age > maxAllowedAge) {
            ageValid = false;
            result.addExactReason("Overage: Candidate age (" + age + " years) exceeds maximum allowed age limit of " + maxAllowedAge + " years for " + student.getCategory() + " category.");
            result.addMissingRequirement("Upper Age limit exceeded for " + student.getCategory() + " category (Max: " + maxAllowedAge + " years, Candidate: " + age + " years).");
        } else {
            result.addExactReason("Age criteria satisfied: Candidate is " + age + " years old (Allowed range: " + exam.getMinAge() + " - " + maxAllowedAge + " years with " + student.getCategory() + " category quota).");
        }

        // 2. Qualification Hierarchy Check
        int studentQualRank = EligibilityChecker.getQualificationRank(student.getEducationLevel());
        int requiredQualRank = EligibilityChecker.getQualificationRank(exam.getRequiredQualification());
        result.setQualificationComparison("Candidate: " + student.getEducationLevel() + " (Stream: " + student.getDegreeAndStream() + ") vs Required Minimum: " + exam.getRequiredQualification());

        boolean qualValid = true;
        if (studentQualRank < requiredQualRank) {
            qualValid = false;
            result.addExactReason("Educational Qualification below requirement: Exam requires minimum " + exam.getRequiredQualification() + ", while candidate has " + student.getEducationLevel() + ".");
            result.addMissingRequirement("Requires minimum education level of " + exam.getRequiredQualification() + ".");
        } else {
            result.addExactReason("Educational Qualification satisfied: " + student.getEducationLevel() + " meets/exceeds required " + exam.getRequiredQualification() + ".");
        }

        // 3. State & Domicile Check
        boolean isCentral = "Central Govt".equalsIgnoreCase(exam.getGovtType()) || "All India".equalsIgnoreCase(exam.getState());
        boolean isSameState = exam.getState().equalsIgnoreCase(student.getDomicile()) || exam.getState().equalsIgnoreCase(student.getState());
        boolean domicileCaution = false;

        if (isCentral) {
            result.setStateDomicileMatch("Central / All India Post — Open to all Indian citizens regardless of state domicile.");
            result.addExactReason("All-India Eligibility: Central Government position open across all states.");
        } else if (isSameState) {
            result.setStateDomicileMatch("State Native / Domicile Match (" + exam.getState() + ") — Eligible for state category reservation and quotas.");
            result.addExactReason("State Domicile Matched: Candidate qualifies for " + exam.getState() + " state-level examination reservation.");
        } else {
            domicileCaution = true;
            result.setStateDomicileMatch("Other State (" + exam.getState() + ") — Open under General Category / Out-of-State quota subject to local language proficiency.");
            result.addExactReason("Out-of-State Candidate: Eligible under Open / General Category quota for " + exam.getState() + " exams; local state reservations may not apply.");
        }

        // 4. Physical Requirements (where applicable)
        boolean physicalCaution = false;
        boolean physicalDisqualified = false;

        int reqMaleH = exam.getMinHeightMale();
        int reqFemaleH = exam.getMinHeightFemale();
        if (reqMaleH > 0 || reqFemaleH > 0) {
            int candidateH = student.getHeightCm();
            boolean isFemale = "Female".equalsIgnoreCase(student.getGender());
            int targetH = isFemale ? reqFemaleH : reqMaleH;

            if (candidateH > 0 && targetH > 0) {
                if (candidateH < targetH) {
                    physicalDisqualified = true;
                    result.addExactReason("Physical Height shortfall: Candidate height is " + candidateH + " cm, required minimum is " + targetH + " cm.");
                    result.addMissingRequirement("Physical Standard: Minimum height " + targetH + " cm required (Current: " + candidateH + " cm).");
                } else {
                    result.addSpecialRequirementAnalysis("Physical standard satisfied: Height " + candidateH + " cm meets minimum requirement of " + targetH + " cm.");
                }
            } else if (targetH > 0) {
                physicalCaution = true;
                result.addSpecialRequirementAnalysis("Physical standard verification required: Minimum height standard is " + targetH + " cm for " + (isFemale ? "Female" : "Male") + " candidates.");
            }
        }

        // 5. Typing & Licence & Stream Requirements
        boolean typingCaution = false;
        if (exam.isRequiresTyping()) {
            if ("None".equalsIgnoreCase(student.getTypingSkill())) {
                typingCaution = true;
                result.addSpecialRequirementAnalysis("Typing Skill: Exam includes typist/clerical posts. Candidate has no typing certificate recorded; verify if skill test is mandatory or can be acquired.");
            } else {
                result.addSpecialRequirementAnalysis("Typing Skill satisfied: Candidate possesses typing certification (" + student.getTypingSkill() + ").");
            }
        }

        if (exam.isRequiresDrivingLicense()) {
            if ("None".equalsIgnoreCase(student.getDrivingLicense())) {
                result.addMissingRequirement("Valid Driving License required for this position.");
            } else {
                result.addSpecialRequirementAnalysis("Driving License satisfied: " + student.getDrivingLicense() + ".");
            }
        }

        // 6. Tier Decision
        if (!ageValid || !qualValid || physicalDisqualified) {
            result.setTier(Tier.NOT_ELIGIBLE);
        } else if (domicileCaution || physicalCaution || typingCaution || "Notification Awaited".equalsIgnoreCase(exam.getNotificationStatus())) {
            result.setTier(Tier.POSSIBLY_ELIGIBLE);
            if ("Notification Awaited".equalsIgnoreCase(exam.getNotificationStatus())) {
                result.addSpecialRequirementAnalysis("Official notification for the current recruitment cycle is awaited. Age and qualification criteria match baseline rules.");
            }
        } else {
            result.setTier(Tier.ELIGIBLE);
        }

        return result;
    }
}
