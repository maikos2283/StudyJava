public class Bond implements InterestBearing {
    private final String owner;
    private int nominal;
    private final int ratePercent;

    public Bond(String owner, int nominal, int ratePercent) {
        if (ratePercent < 0 || ratePercent > 100) {
            throw new IllegalArgumentException("Ставка может быть только в диапозоне от 0 до 100");
        }
        if (nominal <= 0) {
            throw new IllegalArgumentException("Номинал должен быть больше нуля");
        }
        this.owner = owner;
        this.nominal = nominal;
        this.ratePercent = ratePercent;
    }

    @Override
    public void addInterest() {
        int interest = nominal * ratePercent / 100;
        if (interest > 0) {
            nominal += interest;
        }
    }

    @Override
    public String toString() {
        return "Облигация " + owner + ": " + nominal;
    }
}
