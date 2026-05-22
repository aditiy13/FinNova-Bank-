public class BankAccount {

   private int accountNumber;
   private double balance;

   public BankAccount(int accountNumber, double balance) throws InvalidAmountException {

      if (balance < 0) {
         throw new InvalidAmountException("Initial balance cannot be negative.");
      }

      this.accountNumber = accountNumber;
      this.balance = balance;
   }

   public void deposit(double amount) throws InvalidAmountException {

      if (amount < 0) {
         throw new InvalidAmountException("Amount cannot be negative.");
      }

      if (amount == 0) {
         throw new InvalidAmountException("Amount cannot be zero.");
      }

      this.balance += amount;
   }

   public void withdraw(double amount)
         throws InvalidAmountException, InsufficientBalanceException {

      if (amount < 0) {
         throw new InvalidAmountException("Amount cannot be negative.");
      }

      if (amount == 0) {
         throw new InvalidAmountException("Amount cannot be zero.");
      }

      if (amount > this.balance) {
         throw new InsufficientBalanceException(
               "Cannot withdraw amount greater than balance.");
      }

      this.balance -= amount;
   }

   public double checkBalance() {
      return this.balance;
   }

   public void setBalance(double balance) throws InvalidAmountException {

      if (balance < 0) {
         throw new InvalidAmountException("Balance cannot be negative.");
      }

      this.balance = balance;
   }

   public int getAccountNumber() {
      return this.accountNumber;
   }

   public double getBalance() {
      return this.balance;
   }
}