package controller;

import dao.ExamDAO;
import model.Exam;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import util.EligibilityChecker;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

/**
 * Handles the eligibility check form and result page.
 * Replaces CheckEligibilityServlet — all business logic preserved verbatim.
 */
@Controller
public class CheckEligibilityController {

    private final ExamDAO examDAO = new ExamDAO();

    @GetMapping("/check-eligibility")
    public String showForm(Model model) {
        List<Exam> exams = examDAO.getAllExams();
        model.addAttribute("exams", exams);
        return "check-eligibility";
    }

    @PostMapping("/check-eligibility")
    public String checkEligibility(
            @RequestParam(required = false) String fullName,
            @RequestParam(required = false) String dob,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String qualification,
            @RequestParam(required = false) String examId,
            Model model) {

        // Basic validation - identical to original servlet
        if (fullName == null || fullName.trim().isEmpty() ||
            dob == null || dob.trim().isEmpty() ||
            category == null || category.trim().isEmpty() ||
            qualification == null || qualification.trim().isEmpty() ||
            examId == null || examId.trim().isEmpty()) {

            model.addAttribute("error", "All fields are required. Please fill in all details.");
            model.addAttribute("exams", examDAO.getAllExams());
            // Preserve submitted values for repopulation
            model.addAttribute("fullName", fullName);
            model.addAttribute("dob", dob);
            model.addAttribute("category", category);
            model.addAttribute("qualification", qualification);
            return "check-eligibility";
        }

        try {
            int id = Integer.parseInt(examId);
            LocalDate dobDate = LocalDate.parse(dob.trim());

            Exam exam = examDAO.getExamById(id);
            if (exam == null) {
                model.addAttribute("error", "Selected exam was not found.");
                model.addAttribute("exams", examDAO.getAllExams());
                return "check-eligibility";
            }

            // Run eligibility checker - unchanged logic
            EligibilityChecker.Result result = EligibilityChecker.checkEligibility(
                    dobDate, category, qualification, exam);

            model.addAttribute("fullName", fullName.trim());
            model.addAttribute("dob", dob.trim());
            model.addAttribute("category", category.trim());
            model.addAttribute("qualification", qualification.trim());
            model.addAttribute("exam", exam);
            model.addAttribute("result", result);

            return "result";

        } catch (NumberFormatException | DateTimeParseException e) {
            model.addAttribute("error", "Invalid format provided for Date of Birth or Exam selection.");
            model.addAttribute("exams", examDAO.getAllExams());
            return "check-eligibility";
        }
    }
}
