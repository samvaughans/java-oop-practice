public class BankAccount {
    private double balance;
    public void deposit(double amt) {
        if (amt <= 0) throw new IllegalArgumentException("Invalid amount");
        balance += amt;
    }
    public double getBalance() { return balance; }
}
