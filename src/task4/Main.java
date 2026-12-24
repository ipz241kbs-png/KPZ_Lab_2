package task4;

public class Main {
    public static void main(String[] args) {
        // три покоління
        Virus grandpa = new Virus(5.0, 10, "Альфа", "Грип");
        Virus child1 = new Virus(3.0, 6, "Бета", "Грип");
        Virus child2 = new Virus(3.5, 5, "Гамма", "Грип");
        Virus grandchild1 = new Virus(1.0, 2, "Дельта", "Грип");
        Virus grandchild2 = new Virus(1.2, 1, "Епсилон", "Грип");

        grandpa.addChild(child1);
        grandpa.addChild(child2);
        child1.addChild(grandchild1);
        child2.addChild(grandchild2);

        Virus copy = grandpa.clone();

        System.out.println("=== Оригінал ===");
        grandpa.print("");
        System.out.println("\n=== Клон ===");
        copy.print("");

        // перевірка незалежності клону
        copy.getChildren().get(0).setName("Змінений");

        System.out.println("\n=== Оригінал після зміни клону ===");
        grandpa.print("");
        System.out.println("\n=== Клон після зміни ===");
        copy.print("");
    }
}