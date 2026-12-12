package model;

import java.sql.Date;
import java.time.LocalDate;

public class Exam {
    private int id;
    private String examName;
    private String examCategory;
    private int minAge;
    private int maxAgeGeneral;
    private int maxAgeBc;
    private int maxAgeMbc;
    private int maxAgeScSt;
    private String requiredQualification;
    private Date cutoffDate;
    private String sourceUrl;

    // Extended Attributes for Advanced Multi-Exam Eligibility & Catalog
    private String govtType = "State Govt";            // "Central Govt" or "State Govt"
    private String recruitingAuthority = "TN Govt";    // e.g. "TNPSC", "SSC", "UPSC", "RRB", "IBPS"
    private String jobRole = "General Services";       // e.g. "Sub-Inspector", "Clerk / Assistant"
    private String notificationStatus = "Notification Awaited"; // "Notification Awaited", "Released", etc.
    private String state = "Tamil Nadu";               // "Tamil Nadu", "All India", etc.
    private String department = "General Administration";
    private int maxAgeEws = 0;
    private int maxAgeObc = 0;
    private int maxAgePwbd = 0;
    private int maxAgeEsm = 0;
    private int minHeightMale = 0;                     // in cm, 0 if not applicable
    private int minHeightFemale = 0;                   // in cm, 0 if not applicable
    private boolean requiresTyping = false;
    private boolean requiresDrivingLicense = false;
    private int experienceYears = 0;
    private String eligibleStreams = "Any";            // e.g. "Engineering", "Arts", "Science", "Any"

    public Exam() {}

    // Original constructor for backward compatibility
    public Exam(int id, String examName, String examCategory, int minAge, int maxAgeGeneral, int maxAgeBc, int maxAgeMbc, int maxAgeScSt, String requiredQualification, Date cutoffDate, String sourceUrl) {
        this.id = id;
        this.examName = examName;
        this.examCategory = examCategory;
        this.minAge = minAge;
        this.maxAgeGeneral = maxAgeGeneral;
        this.maxAgeBc = maxAgeBc;
        this.maxAgeMbc = maxAgeMbc;
        this.maxAgeScSt = maxAgeScSt;
        this.requiredQualification = requiredQualification;
        this.cutoffDate = cutoffDate;
        this.sourceUrl = sourceUrl;
    }

    public Exam(String examName, String examCategory, int minAge, int maxAgeGeneral, int maxAgeBc, int maxAgeMbc, int maxAgeScSt, String requiredQualification, Date cutoffDate, String sourceUrl) {
        this.examName = examName;
        this.examCategory = examCategory;
        this.minAge = minAge;
        this.maxAgeGeneral = maxAgeGeneral;
        this.maxAgeBc = maxAgeBc;
        this.maxAgeMbc = maxAgeMbc;
        this.maxAgeScSt = maxAgeScSt;
        this.requiredQualification = requiredQualification;
        this.cutoffDate = cutoffDate;
        this.sourceUrl = sourceUrl;
    }

    public Exam(int id, String examName, int minAge, int maxAgeGeneral, int maxAgeBc, int maxAgeMbc, int maxAgeScSt, String requiredQualification, Date cutoffDate, String sourceUrl) {
        this(id, examName, "TN State Govt", minAge, maxAgeGeneral, maxAgeBc, maxAgeMbc, maxAgeScSt, requiredQualification, cutoffDate, sourceUrl);
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getExamName() {
        return examName;
    }

    public void setExamName(String examName) {
        this.examName = examName;
    }

    public String getExamCategory() {
        return examCategory != null ? examCategory : "TN State Govt";
    }

    public void setExamCategory(String examCategory) {
        this.examCategory = examCategory;
    }

    public int getMinAge() {
        return minAge;
    }

    public void setMinAge(int minAge) {
        this.minAge = minAge;
    }

    public int getMaxAgeGeneral() {
        return maxAgeGeneral;
    }

    public void setMaxAgeGeneral(int maxAgeGeneral) {
        this.maxAgeGeneral = maxAgeGeneral;
    }

    public int getMaxAgeBc() {
        return maxAgeBc;
    }

    public void setMaxAgeBc(int maxAgeBc) {
        this.maxAgeBc = maxAgeBc;
    }

    public int getMaxAgeMbc() {
        return maxAgeMbc;
    }

    public void setMaxAgeMbc(int maxAgeMbc) {
        this.maxAgeMbc = maxAgeMbc;
    }

    public int getMaxAgeScSt() {
        return maxAgeScSt;
    }

    public void setMaxAgeScSt(int maxAgeScSt) {
        this.maxAgeScSt = maxAgeScSt;
    }

    public String getRequiredQualification() {
        return requiredQualification;
    }

    public void setRequiredQualification(String requiredQualification) {
        this.requiredQualification = requiredQualification;
    }

    public Date getCutoffDate() {
        return cutoffDate;
    }

    public void setCutoffDate(Date cutoffDate) {
        this.cutoffDate = cutoffDate;
    }

    public String getSourceUrl() {
        return sourceUrl;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public String getGovtType() {
        return (govtType != null && !govtType.trim().isEmpty()) ? govtType : "State Govt";
    }

    public void setGovtType(String govtType) {
        this.govtType = govtType;
    }

    public String getRecruitingAuthority() {
        return (recruitingAuthority != null && !recruitingAuthority.trim().isEmpty()) ? recruitingAuthority : "Govt Authority";
    }

    public void setRecruitingAuthority(String recruitingAuthority) {
        this.recruitingAuthority = recruitingAuthority;
    }

    public String getJobRole() {
        return (jobRole != null && !jobRole.trim().isEmpty()) ? jobRole : "Cadre / Post";
    }

    public void setJobRole(String jobRole) {
        this.jobRole = jobRole;
    }

    public String getNotificationStatus() {
        return (notificationStatus != null && !notificationStatus.trim().isEmpty()) ? notificationStatus : "Notification Awaited";
    }

    public void setNotificationStatus(String notificationStatus) {
        this.notificationStatus = notificationStatus;
    }

    public String getState() {
        return (state != null && !state.trim().isEmpty()) ? state : "All India";
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getDepartment() {
        return (department != null && !department.trim().isEmpty()) ? department : "General Services";
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getMaxAgeEws() {
        return maxAgeEws > 0 ? maxAgeEws : maxAgeGeneral;
    }

    public void setMaxAgeEws(int maxAgeEws) {
        this.maxAgeEws = maxAgeEws;
    }

    public int getMaxAgeObc() {
        return maxAgeObc > 0 ? maxAgeObc : Math.max(maxAgeBc, maxAgeGeneral + 3);
    }

    public void setMaxAgeObc(int maxAgeObc) {
        this.maxAgeObc = maxAgeObc;
    }

    public int getMaxAgePwbd() {
        return maxAgePwbd > 0 ? maxAgePwbd : maxAgeGeneral + 10;
    }

    public void setMaxAgePwbd(int maxAgePwbd) {
        this.maxAgePwbd = maxAgePwbd;
    }

    public int getMaxAgeEsm() {
        return maxAgeEsm > 0 ? maxAgeEsm : maxAgeGeneral + 3;
    }

    public void setMaxAgeEsm(int maxAgeEsm) {
        this.maxAgeEsm = maxAgeEsm;
    }

    public int getMinHeightMale() {
        return minHeightMale;
    }

    public void setMinHeightMale(int minHeightMale) {
        this.minHeightMale = minHeightMale;
    }

    public int getMinHeightFemale() {
        return minHeightFemale;
    }

    public void setMinHeightFemale(int minHeightFemale) {
        this.minHeightFemale = minHeightFemale;
    }

    public boolean isRequiresTyping() {
        return requiresTyping;
    }

    public void setRequiresTyping(boolean requiresTyping) {
        this.requiresTyping = requiresTyping;
    }

    public boolean isRequiresDrivingLicense() {
        return requiresDrivingLicense;
    }

    public void setRequiresDrivingLicense(boolean requiresDrivingLicense) {
        this.requiresDrivingLicense = requiresDrivingLicense;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    public String getEligibleStreams() {
        return eligibleStreams != null ? eligibleStreams : "Any";
    }

    public void setEligibleStreams(String eligibleStreams) {
        this.eligibleStreams = eligibleStreams;
    }

    // Helper to get LocalDate
    public LocalDate getCutoffLocalDate() {
        return cutoffDate != null ? cutoffDate.toLocalDate() : null;
    }

    // Helper to get maximum age for any category string
    public int getMaxAgeForCategory(String category) {
        if (category == null) return maxAgeGeneral;
        String normalized = category.toUpperCase().trim();
        switch (normalized) {
            case "BC":
                return maxAgeBc > 0 ? maxAgeBc : maxAgeGeneral;
            case "MBC":
                return maxAgeMbc > 0 ? maxAgeMbc : maxAgeGeneral;
            case "OBC":
                return getMaxAgeObc();
            case "EWS":
                return getMaxAgeEws();
            case "SC":
            case "ST":
            case "SC/ST":
            case "SC_ST":
                return maxAgeScSt > 0 ? maxAgeScSt : maxAgeGeneral;
            case "PWBD":
            case "PWD":
                return getMaxAgePwbd();
            case "EX-SERVICEMAN":
            case "ESM":
                return getMaxAgeEsm();
            case "GENERAL":
            default:
                return maxAgeGeneral;
        }
    }

    /**
     * Provides category relaxation description string.
     */
    public String getCategoryRelaxationText(String category) {
        if (category == null) return "No category relaxation applied (General standard limit).";
        String norm = category.toUpperCase().trim();
        int maxCat = getMaxAgeForCategory(norm);
        int diff = maxCat - maxAgeGeneral;

        if (diff > 0) {
            return norm + " category grants +" + diff + " years age relaxation (Max age: " + maxCat + " years vs General limit: " + maxAgeGeneral + " years).";
        } else if (norm.equals("GENERAL") || norm.equals("EWS")) {
            return norm + " category standard upper age limit: " + maxCat + " years.";
        } else {
            return norm + " category allowed maximum age: " + maxCat + " years.";
        }
    }
}
