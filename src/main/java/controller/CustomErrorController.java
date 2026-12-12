package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Custom Error Controller providing styled error pages and preventing default Whitelabel Error display.
 */
@Controller
public class CustomErrorController implements ErrorController {

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, HttpServletResponse response, Model model) {
        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        Object message = request.getAttribute(RequestDispatcher.ERROR_MESSAGE);
        Object requestUri = request.getAttribute(RequestDispatcher.ERROR_REQUEST_URI);

        int statusCode = HttpStatus.NOT_FOUND.value();
        if (status != null) {
            try {
                statusCode = Integer.parseInt(status.toString());
            } catch (NumberFormatException ignored) {
            }
        }

        response.setStatus(statusCode);

        model.addAttribute("statusCode", statusCode);
        model.addAttribute("path", requestUri != null ? requestUri.toString() : "");

        if (statusCode == HttpStatus.NOT_FOUND.value() || statusCode == 404) {
            model.addAttribute("errorTitle", "404 - Page Not Found");
            model.addAttribute("errorMessage", message != null && !message.toString().trim().isEmpty()
                    ? message.toString()
                    : "The page or resource you requested could not be found.");
            return "error/404";
        }

        model.addAttribute("errorTitle", "Error " + statusCode);
        model.addAttribute("errorMessage", message != null && !message.toString().trim().isEmpty()
                ? message.toString()
                : "An unexpected error occurred while processing your request.");
        return "error/error";
    }
}
