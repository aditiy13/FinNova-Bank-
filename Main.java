import java.text.SimpleDateFormat;
import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static HashMap<Integer, Customer> customerList = new HashMap<>();
    static ArrayList<Loan> loanList = new ArrayList<>();
    static LinkedList<String> transactionList = new LinkedList<>();

    static final String BANK = "Nova Bank";

    public static void main(String[] args) {

        loadData();

        System.out.println("\n==================================");
        System.out.println(" Welcome to " + BANK);
        System.out.println("==================================");

        int choice;

        do {
            menu();

            System.out.print("Enter your choice : ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addCustomer();
                    break;

                case 2:
                    displayCustomers();
                    break;

                case 3:
                    createLoan();
                    break;

                case 4:
                    simpleInterest();
                    break;

                case 5:
                    compoundInterest();
                    break;

                case 6:
                    depositMoney();
                    break;

                case 7:
                    withdrawMoney();
                    break;

                case 8:
                    showTransactions();
                    break;

                case 9:
                    searchCustomer();
                    break;

                case 10:
                    generateReport();
                    break;

                case 11:
                    saveAndExit();
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 11);
    }

    static void menu() {

        System.out.println("\n----------- MENU -----------");
        System.out.println("1. Add Customer");
        System.out.println("2. View Customers");
        System.out.println("3. Create Loan");
        System.out.println("4. Simple Interest");
        System.out.println("5. Compound Interest");
        System.out.println("6. Deposit Money");
        System.out.println("7. Withdraw Money");
        System.out.println("8. Transaction History");
        System.out.println("9. Search Customer");
        System.out.println("10. Generate Report");
        System.out.println("11. Exit");
        System.out.println("-----------------------------");
    }

    static void addCustomer() {

        try {

            System.out.print("Enter Customer ID : ");
            int id = sc.nextInt();

            if (customerList.containsKey(id)) {
                System.out.println("Customer already exists!");
                return;
            }

            sc.nextLine();

            System.out.print("Enter Name : ");
            String name = sc.nextLine();

            System.out.print("Enter Phone Number : ");
            String phone = sc.nextLine();

            System.out.print("Enter Account Number : ");
            int accNo = sc.nextInt();

            System.out.print("Enter Initial Balance : ");
            double balance = sc.nextDouble();

            System.out.print("Enter Monthly Salary : ");
            double salary = sc.nextDouble();

            Customer c = new Customer(id, name, phone, accNo, balance, salary, false);

            customerList.put(id, c);

            System.out.println("Customer added successfully!");

        } catch (Exception e) {
            System.out.println("Invalid input!");
            sc.nextLine();
        }
    }

    static void displayCustomers() {

        if (customerList.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }

        for (Customer c : customerList.values()) {
            c.displayDetails();
        }
    }

    static void createLoan() {

        try {

            System.out.print("Enter Customer ID : ");
            int id = sc.nextInt();

            if (!customerList.containsKey(id)) {
                System.out.println("Customer not found!");
                return;
            }

            Customer c = customerList.get(id);

            sc.nextLine();

            System.out.print("Enter Loan ID : ");
            String loanId = sc.nextLine();

            System.out.print("Enter Loan Type : ");
            String type = sc.nextLine();

            System.out.print("Enter Loan Amount : ");
            double amount = sc.nextDouble();

            System.out.print("Enter Interest Rate : ");
            double rate = sc.nextDouble();

            System.out.print("Enter Time (Years) : ");
            int years = sc.nextInt();

            if (amount > c.getMaxEligibleLoan()) {
                System.out.println("Loan amount exceeds eligibility.");
                return;
            }

            Loan loan = new Loan(loanId, id, type, amount, rate, years);

            loanList.add(loan);

            c.setLoanTaken(true);

            c.setBalance(c.getBalance() + amount);

            String msg = "[" + getTime() + "] Loan Approved for Customer " + id;
            FileHandler.addTransaction(transactionList, msg);

            System.out.println("Loan created successfully!");

        } catch (Exception e) {
            System.out.println("Invalid data entered!");
            sc.nextLine();
        }
    }

    static void simpleInterest() {

        System.out.print("Enter Principal Amount : ");
        double p = sc.nextDouble();

        System.out.print("Enter Rate : ");
        double r = sc.nextDouble();

        System.out.print("Enter Time : ");
        int t = sc.nextInt();

        double si = (p * r * t) / 100;

        System.out.println("Simple Interest = " + si);
        System.out.println("Total Amount = " + (p + si));
    }

    static void compoundInterest() {

        System.out.print("Enter Principal Amount : ");
        double p = sc.nextDouble();

        System.out.print("Enter Rate : ");
        double r = sc.nextDouble();

        System.out.print("Enter Time : ");
        int t = sc.nextInt();

        double amount = p * Math.pow((1 + r / 100), t);

        System.out.println("Compound Interest = " + (amount - p));
        System.out.println("Total Amount = " + amount);
    }

    static void depositMoney() {

        System.out.print("Enter Account Number : ");
        int acc = sc.nextInt();

        System.out.print("Enter Deposit Amount : ");
        double money = sc.nextDouble();

        Customer c = findCustomer(acc);

        if (c == null) {
            System.out.println("Account not found!");
            return;
        }

        c.setBalance(c.getBalance() + money);

        String msg = "[" + getTime() + "] Deposited " + money;
        FileHandler.addTransaction(transactionList, msg);

        System.out.println("Money deposited successfully!");
    }

    static void withdrawMoney() {

        System.out.print("Enter Account Number : ");
        int acc = sc.nextInt();

        System.out.print("Enter Withdraw Amount : ");
        double money = sc.nextDouble();

        Customer c = findCustomer(acc);

        if (c == null) {
            System.out.println("Account not found!");
            return;
        }

        if (money > c.getBalance()) {
            System.out.println("Insufficient balance!");
            return;
        }

        c.setBalance(c.getBalance() - money);

        String msg = "[" + getTime() + "] Withdrawn " + money;
        FileHandler.addTransaction(transactionList, msg);

        System.out.println("Withdrawal successful!");
    }

    static void showTransactions() {

        if (transactionList.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        for (String s : transactionList) {
            System.out.println(s);
        }
    }

    static void searchCustomer() {

        System.out.print("Enter Customer ID : ");
        int id = sc.nextInt();

        if (!customerList.containsKey(id)) {
            System.out.println("Customer not found!");
            return;
        }

        Customer c = customerList.get(id);

        System.out.println("\nCustomer Details");
        System.out.println("Name : " + c.getName());
        System.out.println("Balance : " + c.getBalance());
        System.out.println("Salary : " + c.getSalary());
    }

    static void generateReport() {

        System.out.println("\n----- BANK REPORT -----");

        System.out.println("Total Customers : " + customerList.size());

        double totalLoan = 0;

        for (Loan l : loanList) {
            totalLoan += l.getPrincipalAmount();
        }

        System.out.println("Total Loans Issued : " + totalLoan);

        double totalBalance = 0;

        for (Customer c : customerList.values()) {
            totalBalance += c.getBalance();
        }

        System.out.println("Total Bank Balance : " + totalBalance);
    }

    static Customer findCustomer(int accNo) {

        for (Customer c : customerList.values()) {

            if (c.getAccountNumber() == accNo) {
                return c;
            }
        }

        return null;
    }

    static String getTime() {

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy hh:mm a");

        return sdf.format(new Date());
    }

    static void loadData() {

        FileHandler.loadCustomers(customerList);
        FileHandler.loadLoans(loanList);
        FileHandler.loadTransactions(transactionList);
    }

    static void saveAndExit() {

        FileHandler.saveCustomers(customerList);
        FileHandler.saveLoans(loanList);
        FileHandler.saveTransactions(transactionList);

        System.out.println("\nData saved successfully!");
        System.out.println("Thank you for using " + BANK);

        sc.close();
    }
}