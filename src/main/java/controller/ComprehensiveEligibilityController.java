package controller;

import dao.ExamDAO;
import model.ComprehensiveEligibilityResult;
import model.ComprehensiveEligibilityResult.Tier;
import model.Exam;
import model.StudentProfile;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import util.ComprehensiveEligibilityEngine;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller for comprehensive student profile eligibility evaluation across all database exams.
 */
@Controller
public class ComprehensiveEligibilityController {

    private final ExamDAO examDAO = new ExamDAO();

    @GetMapping("/check-my-eligibility")
    public String showProfileForm(Model model) {
        model.addAttribute("distinctStates", examDAO.getDistinctStates());
        return "check-my-eligibility";
    }

    @PostMapping("/check-my-eligibility")
    public String evaluateStudentEligibility(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dob,
            @RequestParam(required = false) Integer age,
            @RequestParam(required = false, defaultValue = "Male") String gender,
            @RequestParam(required = false, defaultValue = "Tamil Nadu") String state,
            @RequestParam(required = false, defaultValue = "Tamil Nadu") String domicile,
            @RequestParam(required = false, defaultValue = "General") String category,
            @RequestParam(required = false, defaultValue = "UG Degree") String educationLevel,
            @RequestParam(required = false, defaultValue = "General") String degreeAndStream,
            @RequestParam(required = false) Double percentage,
            @RequestParam(required = false) Integer passingYear,
            @RequestParam(required = false, defaultValue = "Tamil, English") String languagesKnown,
            @RequestParam(required = false, defaultValue = "0") Integer experienceYears,
            @RequestParam(required = false, defaultValue = "None") String typingSkill,
            @RequestParam(required = false, defaultValue = "None") String drivingLicense,
            @RequestParam(required = false) Integer heightCm,
            @RequestParam(required = false) Integer chestCm,
            Model model) {

        // Construct StudentProfile
        StudentProfile student = new StudentProfile();
        student.setName(name != null && !name.trim().isEmpty() ? name.trim() : "Student Applicant");
        student.setDob(dob);
        student.setAge(age != null ? age : 0);
        student.setGender(gender);
        student.setState(state);
        student.setDomicile(domicile);
        student.setCategory(category);
        student.setEducationLevel(educationLevel);
        student.setDegreeAndStream(degreeAndStream);
        student.setPercentage(percentage);
        student.setPassingYear(passingYear);
        student.setLanguagesKnown(languagesKnown);
        student.setExperienceYears(experienceYears != null ? experienceYears : 0);
        student.setTypingSkill(typingSkill);
        student.setDrivingLicense(drivingLicense);
        student.setHeightCm(heightCm != null ? heightCm : 0);
        student.setChestCm(chestCm != null ? chestCm : 0);

        // Fetch all exams from DB
        List<Exam> allExams = examDAO.getAllExams();

        // Run evaluation
        List<ComprehensiveEligibilityResult> allResults = ComprehensiveEligibilityEngine.evaluateAll(student, allExams);

        List<ComprehensiveEligibilityResult> eligibleList = new ArrayList<>();
        List<ComprehensiveEligibilityResult> possiblyEligibleList = new ArrayList<>();
        List<ComprehensiveEligibilityResult> notEligibleList = new ArrayList<>();

        for (ComprehensiveEligibilityResult res : allResults) {
            if (res.getTier() == Tier.ELIGIBLE) {
                eligibleList.add(res);
            } else if (res.getTier() == Tier.POSSIBLY_ELIGIBLE) {
                possiblyEligibleList.add(res);
            } else {
                notEligibleList.add(res);
            }
        }

        model.addAttribute("student", student);
        model.addAttribute("eligibleExams", eligibleList);
        model.addAttribute("possiblyEligibleExams", possiblyEligibleList);
        model.addAttribute("notEligibleExams", notEligibleList);
        model.addAttribute("totalEvaluated", allResults.size());

        return "my-eligibility-result";
    }
}
