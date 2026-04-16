package com.empresa.backend.dtos.analysis;

import java.util.List;

/**
 * Agrupa los indicadores de empleados del dashboard.
 */
public class EmployeesAnalysisDto {

    private List<EmployeeRankingDto> topSeniorityEmployees;
    private List<EmployeeRankingDto> topRecentEmployees;
    private List<LabelValueDto> seniorityDistribution;
    private List<LabelValueDto> registrationsByYear;
    private List<LabelValueDto> deregistrationsByYear;
    private List<YearChangeDto> highestGrowthYears;
    private List<YearChangeDto> highestDecreaseYears;
    private List<LabelValueDto> maritalStatusDistribution;
    private List<LabelValueDto> ageDistribution;
    private Double averageAge;
    private Double ageStandardDeviation;

    public EmployeesAnalysisDto() {
    }

    public List<EmployeeRankingDto> getTopSeniorityEmployees() {
        return topSeniorityEmployees;
    }

    public void setTopSeniorityEmployees(List<EmployeeRankingDto> topSeniorityEmployees) {
        this.topSeniorityEmployees = topSeniorityEmployees;
    }

    public List<EmployeeRankingDto> getTopRecentEmployees() {
        return topRecentEmployees;
    }

    public void setTopRecentEmployees(List<EmployeeRankingDto> topRecentEmployees) {
        this.topRecentEmployees = topRecentEmployees;
    }

    public List<LabelValueDto> getSeniorityDistribution() {
        return seniorityDistribution;
    }

    public void setSeniorityDistribution(List<LabelValueDto> seniorityDistribution) {
        this.seniorityDistribution = seniorityDistribution;
    }

    public List<LabelValueDto> getRegistrationsByYear() {
        return registrationsByYear;
    }

    public void setRegistrationsByYear(List<LabelValueDto> registrationsByYear) {
        this.registrationsByYear = registrationsByYear;
    }

    public List<LabelValueDto> getDeregistrationsByYear() {
        return deregistrationsByYear;
    }

    public void setDeregistrationsByYear(List<LabelValueDto> deregistrationsByYear) {
        this.deregistrationsByYear = deregistrationsByYear;
    }

    public List<YearChangeDto> getHighestGrowthYears() {
        return highestGrowthYears;
    }

    public void setHighestGrowthYears(List<YearChangeDto> highestGrowthYears) {
        this.highestGrowthYears = highestGrowthYears;
    }

    public List<YearChangeDto> getHighestDecreaseYears() {
        return highestDecreaseYears;
    }

    public void setHighestDecreaseYears(List<YearChangeDto> highestDecreaseYears) {
        this.highestDecreaseYears = highestDecreaseYears;
    }

    public List<LabelValueDto> getMaritalStatusDistribution() {
        return maritalStatusDistribution;
    }

    public void setMaritalStatusDistribution(List<LabelValueDto> maritalStatusDistribution) {
        this.maritalStatusDistribution = maritalStatusDistribution;
    }

    public List<LabelValueDto> getAgeDistribution() {
        return ageDistribution;
    }

    public void setAgeDistribution(List<LabelValueDto> ageDistribution) {
        this.ageDistribution = ageDistribution;
    }

    public Double getAverageAge() {
        return averageAge;
    }

    public void setAverageAge(Double averageAge) {
        this.averageAge = averageAge;
    }

    public Double getAgeStandardDeviation() {
        return ageStandardDeviation;
    }

    public void setAgeStandardDeviation(Double ageStandardDeviation) {
        this.ageStandardDeviation = ageStandardDeviation;
    }
}