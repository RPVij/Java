public class Main {
    public static void main(String[] args) {
        Account account = new Account(1235, 1000.0, "Johny", "j@g.ccom", 8888);
//        account.setAccountNumber(111111);
//        account.setAccountBalance(100.00);
//        account.setCustomerName("John");
//        account.setEmail("j@k.com");
//        account.setPhoneNumber(999999);

        System.out.println(account.getAccountNumber());
        System.out.println(account.getAccountBalance());
        System.out.println(account.getCustomerName());
        System.out.println(account.getEmail());
        System.out.println(account.getPhoneNumber());

        System.out.println(account.depositFunds(100.00));
        System.out.println(account.withdrawFunds(150.00));
        System.out.println(account.withdrawFunds(100.00));
        System.out.println(account.getAccountBalance());

        Account pv = new Account();
        System.out.println(pv.getAccountNumber());
        System.out.println(pv.getAccountBalance());
        System.out.println(pv.getCustomerName());
        System.out.println(pv.getEmail());
        System.out.println(pv.getPhoneNumber());
    }
}
