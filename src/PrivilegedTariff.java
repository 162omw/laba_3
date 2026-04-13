public class PrivilegedTariff extends TariffBase {
    private final double discountPercent;

    public PrivilegedTariff(Direction direction, double basePrice, double discountPercent) {
        super(direction, basePrice, new YesDiscountStrategy(discountPercent));
        this.discountPercent = discountPercent;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    @Override
    public String getType() {
        return "Тариф со скидкой";
    }
}
