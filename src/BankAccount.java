public abstract class BankAccount {
    private String owner;
    private int balance;

    protected BankAccount(String owner, int balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public abstract int getMonthlyFee();

    public void chargeMonthlyFee() {
        int fee = getMonthlyFee();
        if (fee > 0) {
            withdraw(fee);
        }
    }

    public String getOwner() {
        return owner;
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        if(amount <= 0){
            throw new IllegalArgumentException("Сумма должна быть больше нуля");
        }
        balance += amount;
    }

    public void withdraw(int amount) {
        if(amount <= 0){
            throw new IllegalArgumentException("нельзя снять 0 или меньше");
        }
        if(balance < amount){
            throw new IllegalStateException("Недостаточно средств");
        }
        balance -= amount;
    }

    @Override
    public String toString() {
        return String.format("%s: %d", owner, balance);
    }
}


