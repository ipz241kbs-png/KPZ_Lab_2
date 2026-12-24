import java.util.List;

public class PremiumSubscription extends Subscription {
    public PremiumSubscription() {
        monthlyFee = 300;
        minPeriodMonths = 3;
        channels.addAll(List.of("Фільми 4K", "Спорт", "Серіали"));
        features.add("5 пристроїв");
    }
}