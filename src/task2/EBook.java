package task2;

public interface EBook { String info(); }

record IProneEBook() implements EBook { public String info() { return "IProne EBook"; } }
record KiaomiEBook() implements EBook { public String info() { return "Kiaomi EBook"; } }
record BalaxyEBook() implements EBook { public String info() { return "Balaxy EBook"; } }