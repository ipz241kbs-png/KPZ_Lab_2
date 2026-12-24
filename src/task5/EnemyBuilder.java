package task5;

public class EnemyBuilder implements CharacterBuilder {
    private final GameCharacter c = new GameCharacter();

    public EnemyBuilder setName(String name) { c.name = name; return this; }
    public EnemyBuilder setHeight(int height) { c.height = height; return this; }
    public EnemyBuilder setBuild(String build) { c.build = build; return this; }
    public EnemyBuilder setHair(String hair) { c.hair = hair; return this; }
    public EnemyBuilder setEyes(String eyes) { c.eyes = eyes; return this; }
    public EnemyBuilder setClothes(String clothes) { c.clothes = clothes; return this; }
    public EnemyBuilder addItem(String item) { c.inventory.add(item); return this; }
    public EnemyBuilder addEvilDeed(String deed) { c.evilDeeds.add(deed); return this; }
    public GameCharacter build() { return c; }
}