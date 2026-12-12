package model;

import java.time.LocalDate;
import java.time.Period;

public class StudentProfile {
    private String name;
    private LocalDate dob;
    private int age;
    private String gender;                 // "Male", "Female", "Other"
    private String state;                  // Current resident state
    private String domicile;               // Domicile state
    private String category;               // "General", "EWS", "OBC", "BC", "MBC", "SC", "ST", "PwBD", "Ex-serviceman"
    private String educationLevel;          // "10th", "12th", "Diploma", "UG Degree", "PG Degree"
    private String degreeAndStream;        // e.g. "B.E/B.Tech (Computer Science)", "B.Sc (Maths)"
    private Double percentage;             // e.g. 78.5
    private Integer passingYear;           // e.g. 2023
    private String languagesKnown;         // e.g. "Tamil, English, Hindi"
    private int experienceYears = 0;       // e.g. 0, 1, 2+
    private String typingSkill;            // "None", "English Lower", "English Higher", "Tamil Lower", "Tamil Higher", "Both English & Tamil Higher"
    private String drivingLicense;         // "None", "Two-Wheeler", "LMV", "HMV"
    private Integer heightCm;              // e.g. 172
    private Integer chestCm;               // e.g. 84

    public StudentProfile() {}

    // Convenience calculation of age from DOB or fallback to explicit age
    public int calculateEffectiveAge(LocalDate asOfDate) {
        if (dob != null && asOfDate != null) {
            return Period.between(dob, asOfDate).getYears();
        }
        if (dob != null) {
            return Period.between(dob, LocalDate.now()).getYears();
        }
        return age > 0 ? age : 21;
    }

    // Getters and Setters
    public String getName() {
        return name != null ? name : "";
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender != null ? gender : "Male";
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getState() {
        return state != null ? state : "Tamil Nadu";
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getDomicile() {
        return domicile != null ? domicile : getState();
    }

    public void setDomicile(String domicile) {
        this.domicile = domicile;
    }

    public String getCategory() {
        return category != null ? category : "General";
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getEducationLevel() {
        return educationLevel != null ? educationLevel : "UG Degree";
    }

    public void setEducationLevel(String educationLevel) {
        this.educationLevel = educationLevel;
    }

    public String getDegreeAndStream() {
        return degreeAndStream != null ? degreeAndStream : "General";
    }

    public void setDegreeAndStream(String degreeAndStream) {
        this.degreeAndStream = degreeAndStream;
    }

    public Double getPercentage() {
        return percentage;
    }

    public void setPercentage(Double percentage) {
        this.percentage = percentage;
    }

    public Integer getPassingYear() {
        return passingYear;
    }

    public void setPassingYear(Integer passingYear) {
        this.passingYear = passingYear;
    }

    public String getLanguagesKnown() {
        return languagesKnown != null ? languagesKnown : "Tamil, English";
    }

    public void setLanguagesKnown(String languagesKnown) {
        this.languagesKnown = languagesKnown;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    public String getTypingSkill() {
        return typingSkill != null ? typingSkill : "None";
    }

    public void setTypingSkill(String typingSkill) {
        this.typingSkill = typingSkill;
    }

    public String getDrivingLicense() {
        return drivingLicense != null ? drivingLicense : "None";
    }

    public void setDrivingLicense(String drivingLicense) {
        this.drivingLicense = drivingLicense;
    }

    public Integer getHeightCm() {
        return heightCm != null ? heightCm : 0;
    }

    public void setHeightCm(Integer heightCm) {
        this.heightCm = heightCm;
    }

    public Integer getChestCm() {
        return chestCm != null ? chestCm : 0;
    }

    public void setChestCm(Integer chestCm) {
        this.chestCm = chestCm;
    }
}
