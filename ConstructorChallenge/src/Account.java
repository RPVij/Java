public class Account {
    private static String bankName = "IDBI";

    public void printBankName(String bank){
        this.bankName = bank;
        System.out.println(this.bankName);
    }
}
