public class Customer {
    private String name;
    private double creditLimit;
    private String emailaddress;

    public Customer() {
        this("Default", "Default" );
    }

    public Customer(String name, String emailaddress) {
        this(name, 100.0, emailaddress);
    }

    public Customer(String name, double creditLimit, String emailaddress) {
        this.name = name;
        this.creditLimit = creditLimit;
        this.emailaddress = emailaddress;
    }

    public String getName(){
        return this.name;
    }

    public double getCreditLimit(){
        return this.creditLimit;
    }

    public String getEmailaddress(){
        return this.emailaddress;
    }

}
