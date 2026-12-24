public class MobileApp extends SubscriptionSeller {
    @Override
    public Subscription createSubscription(SubscriptionType type) {
        Subscription s = make(type);
        s.features.add("Офлайн-перегляд");
        return s;
    }
}