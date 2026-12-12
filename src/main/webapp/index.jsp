<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>TN Government Exam Eligibility Checker | Home</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <!-- Header Navigation -->
    <nav class="navbar">
        <div class="navbar-container">
            <a href="${pageContext.request.contextPath}/" class="navbar-brand">
                <div class="navbar-logo">TN</div>
                <span class="navbar-title">TN Govt Exam Eligibility Checker</span>
            </a>
            <ul class="navbar-nav">
                <li><a href="${pageContext.request.contextPath}/" class="nav-link active">Home</a></li>
                <li><a href="${pageContext.request.contextPath}/check-eligibility" class="nav-link">Check Eligibility</a></li>
                <li><a href="${pageContext.request.contextPath}/exams" class="nav-link">Exam List</a></li>
                <li><a href="${pageContext.request.contextPath}/admin/login" class="nav-link btn-admin">Admin Login</a></li>
            </ul>
        </div>
    </nav>

    <!-- Main Content Container -->
    <main class="container">

        <!-- Hero Section -->
        <section class="hero-section">
            <h1 class="hero-title">Tamil Nadu Government Exam Eligibility Checker</h1>
            <p class="hero-subtitle">
                Quickly verify your eligibility for Tamil Nadu public service examinations (TNPSC, TNUSRB, and more) based on your age, category, and educational qualifications.
            </p>
            <div class="hero-buttons">
                <a href="${pageContext.request.contextPath}/check-eligibility" class="btn btn-primary">
                    Check Your Eligibility Now &rarr;
                </a>
                <a href="${pageContext.request.contextPath}/exams" class="btn btn-secondary">
                    View All Exams
                </a>
            </div>
        </section>

        <!-- Feature Cards -->
        <section class="grid-3">
            <div class="feature-card">
                <div class="feature-icon">📅</div>
                <h3>Precise Age Calculation</h3>
                <p>Calculates candidate age exactly as of the official cut-off date specified in government notifications using Java date utilities.</p>
            </div>
            <div class="feature-card">
                <div class="feature-icon">🎓</div>
                <h3>Qualification Matching</h3>
                <p>Verifies educational qualification hierarchy (10th, 12th, Diploma, UG, PG) against mandatory exam requirements.</p>
            </div>
            <div class="feature-card">
                <div class="feature-icon">🏛️</div>
                <h3>Category Relaxation</h3>
                <p>Supports category-specific maximum age relaxation rules for General, BC, MBC, SC, and ST aspirants.</p>
            </div>
        </section>

        <!-- About / Disclaimer Note -->
        <section class="card">
            <div class="card-header">
                <h2 class="card-title">About the Application</h2>
                <p class="card-subtitle">Designed for aspirants preparing for Tamil Nadu public recruitment exams</p>
            </div>
            <p style="margin-bottom: 1rem;">
                This web application allows candidates to input their personal details and receive instant feedback on whether they meet the eligibility criteria for specific Tamil Nadu government examinations.
            </p>
            <div class="disclaimer-box">
                <strong>Disclaimer:</strong> Rules and eligibility data displayed in this application are sample project data. Aspirants are strongly advised to verify with official notifications published by TNPSC, TNUSRB, and official government portals.
            </div>
        </section>

    </main>

    <!-- Footer -->
    <footer class="footer">
        <p>&copy; 2026 TN Government Exam Eligibility Checker. Built with Java Servlet, JSP & MySQL.</p>
    </footer>

</body>
</html>
