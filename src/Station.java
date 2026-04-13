import java.util.ArrayList;
import java.util.List;

public class Station {
    private final List<TariffBase> tariffs = new ArrayList<>();


    public void addRegularTariff(Direction direction, double price) throws TariffException {
        if (direction == null) throw new TariffException("Направление не указано.");
        if (price <= 0) throw new TariffException("Цена билета должна быть > 0.");
        TariffBase t = new RegularTariff(direction, price);
        tariffs.add(t);
    }


    public void addPrivilegedTariff(Direction direction,
                                    double price,
                                    double discountPercent) throws TariffException {
        if (direction == null) throw new TariffException("Направление не указано.");
        if (price <= 0) throw new TariffException("Цена билета должна быть > 0.");
        if (discountPercent < 0 || discountPercent > 100) {
            throw new TariffException("Процент скидки должен быть в диапазоне 0..100.");
        }
        TariffBase t = new PrivilegedTariff(direction, price, discountPercent);
        tariffs.add(t);
    }


    public List<TariffBase> getTariffs() {
        return new ArrayList<>(tariffs);
    }


    public TariffBase findCheapestTariff() throws TariffException {
        if (tariffs.isEmpty()) {
            throw new TariffException("На вокзале нет ни одного тарифа.");
        }
        TariffBase cheapest = tariffs.get(0);
        for (TariffBase t : tariffs) {
            if (t.getEffectivePrice() < cheapest.getEffectivePrice()) {
                cheapest = t;
            }
        }
        return cheapest;
    }
}
