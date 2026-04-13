import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        Locale.setDefault(new Locale("ru", "RU"));
        Station station = new Station();

        while (true) {
            printMenu();
            int choice = readIntInRange("Выберите пункт: ", 0, 4);

            try {
                switch (choice) {
                    case 1:
                        addRegularTariff(station);
                        break;
                    case 2:
                        addPrivilegedTariff(station);
                        break;
                    case 3:
                        printTariffs(station.getTariffs());
                        break;
                    case 4:
                        printCheapestTariff(station);
                        break;
                    case 0:
                        System.out.println("Выход.");
                        return;
                    default:
                        System.out.println("Неизвестный пункт меню.");
                }
            } catch (TariffException | IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("=== Вокзал ===");
        System.out.println("1. Добавить тариф без скидки");
        System.out.println("2. Добавить тариф со скидкой");
        System.out.println("3. Показать все тарифы");
        System.out.println("4. Найти направление с минимальной стоимостью");
        System.out.println("0. Выход");
    }

    private static void addRegularTariff(Station station) throws TariffException {
        Direction direction = askDirection();
        double price = readDouble("Введите стоимость билета: ");
        station.addRegularTariff(direction, price);
        System.out.println("Тариф успешно добавлен.");
    }

    private static void addPrivilegedTariff(Station station) throws TariffException {
        Direction direction = askDirection();
        double price = readDouble("Введите базовую стоимость билета: ");
        double discount = readDouble("Введите размер скидки в %: ");
        station.addPrivilegedTariff(direction, price, discount);
        System.out.println("Тариф со скидкой успешно добавлен.");
    }

    private static void printTariffs(List<TariffBase> tariffs) {
        if (tariffs.isEmpty()) {
            System.out.println("Тарифы ещё не добавлены.");
            return;
        }
        System.out.println("Список тарифов:");
        for (int i = 0; i < tariffs.size(); i++) {
            TariffBase t = tariffs.get(i);
            System.out.printf(
                    "%d) %s | %s | базовая цена: %.2f | итоговая цена: %.2f | стратегия: %s%n",
                    i + 1,
                    t.getDirection().label(),
                    t.getType(),
                    t.getBasePrice(),
                    t.getEffectivePrice(),
                    t.getStrategy().name()
            );
        }
    }

    private static void printCheapestTariff(Station station) throws TariffException {
        TariffBase cheapest = station.findCheapestTariff();
        System.out.println("Минимальная стоимость:");
        System.out.printf(
                "%s | %s | базовая цена: %.2f | итоговая цена: %.2f | стратегия: %s%n",
                cheapest.getDirection().label(),
                cheapest.getType(),
                cheapest.getBasePrice(),
                cheapest.getEffectivePrice(),
                cheapest.getStrategy().name()
        );
    }

    private static Direction askDirection() {
        System.out.println("Выберите направление:");
        Direction[] values = Direction.values();
        for (int i = 0; i < values.length; i++) {
            System.out.printf("%d. %s%n", i + 1, values[i].label());
        }
        int idx = readIntInRange("Номер направления: ", 1, values.length);
        return values[idx - 1];
    }

    private static int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String s = in.nextLine().trim();
            try {
                int value = Integer.parseInt(s);
                if (value < min || value > max) {
                    System.out.printf("Нужно ввести число от %d до %d.%n", min, max);
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: нужно ввести целое число.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = in.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: нужно ввести число (например 123.45).");
            }
        }
    }
}
