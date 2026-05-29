package com.micro.ordersconsumer.model;
public class RepaymentPerformanceSummary {
private int totalPaymentsMade;
private int totalInstallments;
private int latePayments;
private int delinquencyEvents;

public int getTotalPaymentsMade() { return totalPaymentsMade; }

public void setTotalPaymentsMade(int totalPaymentsMade) { this.totalPaymentsMade = totalPaymentsMade; }

public int getTotalInstallments() { return totalInstallments; }


public void setTotalInstallments(int totalInstallments) { this.totalInstallments = totalInstallments; }


public int getLatePayments() { return latePayments; }

public void setLatePayments(int latePayments) { this.latePayments = latePayments; }

public int getDelinquencyEvents() { return delinquencyEvents; }


public void setDelinquencyEvents(int delinquencyEvents) { this.delinquencyEvents = delinquencyEvents; }


}
