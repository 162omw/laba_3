public interface DiscountStrategy {
    double apply(double basePrice);
    String name();
}
