package bank;

import java.io.FileWriter;
import java.io.IOException;

public class BankApp {
    public static void main(String[] args) {

        SavingsAccount s = new SavingsAccount(101, "Hemraj", 5000);

        s.deposit(1000);
        s.withdraw(2000);
        s.display();

        try {
            FileWriter fw = new FileWriter("bankdata.txt", true);
            fw.write(s.accNo + "," + s.name + "," + s.balance + "\n");
            fw.close();
            System.out.println("Account data saved to file");
        } catch (IOException e) {
            System.out.println("File error");
        }
    }
}
