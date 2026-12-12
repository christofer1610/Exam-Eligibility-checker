package model;

import java.util.ArrayList;
import java.util.List;

public class ComprehensiveEligibilityResult {
    public enum Tier {
        ELIGIBLE,
        POSSIBLY_ELIGIBLE,
        NOT_ELIGIBLE
    }

    private Exam exam;
    private Tier tier = Tier.NOT_ELIGIBLE;
    private int calculatedAge;
    private int minAge;
    private int maxAllowedAge;
    private String candidateCategory;
    private String categoryRelaxationText;
    private String qualificationComparison;
    private String stateDomicileMatch;
    private List<String> exactReasons = new ArrayList<>();
    private List<String> missingRequirements = new ArrayList<>();
    private List<String> specialRequirementsAnalysis = new ArrayList<>();

    public ComprehensiveEligibilityResult() {}

    public ComprehensiveEligibilityResult(Exam exam) {
        this.exam = exam;
    }

    public Exam getExam() {
        return exam;
    }

    public void setExam(Exam exam) {
        this.exam = exam;
    }

    public Tier getTier() {
        return tier;
    }

    public void setTier(Tier tier) {
        this.tier = tier;
    }

    public boolean isEligible() {
        return tier == Tier.ELIGIBLE;
    }

    public boolean isPossiblyEligible() {
        return tier == Tier.POSSIBLY_ELIGIBLE;
    }

    public boolean isNotEligible() {
        return tier == Tier.NOT_ELIGIBLE;
    }

    public int getCalculatedAge() {
        return calculatedAge;
    }

    public void setCalculatedAge(int calculatedAge) {
        this.calculatedAge = calculatedAge;
    }

    public int getMinAge() {
        return minAge;
    }

    public void setMinAge(int minAge) {
        this.minAge = minAge;
    }

    public int getMaxAllowedAge() {
        return maxAllowedAge;
    }

    public void setMaxAllowedAge(int maxAllowedAge) {
        this.maxAllowedAge = maxAllowedAge;
    }

    public String getCandidateCategory() {
        return candidateCategory;
    }

    public void setCandidateCategory(String candidateCategory) {
        this.candidateCategory = candidateCategory;
    }

    public String getCategoryRelaxationText() {
        return categoryRelaxationText;
    }

    public void setCategoryRelaxationText(String categoryRelaxationText) {
        this.categoryRelaxationText = categoryRelaxationText;
    }

    public String getQualificationComparison() {
        return qualificationComparison;
    }

    public void setQualificationComparison(String qualificationComparison) {
        this.qualificationComparison = qualificationComparison;
    }

    public String getStateDomicileMatch() {
        return stateDomicileMatch;
    }

    public void setStateDomicileMatch(String stateDomicileMatch) {
        this.stateDomicileMatch = stateDomicileMatch;
    }

    public List<String> getExactReasons() {
        return exactReasons;
    }

    public void addExactReason(String reason) {
        this.exactReasons.add(reason);
    }

    public List<String> getMissingRequirements() {
        return missingRequirements;
    }

    public void addMissingRequirement(String missing) {
        this.missingRequirements.add(missing);
    }

    public List<String> getSpecialRequirementsAnalysis() {
        return specialRequirementsAnalysis;
    }

    public void addSpecialRequirementAnalysis(String analysis) {
        this.specialRequirementsAnalysis.add(analysis);
    }
}
