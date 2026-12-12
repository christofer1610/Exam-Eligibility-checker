package com.tngov.examchecker;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import util.DBConnection;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Ensures required tables exist and seeds initial exam/admin records from database.sql
 * when connecting to an empty database (such as a fresh cloud MySQL instance).
 */
@Component
public class DatabaseInitializer implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DatabaseInitializer.class);

    private static final String CREATE_EXAMS_TABLE_SQL =
            "CREATE TABLE IF NOT EXISTS exams (" +
            "id INT AUTO_INCREMENT PRIMARY KEY, " +
            "exam_name VARCHAR(150) NOT NULL, " +
            "exam_category VARCHAR(80) NOT NULL DEFAULT 'TN State Govt', " +
            "min_age INT NOT NULL, " +
            "max_age_general INT NOT NULL, " +
            "max_age_bc INT NOT NULL, " +
            "max_age_mbc INT NOT NULL, " +
            "max_age_sc_st INT NOT NULL, " +
            "required_qualification VARCHAR(50) NOT NULL, " +
            "cutoff_date DATE NOT NULL, " +
            "source_url VARCHAR(255), " +
            "govt_type VARCHAR(50) DEFAULT 'State Govt', " +
            "recruiting_authority VARCHAR(80) DEFAULT 'TN Govt', " +
            "job_role VARCHAR(150) DEFAULT 'General Services', " +
            "notification_status VARCHAR(60) DEFAULT 'Notification Awaited', " +
            "state VARCHAR(80) DEFAULT 'Tamil Nadu', " +
            "department VARCHAR(100) DEFAULT 'General Administration', " +
            "max_age_ews INT DEFAULT 0, " +
            "max_age_obc INT DEFAULT 0, " +
            "max_age_pwbd INT DEFAULT 0, " +
            "max_age_esm INT DEFAULT 0, " +
            "min_height_male INT DEFAULT 0, " +
            "min_height_female INT DEFAULT 0, " +
            "requires_typing TINYINT(1) DEFAULT 0, " +
            "requires_driving_license TINYINT(1) DEFAULT 0, " +
            "experience_years INT DEFAULT 0, " +
            "eligible_streams VARCHAR(255) DEFAULT 'Any'" +
            ")";

    private static final String CREATE_ADMINS_TABLE_SQL =
            "CREATE TABLE IF NOT EXISTS admins (" +
            "id INT AUTO_INCREMENT PRIMARY KEY, " +
            "username VARCHAR(50) NOT NULL UNIQUE, " +
            "password VARCHAR(100) NOT NULL" +
            ")";

    @Override
    public void run(ApplicationArguments args) {
        try (Connection conn = DBConnection.getConnection()) {
            try (Statement st = conn.createStatement()) {
                st.execute(CREATE_EXAMS_TABLE_SQL);
                st.execute(CREATE_ADMINS_TABLE_SQL);
            }

            boolean seedExams = countRows(conn, "exams") == 0;
            boolean seedAdmins = countRows(conn, "admins") == 0;

            if (!seedExams && !seedAdmins) {
                log.info("Database already initialized; skipping seed.");
                return;
            }

            List<String> statements = loadInsertStatementsFromSeed();
            try (Statement st = conn.createStatement()) {
                for (String sql : statements) {
                    String upper = sql.toUpperCase();
                    if (seedExams && upper.startsWith("INSERT INTO EXAMS")) {
                        st.execute(sql);
                    } else if (seedAdmins && upper.startsWith("INSERT INTO ADMINS")) {
                        // Allow overriding default admin credentials via environment variables in cloud deploys
                        String adminUser = System.getenv("ADMIN_USERNAME");
                        String adminPass = System.getenv("ADMIN_PASSWORD");
                        if (adminUser != null && !adminUser.isBlank() && adminPass != null && !adminPass.isBlank()) {
                            try (PreparedStatement ps = conn.prepareStatement(
                                    "INSERT INTO admins (username, password) VALUES (?, ?)")) {
                                ps.setString(1, adminUser.trim());
                                ps.setString(2, adminPass.trim());
                                ps.executeUpdate();
                            }
                        } else {
                            st.execute(sql);
                        }
                    }
                }
            }
            log.info("Database schema and seed data initialized (exams={}, admins={}).",
                    countRows(conn, "exams"), countRows(conn, "admins"));
        } catch (Exception e) {
            log.warn("Database auto-initialization skipped or failed: {}", e.getMessage());
        }
    }

    private static long countRows(Connection conn, String tableName) throws SQLException {
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM " + tableName)) {
            return rs.next() ? rs.getLong(1) : 0;
        }
    }

    private static List<String> loadInsertStatementsFromSeed() throws Exception {
        List<String> statements = new ArrayList<>();
        ClassPathResource resource = new ClassPathResource("database.sql");
        if (!resource.exists()) {
            return statements;
        }

        StringBuilder current = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("--")) {
                    continue;
                }
                if (current.length() > 0) {
                    current.append(' ');
                }
                current.append(trimmed);

                if (trimmed.endsWith(";")) {
                    String stmt = current.substring(0, current.length() - 1).trim();
                    if (!stmt.isEmpty()) {
                        statements.add(stmt);
                    }
                    current.setLength(0);
                }
            }
        }
        return statements;
    }
}
