public abstract class SubscriptionSeller {
    public abstract Subscription createSubscription(SubscriptionType type);

    protected Subscription make(SubscriptionType type) {
        return switch (type) {
            case DOMESTIC -> new DomesticSubscription();
            case EDUCATIONAL -> new EducationalSubscription();
            case PREMIUM -> new PremiumSubscription();
        };
    }
}