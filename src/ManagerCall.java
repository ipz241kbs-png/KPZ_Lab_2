public class ManagerCall extends SubscriptionSeller {
    @Override
    public Subscription createSubscription(SubscriptionType type) {
        Subscription s = make(type);
        s.monthlyFee += 20;            // плата за обслуговування
        s.features.add("Персональний менеджер");
        return s;
    }
}