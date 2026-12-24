import java.util.List;

public class DomesticSubscription extends Subscription {
    public DomesticSubscription() {
        monthlyFee = 150;
        minPeriodMonths = 1;
        channels.addAll(List.of("Новини", "Фільми", "Дитячий"));
        features.add("2 пристрої");
    }
}