package task2;

public class Main {
    public static void main(String[] args) {
        DeviceFactory[] factories = { new IProneFactory(), new KiaomiFactory(), new BalaxyFactory() };

        for (DeviceFactory f : factories) {
            System.out.println("\n=== " + f.getClass().getSimpleName() + " ===");
            System.out.println(f.createLaptop().info());
            System.out.println(f.createNetbook().info());
            System.out.println(f.createEBook().info());
            System.out.println(f.createSmartphone().info());
        }
    }
}