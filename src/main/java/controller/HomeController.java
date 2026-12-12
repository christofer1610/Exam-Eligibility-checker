package controller;

import dao.ExamDAO;
import model.Exam;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

/**
 * Main dashboard controller providing primary access to Browse All Exams and Check My Eligibility.
 * Directs root ('/') and '/svg' to the main eligibility-checker home page ('/check-eligibility').
 */
@Controller
public class HomeController {

    private final ExamDAO examDAO = new ExamDAO();

    /**
     * Redirects root ('/') and '/svg' requests to the main eligibility-checker home page.
     */
    @RequestMapping(value = {"/", "/svg", "/svg/**", "/tn-exam-checker", "/tn-exam-checker/"})
    public String redirectToCheckEligibility() {
        return "redirect:/check-eligibility";
    }

    /**
     * Dashboard view for recruitment statistics and recent notifications overview.
     */
    @GetMapping({"/dashboard", "/home", "/index"})
    public String index(Model model) {
        List<Exam> allExams = examDAO.getAllExams();
        long totalCount = allExams.size();
        long centralCount = allExams.stream().filter(e -> "Central Govt".equalsIgnoreCase(e.getGovtType())).count();
        long stateCount = allExams.stream().filter(e -> "State Govt".equalsIgnoreCase(e.getGovtType())).count();

        model.addAttribute("totalExams", totalCount);
        model.addAttribute("centralExams", centralCount);
        model.addAttribute("stateExams", stateCount);
        model.addAttribute("recentExams", allExams.stream().limit(6).toList());

        return "index";
    }
}
