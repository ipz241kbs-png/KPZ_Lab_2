package task3;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Set<Authenticator> instances = ConcurrentHashMap.newKeySet();
        Thread[] threads = new Thread[100];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> instances.add(Authenticator.getInstance()));
            threads[i].start();
        }
        for (Thread t : threads) {
            t.join();                                // чекаємо всі потоки
        }

        System.out.println("Потоків: " + threads.length);
        System.out.println("Різних екземплярів: " + instances.size());

        Authenticator a = Authenticator.getInstance();
        Authenticator b = Authenticator.getInstance();
        System.out.println("a == b: " + (a == b));
    }
}