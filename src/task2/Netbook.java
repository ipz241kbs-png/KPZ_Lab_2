package task2;

public interface Netbook { String info(); }

record IProneNetbook() implements Netbook { public String info() { return "IProne Netbook"; } }
record KiaomiNetbook() implements Netbook { public String info() { return "Kiaomi Netbook"; } }
record BalaxyNetbook() implements Netbook { public String info() { return "Balaxy Netbook"; } }