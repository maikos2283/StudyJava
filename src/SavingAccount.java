public class SavingAccount extends BankAccount implements InterestBearing {
    private final int ratePercent;
    public static final int MIN_BALANCE = 500;
    public static final int MONTHLY_FEE = 0;

    public SavingAccount(String owner, int balance, int ratePercent) {
        super(owner, balance);
        if (ratePercent < 0 || ratePercent > 100) {
            throw new IllegalArgumentException("Ставка может быть только в диапозоне от 0 до 100");
        }
        this.ratePercent = ratePercent;
    }

    @Override
    public void addInterest() {
        int interest = getBalance() * ratePercent / 100;

        if (interest > 0) {
            deposit(interest);
        }
    }

    @Override
    public void withdraw(int amount) {
        if ((amount + MIN_BALANCE) > getBalance()) {
            throw new IllegalStateException("На счету должно остаться минимум " + MIN_BALANCE + " тенге");
        }
        super.withdraw(amount);
    }

    @Override
    public int getMonthlyFee() {
        return MONTHLY_FEE;
    }
}
