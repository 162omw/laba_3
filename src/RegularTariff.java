public class RegularTariff extends TariffBase {
    public RegularTariff(Direction direction, double basePrice) {
        super(direction, basePrice, new NoDiscountStrategy());
    }

    @Override
    public String getType() {
        return "Обычный тариф";
    }
}
