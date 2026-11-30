package app;

import animals.Animal;
import animals.Dog;
import animals.Cat;

public class Main {
    public static void main(String[] args) {
        Animal[] animals = {
            new Animal("Боб", 45),
            new Dog("Рекс", 65),
            new Cat("Муся")
        };

        for (Animal animal : animals) {
            animal.printInfo();
            animal.makeSound();
            int games = 0;
            while (animal.play()) {
                games++;
            }
            animal.feed(25);
            animal.rest();
            System.out.println("Количество игр: " + games);
            animal.printInfo();
            System.out.println();
        }

        System.out.println("Дополнительные проверки");
        Animal animal = new Animal("Том", 90);
        animal.feed(30);
        System.out.println(animal.getEnergy());
        animal.feed(-10);
        System.out.println(animal.getEnergy());
        animal.feed(0);
        System.out.println(animal.getEnergy());

        Dog dog = new Dog("Шарик", 20);
        System.out.println(dog.play() + ", энергия: " + dog.getEnergy());
        System.out.println(dog.play() + ", энергия: " + dog.getEnergy());

        Dog first = new Dog("Барс", 40);
        Dog second = new Dog("Джек", 60);
        first.feed(25);
        first.printInfo();
        second.printInfo();
    }
}
