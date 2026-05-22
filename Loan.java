public class Loan {
    private String loanId;
    private int customerId;
    private String loanType;
    private double principalAmount;
    private double rateOfInterest;
    private int timeInYears;

    public Loan(String loanId, int customerId, String loanType, double principalAmount,
               double rateOfInterest, int timeInYears) {
        this.loanId = loanId;
        this.customerId = customerId;
        this.loanType = loanType;
        this.principalAmount = principalAmount;
        this.rateOfInterest = rateOfInterest;
        this.timeInYears = timeInYears;
    }

    public double calculateSimpleInterest() {
        return (principalAmount * rateOfInterest * timeInYears) / 100;
    }

    public double calculateCompoundInterest() {
        double amount = principalAmount * Math.pow(1 + (rateOfInterest / 100.0), timeInYears);
        return amount - principalAmount;
    }

    public double getTotalWithSimpleInterest() {
        return principalAmount + calculateSimpleInterest();
    }

    public double getTotalWithCompoundInterest() {
        return principalAmount + calculateCompoundInterest();
    }

    public void displayLoanDetails() {
        System.out.println("Loan ID: " + loanId);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Loan Type: " + loanType);
        System.out.println("Principal Amount: ₹" + principalAmount);
        System.out.println("Rate of Interest: " + rateOfInterest + "%");
        System.out.println("Time Period: " + timeInYears + " years");
    }

    public String getLoanId() {
        return loanId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getLoanType() {
        return loanType;
    }

    public double getPrincipalAmount() {
        return principalAmount;
    }

    public double getRateOfInterest() {
        return rateOfInterest;
    }

    public int getTimeInYears() {
        return timeInYears;
    }

    public void setLoanId(String loanId) {
        this.loanId = loanId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }

    public void setPrincipalAmount(double principalAmount) {
        this.principalAmount = principalAmount;
    }

    public void setRateOfInterest(double rateOfInterest) {
        this.rateOfInterest = rateOfInterest;
    }

    public void setTimeInYears(int timeInYears) {
        this.timeInYears = timeInYears;
    }
}
