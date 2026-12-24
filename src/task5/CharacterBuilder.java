package task5;

public interface CharacterBuilder {
    CharacterBuilder setName(String name);
    CharacterBuilder setHeight(int height);
    CharacterBuilder setBuild(String build);
    CharacterBuilder setHair(String hair);
    CharacterBuilder setEyes(String eyes);
    CharacterBuilder setClothes(String clothes);
    CharacterBuilder addItem(String item);
    GameCharacter build();
}