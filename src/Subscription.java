import java.util.ArrayList;
import java.util.List;

public abstract class Subscription {
    protected double monthlyFee;
    protected int minPeriodMonths;
    protected final List<String> channels = new ArrayList<>();
    protected final List<String> features = new ArrayList<>();

    @Override
    public String toString() {
        return String.format("%s: %.2f грн/міс, мін. %d міс.%n  Канали: %s%n  Можливості: %s",
                getClass().getSimpleName(), monthlyFee, minPeriodMonths,
                String.join(", ", channels), String.join(", ", features));
    }
}