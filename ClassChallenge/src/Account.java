public class Account {
    private int accountNumber;
    private double accountBalance;
    private String customerName;
    private String email;
    private int phoneNumber;

    public Account(){
        this(555555, 2.50, "Default", "Default", 123456789);
        System.out.println("Empty constructor called");
    }

    public Account(int accountNumber, double accountBalance, String customerName, String email, int phoneNumber){
        System.out.println("Account constructor with parameters called!");
        this.accountNumber = accountNumber;
        this.accountBalance = accountBalance;
        this.customerName = customerName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public double depositFunds(double amount) {
        this.accountBalance += amount;
        return this.accountBalance;
    }

    public double withdrawFunds(double amount) {
        double balance = this.accountBalance -  amount;
        if(balance < 0) {
            System.out.println("Insufficient funds!");
            return -1;
        }
        this.accountBalance = balance;
        return this.accountBalance;
    }
}
