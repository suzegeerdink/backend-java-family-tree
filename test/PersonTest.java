import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class PersonTest {

    @Test
    public void testPersonGettersAndSetters() {
        // Persoon aanmaken
        Person person = new Person();

        // Strings van de persoon
        person.setName("John");
        person.setMiddleName("Michael");
        person.setLastName("Sparrow");
        person.setSex("male");

        assertEquals("John", person.getName());
        assertEquals("Michael", person.getMiddleName());
        assertEquals("Sparrow", person.getLastName());
        assertEquals("male", person.getSex());

        // Leeftijd checken
        person.setAge(30);
        assertEquals(30, person.getAge());

        // Ouders aanmaken
        Person mother = new Person("Jane", "Doe", 55, "female");
        Person father = new Person("Jack", "Sparrow", 58, "male");

        person.setMother(mother);
        person.setFather(father);

        // Check
        assertEquals(mother, person.getMother());
        assertEquals(father, person.getFather());

        // Broers en Zussen
        List<Person> siblings = new ArrayList<>();
        Person sibling1 = new Person("Alice", "Sparrow", 25, "female");
        siblings.add(sibling1);
        Person sibling2 = new Person("Freddie", "Summer", 35, "male");
        siblings.add(sibling2);

        // Check
        person.setSiblings(siblings);
        assertEquals(siblings, person.getSiblings());

        // Children
        List<Person> children = new ArrayList<>();
        Person child1 = new Person("Mark", "Eddy", 5, "male");
        children.add(child1);
        Person child2 = new Person("Bobby", "Brown", 3, "male");
        children.add(child2);

        // Check
        person.setChildren(children);
        assertEquals(children, person.getChildren());

        // Pets
        List<Pet> pets = new ArrayList<>();
        Pet pet1 = new Pet("Ziggy", 2, "Cat");
        pets.add(pet1);

        // Check
        person.setPets(pets);
        assertEquals(pets, person.getPets());
    }

}