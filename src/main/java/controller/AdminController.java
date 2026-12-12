package controller;

import dao.AdminDAO;
import dao.ExamDAO;
import model.Admin;
import model.Exam;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.sql.Date;
import java.util.List;

/**
 * Handles all admin operations: login, dashboard, add/edit/delete exam, logout.
 * Consolidates: AdminLoginServlet, AdminDashboardServlet, AddExamServlet,
 *               UpdateExamServlet, DeleteExamServlet, LogoutServlet.
 * All business logic and session guard checks are preserved verbatim.
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ExamDAO examDAO = new ExamDAO();
    private final AdminDAO adminDAO = new AdminDAO();

    // ─── LOGIN ─────────────────────────────────────────────────────────────────

    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        if (session.getAttribute("admin") != null) {
            return "redirect:/admin/dashboard";
        }
        return "admin-login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String password,
            HttpSession session,
            Model model) {

        if (username == null || username.trim().isEmpty() ||
            password == null || password.trim().isEmpty()) {
            model.addAttribute("error", "Username and password are required.");
            return "admin-login";
        }

        Admin admin = adminDAO.validateAdmin(username.trim(), password.trim());
        if (admin != null) {
            session.setAttribute("admin", admin);
            return "redirect:/admin/dashboard";
        } else {
            model.addAttribute("error", "Invalid username or password. Please try again.");
            return "admin-login";
        }
    }

    // ─── DASHBOARD ─────────────────────────────────────────────────────────────

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null) {
            return "redirect:/admin/login";
        }

        // Read and clear flash messages (moved from JSP scriptlet to controller)
        String flashMessage = (String) session.getAttribute("flashMessage");
        String flashType    = (String) session.getAttribute("flashType");
        if (flashMessage != null) {
            model.addAttribute("flashMessage", flashMessage);
            model.addAttribute("flashType", flashType);
            session.removeAttribute("flashMessage");
            session.removeAttribute("flashType");
        }

        List<Exam> exams = examDAO.getAllExams();
        model.addAttribute("exams", exams);
        model.addAttribute("admin", session.getAttribute("admin"));
        return "admin-dashboard";
    }

    // ─── ADD EXAM ──────────────────────────────────────────────────────────────

    @PostMapping("/add-exam")
    public String addExam(
            @RequestParam String examName,
            @RequestParam(defaultValue = "TN State Govt") String examCategory,
            @RequestParam int minAge,
            @RequestParam int maxAgeGeneral,
            @RequestParam int maxAgeBc,
            @RequestParam int maxAgeMbc,
            @RequestParam int maxAgeScSt,
            @RequestParam String requiredQualification,
            @RequestParam String cutoffDate,
            @RequestParam(required = false) String sourceUrl,
            HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/admin/login";
        }

        try {
            if (examCategory == null || examCategory.trim().isEmpty()) {
                examCategory = "TN State Govt";
            }
            Exam exam = new Exam(
                examName, examCategory, minAge, maxAgeGeneral, maxAgeBc, maxAgeMbc, maxAgeScSt,
                requiredQualification, Date.valueOf(cutoffDate), sourceUrl
            );
            boolean success = examDAO.addExam(exam);
            if (success) {
                session.setAttribute("flashMessage", "Exam '" + examName + "' added successfully!");
                session.setAttribute("flashType", "success");
            } else {
                session.setAttribute("flashMessage", "Failed to add exam. Please check database connectivity.");
                session.setAttribute("flashType", "danger");
            }
        } catch (Exception e) {
            session.setAttribute("flashMessage", "Error processing exam data: " + e.getMessage());
            session.setAttribute("flashType", "danger");
        }
        return "redirect:/admin/dashboard";
    }

    // ─── UPDATE EXAM (GET = load edit form) ────────────────────────────────────

    @GetMapping("/update-exam")
    public String editExamForm(
            @RequestParam int id,
            HttpSession session,
            Model model) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/admin/login";
        }

        try {
            Exam exam = examDAO.getExamById(id);
            if (exam != null) {
                model.addAttribute("editExam", exam);
                model.addAttribute("exams", examDAO.getAllExams());
                model.addAttribute("admin", session.getAttribute("admin"));
                return "admin-dashboard";
            }
        } catch (Exception e) {
            session.setAttribute("flashMessage", "Invalid Exam ID for editing.");
            session.setAttribute("flashType", "danger");
        }
        return "redirect:/admin/dashboard";
    }

    // ─── UPDATE EXAM (POST = save changes) ─────────────────────────────────────

    @PostMapping("/update-exam")
    public String updateExam(
            @RequestParam int id,
            @RequestParam String examName,
            @RequestParam(defaultValue = "TN State Govt") String examCategory,
            @RequestParam int minAge,
            @RequestParam int maxAgeGeneral,
            @RequestParam int maxAgeBc,
            @RequestParam int maxAgeMbc,
            @RequestParam int maxAgeScSt,
            @RequestParam String requiredQualification,
            @RequestParam String cutoffDate,
            @RequestParam(required = false) String sourceUrl,
            HttpSession session) {

        if (session.getAttribute("admin") == null) {
            return "redirect:/admin/login";
        }

        try {
            if (examCategory == null || examCategory.trim().isEmpty()) {
                examCategory = "TN State Govt";
            }
            Exam exam = new Exam(
                id, examName, examCategory, minAge, maxAgeGeneral, maxAgeBc, maxAgeMbc, maxAgeScSt,
                requiredQualification, Date.valueOf(cutoffDate), sourceUrl
            );
            boolean success = examDAO.updateExam(exam);
            if (success) {
                session.setAttribute("flashMessage", "Exam '" + examName + "' updated successfully!");
                session.setAttribute("flashType", "success");
            } else {
                session.setAttribute("flashMessage", "Failed to update exam.");
                session.setAttribute("flashType", "danger");
            }
        } catch (Exception e) {
            session.setAttribute("flashMessage", "Error updating exam: " + e.getMessage());
            session.setAttribute("flashType", "danger");
        }
        return "redirect:/admin/dashboard";
    }

    // ─── DELETE EXAM ───────────────────────────────────────────────────────────

    @GetMapping("/delete-exam")
    public String deleteExam(@RequestParam int id, HttpSession session) {
        if (session.getAttribute("admin") == null) {
            return "redirect:/admin/login";
        }
        try {
            boolean success = examDAO.deleteExam(id);
            if (success) {
                session.setAttribute("flashMessage", "Exam deleted successfully.");
                session.setAttribute("flashType", "success");
            } else {
                session.setAttribute("flashMessage", "Failed to delete exam.");
                session.setAttribute("flashType", "danger");
            }
        } catch (Exception e) {
            session.setAttribute("flashMessage", "Invalid exam ID for deletion.");
            session.setAttribute("flashType", "danger");
        }
        return "redirect:/admin/dashboard";
    }

    // ─── LOGOUT ────────────────────────────────────────────────────────────────

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/admin/login";
    }
}
