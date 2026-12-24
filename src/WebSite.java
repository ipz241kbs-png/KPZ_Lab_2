public class WebSite extends SubscriptionSeller {
    @Override
    public Subscription createSubscription(SubscriptionType type) {
        Subscription s = make(type);
        s.monthlyFee *= 0.95;          // знижка 5% онлайн
        return s;
    }
}