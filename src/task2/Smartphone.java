package task2;

public interface Smartphone { String info(); }

record IProneSmartphone() implements Smartphone { public String info() { return "IProne Smartphone"; } }
record KiaomiSmartphone() implements Smartphone { public String info() { return "Kiaomi Smartphone"; } }
record BalaxySmartphone() implements Smartphone { public String info() { return "Balaxy Smartphone"; } }