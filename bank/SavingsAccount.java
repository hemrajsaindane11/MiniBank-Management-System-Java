package bank;

public class SavingsAccount extends BankAccount {

    public SavingsAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    public void deposit(double amt) {
        balance += amt;
    }

    public void withdraw(double amt) {
        if (amt > balance) {
            throw new ArithmeticException("Insufficient Balance");
        }
        balance -= amt;
    }
}
