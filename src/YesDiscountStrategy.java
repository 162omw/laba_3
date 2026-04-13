public class YesDiscountStrategy implements DiscountStrategy {
    private final double percent;

    public YesDiscountStrategy(double percent) {
        if (percent < 0 || percent > 99) {
            throw new IllegalArgumentException(
                    "Процент скидки должен быть в диапазоне 0..99");
        }
        this.percent = percent;
    }

    @Override
    public double apply(double basePrice) {
        return basePrice * (1 - percent / 100.0);
    }

    @Override
    public String name() {
        return "Скидка " + percent + "%";
    }

    public double getPercent() {
        return percent;
    }
}
