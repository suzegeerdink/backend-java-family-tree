import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Hoofdpersoon
        Person john = new Person("John", "Sparrow", 30, "male");

        // Broers en zussen van John
        Person alice = new Person("Alice", "Sparrow", 25, "female");
        Person bob = new Person("Bob", "Sparrow", 28, "male");
        john.addSibling(alice);
        john.addSibling(bob);

        // Kinderen van de broers en zussen
        Person carla = new Person("Carla", "Hunt", 5, "female");
        Person david = new Person("David", "Sparrow", 3, "male");
        Person eva = new Person("Eva", "Sparrow", 2, "female");

        alice.addChild(carla);
        bob.addChild(david);
        bob.addChild(eva);

        // Haal alle nichtjes van John op
        List<Person> nieces = john.getNieces();

        // Print de resultaten:
        System.out.println("Nichtjes van John:");
        // voor elk nichtje, print dit
        for (Person niece : nieces) {
            System.out.println("- " + niece.getName() + ", age " + niece.getAge());
        }
    }
}
