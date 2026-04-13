public class NoDiscountStrategy implements DiscountStrategy {
    @Override
    public double apply(double basePrice) {
        return basePrice;
    }

    @Override
    public String name() {
        return "Без скидки";
    }
}
