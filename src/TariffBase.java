public abstract class TariffBase {
    protected final Direction direction;
    protected final double basePrice;
    protected final DiscountStrategy strategy;

    protected TariffBase(Direction direction, double basePrice, DiscountStrategy strategy) {
        if (direction == null) throw new IllegalArgumentException("Направление не указано");
        if (basePrice <= 0) throw new IllegalArgumentException("Цена билета должна быть > 0");
        if (strategy == null) throw new IllegalArgumentException("Стратегия скидки не указана");

        this.direction = direction;
        this.basePrice = basePrice;
        this.strategy = strategy;
    }

    public Direction getDirection() {
        return direction;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public DiscountStrategy getStrategy() {
        return strategy;
    }

    public double getEffectivePrice() {
        return strategy.apply(basePrice);
    }

    /** Тип тарифа: обычный / льготный и т.п. */
    public abstract String getType();
}
