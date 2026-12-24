package task4;

import java.util.ArrayList;
import java.util.List;

public class Virus implements Cloneable {
    private double weight;
    private int age;
    private String name;
    private String type;
    private List<Virus> children = new ArrayList<>();

    public Virus(double weight, int age, String name, String type) {
        this.weight = weight;
        this.age = age;
        this.name = name;
        this.type = type;
    }

    public void addChild(Virus child) { children.add(child); }
    public List<Virus> getChildren() { return children; }
    public void setName(String name) { this.name = name; }

    @Override
    public Virus clone() {
        try {
            Virus copy = (Virus) super.clone();      // копіює прості поля
            copy.children = new ArrayList<>();       // новий список дітей
            for (Virus child : children) {
                copy.children.add(child.clone());    // рекурсивне клонування
            }
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public void print(String indent) {
        System.out.printf("%s%s [%s], вага %.1f, вік %d, hash %d%n",
                indent, name, type, weight, age, System.identityHashCode(this));
        for (Virus child : children) {
            child.print(indent + "    ");
        }
    }
}