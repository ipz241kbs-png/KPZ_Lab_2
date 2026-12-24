package task3;

public final class Authenticator {
    private static volatile Authenticator instance;

    private Authenticator() {
        System.out.println("Створено екземпляр Authenticator");
    }

    public static Authenticator getInstance() {
        if (instance == null) {                      // швидка перевірка
            synchronized (Authenticator.class) {     // лише один потік
                if (instance == null) {              // повторна перевірка
                    instance = new Authenticator();
                }
            }
        }
        return instance;
    }
}