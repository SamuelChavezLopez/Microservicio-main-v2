package com.micro.ordersconsumer.model;
import java.util.Date;
public class EligibilityEvaluationSummary {
private boolean eligible;
private Date evaluationDate;
private String riskLevel;

public boolean isEligible() { return eligible; }

public void setEligible(boolean eligible) { this.eligible = eligible; }

public Date getEvaluationDate() { return evaluationDate; }

public void setEvaluationDate(Date evaluationDate) { this.evaluationDate = evaluationDate; }


public String getRiskLevel() { return riskLevel; }

public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }


}
