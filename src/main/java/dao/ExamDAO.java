package dao;

import model.Exam;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExamDAO {

    /**
     * Retrieves all exams from database ordered by Category and ID.
     */
    public List<Exam> getAllExams() {
        List<Exam> list = new ArrayList<>();
        String sql = "SELECT * FROM exams ORDER BY id ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(extractExamFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching all exams: " + e.getMessage());
            e.printStackTrace();
        }

        return list;
    }

    /**
     * Retrieves exams filtered by category.
     */
    public List<Exam> getExamsByCategory(String category) {
        if (category == null || category.trim().isEmpty() || category.equalsIgnoreCase("ALL")) {
            return getAllExams();
        }

        List<Exam> list = new ArrayList<>();
        String sql = "SELECT * FROM exams WHERE exam_category = ? ORDER BY id ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, category);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(extractExamFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching exams by category (" + category + "): " + e.getMessage());
            e.printStackTrace();
        }

        return list;
    }

    /**
     * Multi-criteria filter for Available Exams page.
     */
    public List<Exam> filterExams(String keyword, String qualification, Integer age, String category,
                                  String state, String department, String govtType, String notificationStatus) {
        List<Exam> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM exams WHERE 1=1 ");
        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (LOWER(exam_name) LIKE ? OR LOWER(recruiting_authority) LIKE ? OR LOWER(job_role) LIKE ? OR LOWER(department) LIKE ?) ");
            String term = "%" + keyword.trim().toLowerCase() + "%";
            params.add(term);
            params.add(term);
            params.add(term);
            params.add(term);
        }

        if (qualification != null && !qualification.trim().isEmpty() && !"ALL".equalsIgnoreCase(qualification)) {
            sql.append(" AND LOWER(required_qualification) = LOWER(?) ");
            params.add(qualification.trim());
        }

        boolean hasCategory = category != null && !category.trim().isEmpty() && !"ALL".equalsIgnoreCase(category);
        boolean reservationCategory = hasCategory && isReservationCategory(category);

        if (hasCategory && !reservationCategory) {
            // Filter by exam category / name only when not a student reservation category
            sql.append(" AND (LOWER(exam_category) LIKE ? OR LOWER(exam_name) LIKE ?) ");
            params.add("%" + category.trim().toLowerCase() + "%");
            params.add("%" + category.trim().toLowerCase() + "%");
        }

        if (state != null && !state.trim().isEmpty() && !"ALL".equalsIgnoreCase(state)) {
            sql.append(" AND (LOWER(state) = LOWER(?) OR LOWER(state) = 'all india') ");
            params.add(state.trim());
        }

        if (department != null && !department.trim().isEmpty() && !"ALL".equalsIgnoreCase(department)) {
            sql.append(" AND LOWER(department) LIKE ? ");
            params.add("%" + department.trim().toLowerCase() + "%");
        }

        if (govtType != null && !govtType.trim().isEmpty() && !"ALL".equalsIgnoreCase(govtType)) {
            sql.append(" AND LOWER(govt_type) = LOWER(?) ");
            params.add(govtType.trim());
        }

        if (notificationStatus != null && !notificationStatus.trim().isEmpty() && !"ALL".equalsIgnoreCase(notificationStatus)) {
            sql.append(" AND LOWER(notification_status) = LOWER(?) ");
            params.add(notificationStatus.trim());
        }

        if (age != null && age > 0) {
            String maxAgeExpr = getMaxAgeColumnExpression(reservationCategory ? category : "General");
            sql.append(" AND min_age <= ? AND ").append(maxAgeExpr).append(" >= ? ");
            params.add(age);
            params.add(age);
        }

        sql.append(" ORDER BY id ASC");

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(extractExamFromResultSet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error filtering exams: " + e.getMessage());
            e.printStackTrace();
        }

        return list;
    }

    /**
     * Retrieves distinct states, departments, recruiting authorities, qualifications for filter dropdowns.
     */
    public List<String> getDistinctStates() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT DISTINCT state FROM exams WHERE state IS NOT NULL AND state != '' ORDER BY state ASC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString("state"));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching distinct states: " + e.getMessage());
        }
        return list;
    }

    public List<String> getDistinctDepartments() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT DISTINCT department FROM exams WHERE department IS NOT NULL AND department != '' ORDER BY department ASC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString("department"));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching distinct departments: " + e.getMessage());
        }
        return list;
    }

    public List<String> getDistinctQualifications() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT DISTINCT required_qualification FROM exams WHERE required_qualification IS NOT NULL AND required_qualification != '' ORDER BY required_qualification ASC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString("required_qualification"));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching distinct qualifications: " + e.getMessage());
        }
        return list;
    }

    /**
     * Retrieves a single exam by ID.
     */
    public Exam getExamById(int id) {
        Exam exam = null;
        String sql = "SELECT * FROM exams WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    exam = extractExamFromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching exam by ID (" + id + "): " + e.getMessage());
            e.printStackTrace();
        }

        return exam;
    }

    /**
     * Adds a new exam to database.
     */
    public boolean addExam(Exam exam) {
        String sql = "INSERT INTO exams (exam_name, exam_category, min_age, max_age_general, max_age_bc, max_age_mbc, max_age_sc_st, required_qualification, cutoff_date, source_url, govt_type, recruiting_authority, job_role, notification_status, state, department, max_age_ews, max_age_obc, max_age_pwbd, max_age_esm, min_height_male, min_height_female, requires_typing, requires_driving_license, experience_years, eligible_streams) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, exam.getExamName());
            ps.setString(2, exam.getExamCategory());
            ps.setInt(3, exam.getMinAge());
            ps.setInt(4, exam.getMaxAgeGeneral());
            ps.setInt(5, exam.getMaxAgeBc());
            ps.setInt(6, exam.getMaxAgeMbc());
            ps.setInt(7, exam.getMaxAgeScSt());
            ps.setString(8, exam.getRequiredQualification());
            ps.setDate(9, exam.getCutoffDate());
            ps.setString(10, exam.getSourceUrl());
            ps.setString(11, exam.getGovtType());
            ps.setString(12, exam.getRecruitingAuthority());
            ps.setString(13, exam.getJobRole());
            ps.setString(14, exam.getNotificationStatus());
            ps.setString(15, exam.getState());
            ps.setString(16, exam.getDepartment());
            ps.setInt(17, exam.getMaxAgeEws());
            ps.setInt(18, exam.getMaxAgeObc());
            ps.setInt(19, exam.getMaxAgePwbd());
            ps.setInt(20, exam.getMaxAgeEsm());
            ps.setInt(21, exam.getMinHeightMale());
            ps.setInt(22, exam.getMinHeightFemale());
            ps.setBoolean(23, exam.isRequiresTyping());
            ps.setBoolean(24, exam.isRequiresDrivingLicense());
            ps.setInt(25, exam.getExperienceYears());
            ps.setString(26, exam.getEligibleStreams());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error inserting new exam: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Updates an existing exam.
     */
    public boolean updateExam(Exam exam) {
        String sql = "UPDATE exams SET exam_name = ?, exam_category = ?, min_age = ?, max_age_general = ?, max_age_bc = ?, max_age_mbc = ?, max_age_sc_st = ?, required_qualification = ?, cutoff_date = ?, source_url = ?, govt_type = ?, recruiting_authority = ?, job_role = ?, notification_status = ?, state = ?, department = ?, max_age_ews = ?, max_age_obc = ?, max_age_pwbd = ?, max_age_esm = ?, min_height_male = ?, min_height_female = ?, requires_typing = ?, requires_driving_license = ?, experience_years = ?, eligible_streams = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, exam.getExamName());
            ps.setString(2, exam.getExamCategory());
            ps.setInt(3, exam.getMinAge());
            ps.setInt(4, exam.getMaxAgeGeneral());
            ps.setInt(5, exam.getMaxAgeBc());
            ps.setInt(6, exam.getMaxAgeMbc());
            ps.setInt(7, exam.getMaxAgeScSt());
            ps.setString(8, exam.getRequiredQualification());
            ps.setDate(9, exam.getCutoffDate());
            ps.setString(10, exam.getSourceUrl());
            ps.setString(11, exam.getGovtType());
            ps.setString(12, exam.getRecruitingAuthority());
            ps.setString(13, exam.getJobRole());
            ps.setString(14, exam.getNotificationStatus());
            ps.setString(15, exam.getState());
            ps.setString(16, exam.getDepartment());
            ps.setInt(17, exam.getMaxAgeEws());
            ps.setInt(18, exam.getMaxAgeObc());
            ps.setInt(19, exam.getMaxAgePwbd());
            ps.setInt(20, exam.getMaxAgeEsm());
            ps.setInt(21, exam.getMinHeightMale());
            ps.setInt(22, exam.getMinHeightFemale());
            ps.setBoolean(23, exam.isRequiresTyping());
            ps.setBoolean(24, exam.isRequiresDrivingLicense());
            ps.setInt(25, exam.getExperienceYears());
            ps.setString(26, exam.getEligibleStreams());
            ps.setInt(27, exam.getId());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating exam (" + exam.getId() + "): " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Deletes an exam by ID.
     */
    public boolean deleteExam(int id) {
        String sql = "DELETE FROM exams WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting exam (" + id + "): " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Checks whether the filter value represents a student reservation category rather than an exam category.
     */
    private static boolean isReservationCategory(String category) {
        if (category == null) return false;
        switch (category.trim().toUpperCase()) {
            case "GENERAL":
            case "UR":
            case "EWS":
            case "OBC":
            case "BC":
            case "MBC":
            case "SC":
            case "ST":
            case "SC/ST":
            case "SC_ST":
            case "PWBD":
            case "PWD":
            case "EX-SERVICEMAN":
            case "ESM":
                return true;
            default:
                return false;
        }
    }

    /**
     * Returns the SQL expression for the upper age limit corresponding to the given reservation category.
     */
    private static String getMaxAgeColumnExpression(String category) {
        if (category == null) return "max_age_general";
        switch (category.trim().toUpperCase()) {
            case "BC":
                return "(CASE WHEN max_age_bc > 0 THEN max_age_bc ELSE max_age_general END)";
            case "MBC":
                return "(CASE WHEN max_age_mbc > 0 THEN max_age_mbc ELSE max_age_general END)";
            case "SC":
            case "ST":
            case "SC/ST":
            case "SC_ST":
                return "(CASE WHEN max_age_sc_st > 0 THEN max_age_sc_st ELSE max_age_general END)";
            case "OBC":
                return "(CASE WHEN max_age_obc > 0 THEN max_age_obc ELSE GREATEST(max_age_bc, max_age_general + 3) END)";
            case "EWS":
                return "(CASE WHEN max_age_ews > 0 THEN max_age_ews ELSE max_age_general END)";
            case "PWBD":
            case "PWD":
                return "(CASE WHEN max_age_pwbd > 0 THEN max_age_pwbd ELSE max_age_general + 10 END)";
            case "EX-SERVICEMAN":
            case "ESM":
                return "(CASE WHEN max_age_esm > 0 THEN max_age_esm ELSE max_age_general + 3 END)";
            case "GENERAL":
            case "UR":
            default:
                return "max_age_general";
        }
    }

    private Exam extractExamFromResultSet(ResultSet rs) throws SQLException {
        String cat = "TN State Govt";
        try {
            cat = rs.getString("exam_category");
            if (cat == null) cat = "TN State Govt";
        } catch (SQLException ignored) {}

        Exam exam = new Exam(
                rs.getInt("id"),
                rs.getString("exam_name"),
                cat,
                rs.getInt("min_age"),
                rs.getInt("max_age_general"),
                rs.getInt("max_age_bc"),
                rs.getInt("max_age_mbc"),
                rs.getInt("max_age_sc_st"),
                rs.getString("required_qualification"),
                rs.getDate("cutoff_date"),
                rs.getString("source_url")
        );

        // Safely extract extended columns if present
        try { exam.setGovtType(rs.getString("govt_type")); } catch (SQLException ignored) {}
        try { exam.setRecruitingAuthority(rs.getString("recruiting_authority")); } catch (SQLException ignored) {}
        try { exam.setJobRole(rs.getString("job_role")); } catch (SQLException ignored) {}
        try { exam.setNotificationStatus(rs.getString("notification_status")); } catch (SQLException ignored) {}
        try { exam.setState(rs.getString("state")); } catch (SQLException ignored) {}
        try { exam.setDepartment(rs.getString("department")); } catch (SQLException ignored) {}
        try { exam.setMaxAgeEws(rs.getInt("max_age_ews")); } catch (SQLException ignored) {}
        try { exam.setMaxAgeObc(rs.getInt("max_age_obc")); } catch (SQLException ignored) {}
        try { exam.setMaxAgePwbd(rs.getInt("max_age_pwbd")); } catch (SQLException ignored) {}
        try { exam.setMaxAgeEsm(rs.getInt("max_age_esm")); } catch (SQLException ignored) {}
        try { exam.setMinHeightMale(rs.getInt("min_height_male")); } catch (SQLException ignored) {}
        try { exam.setMinHeightFemale(rs.getInt("min_height_female")); } catch (SQLException ignored) {}
        try { exam.setRequiresTyping(rs.getBoolean("requires_typing")); } catch (SQLException ignored) {}
        try { exam.setRequiresDrivingLicense(rs.getBoolean("requires_driving_license")); } catch (SQLException ignored) {}
        try { exam.setExperienceYears(rs.getInt("experience_years")); } catch (SQLException ignored) {}
        try { exam.setEligibleStreams(rs.getString("eligible_streams")); } catch (SQLException ignored) {}

        return exam;
    }
}
