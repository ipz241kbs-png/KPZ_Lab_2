package task5;

public class Director {
    public GameCharacter createHero(HeroBuilder builder) {
        return builder.setName("Арія").setHeight(172).setBuild("спортивна")
                .setHair("руде").setEyes("зелені").setClothes("легка броня")
                .addItem("лук").addItem("аптечка")
                .addGoodDeed("врятувала село")
                .build();
    }

    public GameCharacter createEnemy(EnemyBuilder builder) {
        return builder.setName("Морок").setHeight(198).setBuild("кремезна")
                .setHair("чорне").setEyes("червоні").setClothes("темний плащ")
                .addItem("проклятий меч")
                .addEvilDeed("викрав сонячний камінь")
                .build();
    }
}