package task2;

public interface Laptop { String info(); }

record IProneLaptop() implements Laptop { public String info() { return "IProne Laptop"; } }
record KiaomiLaptop() implements Laptop { public String info() { return "Kiaomi Laptop"; } }
record BalaxyLaptop() implements Laptop { public String info() { return "Balaxy Laptop"; } }