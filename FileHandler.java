import java.io.*;
import java.util.*;

public class FileHandler {
    private static final String CUSTOMERS_FILE = "customers.txt";
    private static final String LOANS_FILE = "loans.txt";
    private static final String TRANSACTIONS_FILE = "transactions.txt";

    public static void loadCustomers(HashMap<Integer, Customer> customers) {
        try (BufferedReader reader = new BufferedReader(new FileReader(CUSTOMERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                String[] parts = line.split(",");
                if (parts.length >= 7) {
                    int customerId = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String phone = parts[2];
                    int accountNumber = Integer.parseInt(parts[3]);
                    double balance = Double.parseDouble(parts[4]);
                    double salary = Double.parseDouble(parts[5]);
                    boolean loanTaken = Boolean.parseBoolean(parts[6]);

                    Customer customer = new Customer(customerId, name, phone, accountNumber, balance, salary, loanTaken);
                    customers.put(customerId, customer);
                }
            }
            System.out.println("✓ Customer records loaded successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("⚠ " + CUSTOMERS_FILE + " file not found.");
            System.out.println("Creating new file...");
            createNewFile(CUSTOMERS_FILE);
        } catch (IOException e) {
            System.out.println("ERROR: IOException while loading customers - " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("ERROR: Invalid data format in " + CUSTOMERS_FILE);
        }
    }

    public static void loadLoans(ArrayList<Loan> loans) {
        try (BufferedReader reader = new BufferedReader(new FileReader(LOANS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    String loanId = parts[0];
                    int customerId = Integer.parseInt(parts[1]);
                    String loanType = parts[2];
                    double principalAmount = Double.parseDouble(parts[3]);
                    double rateOfInterest = Double.parseDouble(parts[4]);
                    int timeInYears = Integer.parseInt(parts[5]);

                    Loan loan = new Loan(loanId, customerId, loanType, principalAmount, rateOfInterest, timeInYears);
                    loans.add(loan);
                }
            }
            System.out.println("✓ Loan records loaded successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("⚠ " + LOANS_FILE + " file not found.");
            System.out.println("Creating new file...");
            createNewFile(LOANS_FILE);
        } catch (IOException e) {
            System.out.println("ERROR: IOException while loading loans - " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("ERROR: Invalid data format in " + LOANS_FILE);
        }
    }

    public static void loadTransactions(LinkedList<String> transactions) {
        try (BufferedReader reader = new BufferedReader(new FileReader(TRANSACTIONS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    transactions.add(line);
                }
            }
            System.out.println("✓ Transaction records loaded successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("⚠ " + TRANSACTIONS_FILE + " file not found.");
            System.out.println("Creating new file...");
            createNewFile(TRANSACTIONS_FILE);
        } catch (IOException e) {
            System.out.println("ERROR: IOException while loading transactions - " + e.getMessage());
        }
    }

    public static void saveCustomers(HashMap<Integer, Customer> customers) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(CUSTOMERS_FILE))) {
            for (Customer customer : customers.values()) {
                writer.println(customer.getPersonId() + "," +
                             customer.getName() + "," +
                             customer.getPhoneNumber() + "," +
                             customer.getAccountNumber() + "," +
                             customer.getBalance() + "," +
                             customer.getSalary() + "," +
                             customer.isLoanTaken());
            }
            System.out.println("✓ Customer data saved successfully.");
        } catch (IOException e) {
            System.out.println("ERROR: IOException while saving customers - " + e.getMessage());
        }
    }

    public static void saveLoans(ArrayList<Loan> loans) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(LOANS_FILE))) {
            for (Loan loan : loans) {
                writer.println(loan.getLoanId() + "," +
                             loan.getCustomerId() + "," +
                             loan.getLoanType() + "," +
                             loan.getPrincipalAmount() + "," +
                             loan.getRateOfInterest() + "," +
                             loan.getTimeInYears());
            }
            System.out.println("✓ Loan data saved successfully.");
        } catch (IOException e) {
            System.out.println("ERROR: IOException while saving loans - " + e.getMessage());
        }
    }

    public static void saveTransactions(LinkedList<String> transactions) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(TRANSACTIONS_FILE))) {
            for (String transaction : transactions) {
                writer.println(transaction);
            }
            System.out.println("✓ Transaction data saved successfully.");
        } catch (IOException e) {
            System.out.println("ERROR: IOException while saving transactions - " + e.getMessage());
        }
    }

    public static void addTransaction(LinkedList<String> transactions, String transactionMessage) {
        transactions.add(transactionMessage);
        try (PrintWriter writer = new PrintWriter(new FileWriter(TRANSACTIONS_FILE, true))) {
            writer.println(transactionMessage);
        } catch (IOException e) {
            System.out.println("ERROR: Could not log transaction - " + e.getMessage());
        }
    }

    private static void createNewFile(String filename) {
        try {
            new File(filename).createNewFile();
            System.out.println("✓ New file created: " + filename);
        } catch (IOException e) {
            System.out.println("ERROR: Could not create file - " + e.getMessage());
        }
    }
}
