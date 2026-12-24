package task5;

public class HeroBuilder implements CharacterBuilder {
    private final GameCharacter c = new GameCharacter();

    public HeroBuilder setName(String name) { c.name = name; return this; }
    public HeroBuilder setHeight(int height) { c.height = height; return this; }
    public HeroBuilder setBuild(String build) { c.build = build; return this; }
    public HeroBuilder setHair(String hair) { c.hair = hair; return this; }
    public HeroBuilder setEyes(String eyes) { c.eyes = eyes; return this; }
    public HeroBuilder setClothes(String clothes) { c.clothes = clothes; return this; }
    public HeroBuilder addItem(String item) { c.inventory.add(item); return this; }
    public HeroBuilder addGoodDeed(String deed) { c.goodDeeds.add(deed); return this; }
    public GameCharacter build() { return c; }
}