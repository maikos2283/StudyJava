public class CurrentAccount extends BankAccount {

    private static final int MONTHLY_FEE = 1000;

    public CurrentAccount(String owner, int balance) {
        super(owner, balance);
    }

    @Override
    public int getMonthlyFee() {
        return MONTHLY_FEE;
    }
}
