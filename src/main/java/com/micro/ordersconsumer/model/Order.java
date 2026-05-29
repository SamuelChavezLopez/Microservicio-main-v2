package com.micro.ordersconsumer.model;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection = "orders")
public class Order {
@Id
private String id;
private String loanArrangementId;
private String customerReference;
private String restructureRequestId;
private String currentOutstandingBalance;
private String currentInterestRate;
private String currentMonthlyPaymentAmount;
private String delinquencyStatus;
private int daysPastDue;
private String restructureType;
private int proposedNewTerm;
private String proposedNewInterestRate;
private String proposedNewMonthlyPayment;
private FeesAndCharges feesAndCharges;
private EligibilityEvaluationSummary eligibilityEvaluationSummary;
private RepaymentPerformanceSummary repaymentPerformanceSummary;

public String getId() { return id; }

public void setId(String id) { this.id = id; }

public String getLoanArrangementId() { return loanArrangementId; }

public void setLoanArrangementId(String loanArrangementId) { this.loanArrangementId = loanArrangementId; }

public String getCustomerReference() { return customerReference; }

public void setCustomerReference(String customerReference) { this.customerReference = customerReference; }

public String getRestructureRequestId() { return restructureRequestId; }

public void setRestructureRequestId(String restructureRequestId) { this.restructureRequestId = restructureRequestId; }

public String getCurrentOutstandingBalance() { return currentOutstandingBalance; }

public void setCurrentOutstandingBalance(String currentOutstandingBalance) { this.currentOutstandingBalance = currentOutstandingBalance; }

public String getCurrentInterestRate() { return currentInterestRate; }

public void setCurrentInterestRate(String currentInterestRate) { this.currentInterestRate = currentInterestRate; }

public String getCurrentMonthlyPaymentAmount() { return currentMonthlyPaymentAmount; }

public void setCurrentMonthlyPaymentAmount(String currentMonthlyPaymentAmount) { this.currentMonthlyPaymentAmount = currentMonthlyPaymentAmount; }

public String getDelinquencyStatus() { return delinquencyStatus; }


public void setDelinquencyStatus(String delinquencyStatus) { this.delinquencyStatus = delinquencyStatus; }

public int getDaysPastDue() { return daysPastDue; }

public void setDaysPastDue(int daysPastDue) { this.daysPastDue = daysPastDue; }

public String getRestructureType() { return restructureType; }

public void setRestructureType(String restructureType) { this.restructureType = restructureType; }

public int getProposedNewTerm() { return proposedNewTerm; }

public void setProposedNewTerm(int proposedNewTerm) { this.proposedNewTerm = proposedNewTerm; }

public String getProposedNewInterestRate() { return proposedNewInterestRate; }

public void setProposedNewInterestRate(String proposedNewInterestRate) { this.proposedNewInterestRate = proposedNewInterestRate; }

public String getProposedNewMonthlyPayment() { return proposedNewMonthlyPayment; }

public void setProposedNewMonthlyPayment(String proposedNewMonthlyPayment) { this.proposedNewMonthlyPayment = proposedNewMonthlyPayment; }

public FeesAndCharges getFeesAndCharges() { return feesAndCharges; }

public void setFeesAndCharges(FeesAndCharges feesAndCharges) { this.feesAndCharges = feesAndCharges; }

public EligibilityEvaluationSummary getEligibilityEvaluationSummary() { return eligibilityEvaluationSummary; }

public void setEligibilityEvaluationSummary(EligibilityEvaluationSummary eligibilityEvaluationSummary) { this.eligibilityEvaluationSummary = eligibilityEvaluationSummary; }

public RepaymentPerformanceSummary getRepaymentPerformanceSummary() { return repaymentPerformanceSummary; }


public void setRepaymentPerformanceSummary(RepaymentPerformanceSummary repaymentPerformanceSummary) { this.repaymentPerformanceSummary = repaymentPerformanceSummary; }


}