import java.util.List;

public class EducationalSubscription extends Subscription {
    public EducationalSubscription() {
        monthlyFee = 90;
        minPeriodMonths = 6;
        channels.addAll(List.of("Наука", "Історія"));
        features.add("Онлайн-курси");
    }
}