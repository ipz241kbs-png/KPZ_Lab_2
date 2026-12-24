package task5;

import java.util.ArrayList;
import java.util.List;

public class GameCharacter {
    String name, build, hair, eyes, clothes;
    int height;
    final List<String> inventory = new ArrayList<>();
    final List<String> goodDeeds = new ArrayList<>();
    final List<String> evilDeeds = new ArrayList<>();

    @Override
    public String toString() {
        return name + "\n  зріст: " + height + " см, статура: " + build
                + "\n  волосся: " + hair + ", очі: " + eyes
                + "\n  одяг: " + clothes
                + "\n  інвентар: " + inventory
                + (goodDeeds.isEmpty() ? "" : "\n  добрі справи: " + goodDeeds)
                + (evilDeeds.isEmpty() ? "" : "\n  злі справи: " + evilDeeds);
    }
}