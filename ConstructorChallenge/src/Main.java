public class Main {
    public static void main(String[] args) {
        Customer a = new Customer("A", 1000.00, "a2a.com");
        System.out.println(a.getName());
        System.out.println(a.getEmailaddress());
        System.out.println(a.getCreditLimit());

        Customer b = new Customer("B", "b2b.com");
        System.out.println(b.getName());
        System.out.println(b.getEmailaddress());
        System.out.println(b.getCreditLimit());

        Customer c = new Customer();
        System.out.println(c.getName());
        System.out.println(c.getEmailaddress());
        System.out.println(c.getCreditLimit());

        Account account1 = new Account();
        Account account2 = new Account();

        account1.printBankName("HDFC");
        account2.printBankName("IDFC");

    }
}
