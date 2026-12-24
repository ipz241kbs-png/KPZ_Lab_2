public class Main {
    public static void main(String[] args) {
        SubscriptionSeller[] sellers = { new WebSite(), new MobileApp(), new ManagerCall() };

        for (SubscriptionSeller seller : sellers) {
            System.out.println("\n=== " + seller.getClass().getSimpleName() + " ===");
            for (SubscriptionType type : SubscriptionType.values()) {
                System.out.println(seller.createSubscription(type));
            }
        }
    }
}