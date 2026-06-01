package app;

import model.Cat;
import enums.FurColor;

public class Main {

    public static void main(String[] args) {

        Cat cat = new Cat(
                "Whiskers",
                3,
                4.5,
                FurColor.GRAY,
                true,
                "Fish",
                25,
                false
        );

        // Testando informações
        cat.displayInfo();
        System.out.println();

        // Testando sons e comportamentos
        cat.makeSound();
        cat.sleep();
        cat.purr();
        System.out.println();

        // Testando movimento (overload)
        cat.move(3, 40);
        cat.move(2, "mouse");
        System.out.println();

        // Testando perda de vidas
        cat.loseLife();
        cat.loseLife();

        System.out.println();

        // Testando getters
        System.out.println("Lives: " + cat.getLives());
        System.out.println("Fur Color: " + cat.getFurColor().getDisplayName());
        System.out.println("Indoor: " + cat.isIndoor());
    }
}