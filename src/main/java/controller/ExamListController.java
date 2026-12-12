package controller;

import dao.ExamDAO;
import model.Exam;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * Controller for Available Exams catalog with multi-criteria filtering and searching.
 */
@Controller
public class ExamListController {

    private final ExamDAO examDAO = new ExamDAO();

    @GetMapping({"/exams", "/available-exams"})
    public String showAvailableExams(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String qualification,
            @RequestParam(required = false) Integer age,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String govtType,
            @RequestParam(required = false) String notificationStatus,
            Model model) {

        List<Exam> exams = examDAO.filterExams(
                keyword, qualification, age, category, state, department, govtType, notificationStatus
        );

        model.addAttribute("exams", exams);
        model.addAttribute("totalCount", exams.size());

        // Retain search values
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedQualification", qualification);
        model.addAttribute("selectedAge", age);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedState", state);
        model.addAttribute("selectedDepartment", department);
        model.addAttribute("selectedGovtType", govtType);
        model.addAttribute("selectedNotificationStatus", notificationStatus);

        // Filter dropdown options
        model.addAttribute("distinctStates", examDAO.getDistinctStates());
        model.addAttribute("distinctDepartments", examDAO.getDistinctDepartments());
        model.addAttribute("distinctQualifications", examDAO.getDistinctQualifications());

        return "exam-list";
    }
}
