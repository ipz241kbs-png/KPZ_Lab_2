package task5;

public class Main {
    public static void main(String[] args) {
        Director director = new Director();
        System.out.println("=== Герой ===\n" + director.createHero(new HeroBuilder()));
        System.out.println("\n=== Ворог ===\n" + director.createEnemy(new EnemyBuilder()));
    }
}