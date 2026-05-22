public class Customer extends Person {

    private int accountNumber;
    private double balance;
    private boolean loanTaken;
    private double salary;

    public Customer(int personId, String name, String phoneNumber,
                    int accountNumber, double balance,
                    double salary, boolean loanTaken) {

        super(personId, name, phoneNumber);

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.salary = salary;
        this.loanTaken = loanTaken;
    }

    public Customer(int personId, String name, String phoneNumber,
                    int accountNumber, double salary) {

        super(personId, name, phoneNumber);

        this.accountNumber = accountNumber;
        this.balance = 0;
        this.salary = salary;
        this.loanTaken = false;
    }

    @Override
    public void displayDetails() {

        System.out.println("=========================================");
        System.out.println("Customer ID : " + getPersonId());
        System.out.println("Name        : " + getName());
        System.out.println("Phone       : " + getPhoneNumber());
        System.out.println("Account No  : " + accountNumber);
        System.out.println("Balance     : ₹" + balance);
        System.out.println("Salary      : ₹" + salary);
        System.out.println("Loan Taken  : " + loanTaken);
        System.out.println("-----------------------------------------");
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isLoanTaken() {
        return loanTaken;
    }

    public double getSalary() {
        return salary;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setLoanTaken(boolean loanTaken) {
        this.loanTaken = loanTaken;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getMaxEligibleLoan() {

        if (salary < 25000) {
            return 200000;
        }

        if (salary >= 25000 && salary <= 50000) {
            return 500000;
        }

        return 1000000;
    }
}