package util;

import model.Exam;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class EligibilityChecker {

    public static class Result {
        private boolean eligible;
        private int calculatedAge;
        private int minAge;
        private int maxAgeAllowed;
        private String userCategory;
        private String userQualification;
        private String requiredQualification;
        private List<String> reasons;

        public Result() {
            this.reasons = new ArrayList<>();
        }

        public boolean isEligible() {
            return eligible;
        }

        public void setEligible(boolean eligible) {
            this.eligible = eligible;
        }

        public int getCalculatedAge() {
            return calculatedAge;
        }

        public void setCalculatedAge(int calculatedAge) {
            this.calculatedAge = calculatedAge;
        }

        public int getMinAge() {
            return minAge;
        }

        public void setMinAge(int minAge) {
            this.minAge = minAge;
        }

        public int getMaxAgeAllowed() {
            return maxAgeAllowed;
        }

        public void setMaxAgeAllowed(int maxAgeAllowed) {
            this.maxAgeAllowed = maxAgeAllowed;
        }

        public String getUserCategory() {
            return userCategory;
        }

        public void setUserCategory(String userCategory) {
            this.userCategory = userCategory;
        }

        public String getUserQualification() {
            return userQualification;
        }

        public void setUserQualification(String userQualification) {
            this.userQualification = userQualification;
        }

        public String getRequiredQualification() {
            return requiredQualification;
        }

        public void setRequiredQualification(String requiredQualification) {
            this.requiredQualification = requiredQualification;
        }

        public List<String> getReasons() {
            return reasons;
        }

        public void addReason(String reason) {
            this.reasons.add(reason);
        }
    }

    /**
     * Maps qualification string to comparative rank value.
     * Order: 10th (1) < 12th (2) < Diploma (3) < UG Degree (4) < PG Degree (5)
     */
    public static int getQualificationRank(String qual) {
        if (qual == null) return 0;
        String normalized = qual.trim().toLowerCase();

        switch (normalized) {
            case "10th":
            case "10th pass":
            case "sslc":
                return 1;
            case "12th":
            case "12th pass":
            case "hsc":
            case "higher secondary":
                return 2;
            case "diploma":
                return 3;
            case "ug degree":
            case "ug":
            case "undergraduate":
            case "bachelor":
            case "b.a":
            case "b.sc":
            case "b.com":
            case "b.e":
            case "b.tech":
                return 4;
            case "pg degree":
            case "pg":
            case "postgraduate":
            case "master":
            case "m.a":
            case "m.sc":
            case "m.com":
            case "m.e":
            case "m.tech":
                return 5;
            default:
                return 0;
        }
    }

    /**
     * Checks eligibility of candidate against exam rules.
     * 
     * @param dob Date of birth of applicant
     * @param category Category (General, BC, MBC, SC, ST)
     * @param userQual Qualification of applicant (10th, 12th, Diploma, UG Degree, PG Degree)
     * @param exam Exam entity with cutoff date, age limits, and required qualification
     * @return Result object containing calculated age, eligibility status, and exact failure reasons if any
     */
    public static Result checkEligibility(LocalDate dob, String category, String userQual, Exam exam) {
        Result result = new Result();

        if (dob == null || exam == null || exam.getCutoffLocalDate() == null) {
            result.setEligible(false);
            result.addReason("Invalid applicant details or exam date specification.");
            return result;
        }

        LocalDate cutoffDate = exam.getCutoffLocalDate();
        int currentYear = LocalDate.now().getYear();
        if (cutoffDate == null || cutoffDate.getYear() > currentYear + 2 || cutoffDate.getYear() < currentYear - 5) {
            cutoffDate = LocalDate.of(currentYear, 7, 1);
        }

        // Calculate age using Java LocalDate & Period
        Period period = Period.between(dob, cutoffDate);
        int age = period.getYears();

        result.setCalculatedAge(age);
        result.setMinAge(exam.getMinAge());

        // Select maximum age limit according to category
        int maxAllowedAge = exam.getMaxAgeForCategory(category);
        result.setMaxAgeAllowed(maxAllowedAge);

        result.setUserCategory(category);
        result.setUserQualification(userQual);
        result.setRequiredQualification(exam.getRequiredQualification());

        boolean ageValid = true;
        boolean qualValid = true;

        // 1. Minimum Age Check
        if (age < exam.getMinAge()) {
            ageValid = false;
            result.addReason("Age is below minimum age. Required minimum age is " + exam.getMinAge() + " years, but calculated age on cut-off date (" + cutoffDate + ") is " + age + " years.");
        }

        // 2. Maximum Age Check for Category
        if (age > maxAllowedAge) {
            ageValid = false;
            result.addReason("Age exceeds allowed limit. Maximum allowed age for " + category + " category is " + maxAllowedAge + " years, but calculated age on cut-off date (" + cutoffDate + ") is " + age + " years.");
        }

        // 3. Qualification Check
        int userRank = getQualificationRank(userQual);
        int requiredRank = getQualificationRank(exam.getRequiredQualification());

        if (userRank < requiredRank) {
            qualValid = false;
            result.addReason("Qualification is not sufficient. Selected qualification ('" + userQual + "') is lower than the required minimum qualification ('" + exam.getRequiredQualification() + "').");
        }

        // Final overall eligibility decision
        boolean isEligible = ageValid && qualValid;
        result.setEligible(isEligible);

        return result;
    }
}
