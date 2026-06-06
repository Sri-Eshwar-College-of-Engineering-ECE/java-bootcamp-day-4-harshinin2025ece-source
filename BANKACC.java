
class BankAccount {
    int accountNumber;
    double balance;

    static String bankName = "State Bank";

    BankAccount(int accNo, double bal) {
        accountNumber = accNo;
        balance = bal;
    }

    void display() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println();
    }

    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(100, 5700);
        BankAccount a2 = new BankAccount(101, 8900);

        a1.display();
        a2.display();
    }
}