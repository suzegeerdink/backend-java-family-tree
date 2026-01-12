import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class PersonExtraMethodsTest {

    @Test
    public void testAddParents() {
        Person john = new Person("John", "Sparrow", 30, "male");
        Person mother = new Person("Jane", "Doe", 55, "female");
        Person father = new Person("Jack", "Sparrow", 58, "male");

        john.addParents(mother, father);

        assertEquals(mother, john.getMother());
        assertEquals(father, john.getFather());
    }

    @Test
    public void testAddChild() {
        Person john = new Person("John", "Sparrow", 30, "male");
        Person child1 = new Person("Mark", "Eddy", 5, "female");
        Person child2 = new Person("Bobby", "Brown", 3, "male");

        // allebei de kinderen oevoegen aan John
        john.addChild(child1);
        john.addChild(child2);

        // haal de lijst met kids van John op
        List<Person> children = john.getChildren();

        // controleer of het er echt maar 2 zijn, (Mark & Bobby)
        assertEquals(2, children.size());

        // controleer of het echt child1 en child2 zijn, dus Mark en Bobby
        assertTrue(children.contains(child1));
        assertTrue(children.contains(child2));
    }

    @Test
    public void testAddPet() {
        Person john = new Person("John", "Sparrow", 30, "male");
        Pet ziggy = new Pet("Ziggy", 2, "Cat");
        Pet whiskers = new Pet("Whiskers", 2, "Cat");
        Pet woofs = new Pet("Woofs", 7, "Dog");

        john.addPet(ziggy);
        john.addPet(whiskers);
        john.addPet(woofs);

        List<Pet> pets = john.getPets();

        assertEquals(3, pets.size());

        assertTrue(pets.contains(ziggy));
        assertTrue(pets.contains(whiskers));
        assertTrue(pets.contains(woofs));
    }

    @Test
    public void testAddSibling() {
        Person john = new Person("John", "Sparrow", 30, "male");
        Person sibling1 = new Person("Alice", "Sparrow", 25, "female");
        Person sibling2 = new Person("Freddie", "Sparrow", 22, "male");

        john.addSibling(sibling1);
        john.addSibling(sibling2);

        List<Person> siblings = john.getSiblings();

        assertEquals(2, siblings.size());

        assertTrue(siblings.contains(sibling1));
        assertTrue(siblings.contains(sibling2));
    }

    @Test
    public void testGetGrandChildren() {
        Person jack = new Person("Jack", "Sparrow", 70, "male");
        Person john = new Person("John", "Sparrow", 40, "male");
        Person freddie = new Person("Freddie", "Sparrow", 38, "male");

        Person grandChild1 = new Person("Carl", "Sparrow", 10, "male");
        Person grandChild2 = new Person("Diana", "Sparrow", 8, "female");

        //eerst de kinderen van Jack koppelen aan Jack zelf
        jack.addChild(john);
        jack.addChild(freddie);

        // dan de kleinkinderen van Jack koppelen aan zijn kinderen
        john.addChild(grandChild1);
        freddie.addChild(grandChild2);

        // Test getGrandChildren
        List<Person> grandChildren = jack.getGrandChildren();
        assertEquals(2, grandChildren.size());
        assertTrue(grandChildren.contains(grandChild1));
        assertTrue(grandChildren.contains(grandChild2));
    }

    //BONUS

    @Test
    public void testGetGrandChildrenPets() {
        // Maak "opa" Jack
        Person jack = new Person("Jack", "Sparrow", 70, "male");

        // Maak de kinderen van Jack
        Person john = new Person("John", "Sparrow", 40, "male");
        Person alice = new Person("Alice", "Sparrow", 38, "female");

        // Voeg de kinderen toe aan Jack
        jack.addChild(john);
        jack.addChild(alice);

        // Maak de kleinkinderen
        Person charlie = new Person("Charlie", "Sparrow", 10, "male");
        Person diana = new Person("Diana", "Sparrow", 8, "female");

        // Voeg de kleinkinderen toe aan de juiste kinderen
        john.addChild(charlie);
        alice.addChild(diana);

        // Voeg pets toe aan de kleinkinderen
        Pet fluffy = new Pet("Fluffy", 1, "Cat");
        Pet spot = new Pet("Spot", 2, "Dog");
        Pet whiskers = new Pet("Whiskers", 3, "Cat");

        charlie.addPet(fluffy);
        charlie.addPet(spot);
        diana.addPet(whiskers);

        // Test de methode
        List<Pet> grandChildrenPets = jack.getGrandChildrenPets();

        // De pets moeten gelijk zijn aan 3
        assertEquals(3, grandChildrenPets.size());

        assertTrue(grandChildrenPets.contains(fluffy));
        assertTrue(grandChildrenPets.contains(spot));
        assertTrue(grandChildrenPets.contains(whiskers));

        // even om te printen
        System.out.println(grandChildrenPets);
    }

    @Test
    public void testGetNieces() {
        // Maak de hoofdpersoon
        Person john = new Person("John", "Sparrow", 30, "male");

        // Maak broers en zussen van John
        Person alice = new Person("Alice", "Sparrow", 25, "female");
        Person bob = new Person("Bob", "Sparrow", 28, "male");
        john.addSibling(alice);
        john.addSibling(bob);

        // Kinderen van de broers en zussen
        Person carla = new Person("Carla", "Hunt", 5, "female");
        Person david = new Person("David", "Sparrow", 3, "male");
        Person eva = new Person("Eva", "Sparrow", 2, "female");

        // koppel de kids aan de broers en zussen
        alice.addChild(carla);
        bob.addChild(david);
        bob.addChild(eva);

        // Test de getNieces() methode
        List<Person> nieces = john.getNieces();

        // Het zijn 2 nichtjes in totaal
        assertEquals(2, nieces.size());
        assertTrue(nieces.contains(carla));
        assertTrue(nieces.contains(eva));

        // Check dat David (neefje) niet in de lijst staat
        assertFalse(nieces.contains(david));
    }
}
