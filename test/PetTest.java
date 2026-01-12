import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PetTest {

    @Test
    public void testPetGettersAndSetters() {
        // Maak een persoon en een pet
        Person owner = new Person("John", "Sparrow", 30, "male");
        Pet pet = new Pet("Ziggy", 2, "Cat");

        // Test name
        pet.setName("Rex");
        assertEquals("Rex", pet.getName());

        // Test age
        pet.setAge(4);
        assertEquals(4, pet.getAge());

        // Test species
        pet.setSpecies("Cat");
        assertEquals("Cat", pet.getSpecies());

        // Test owner
        pet.setOwner(owner);
        assertEquals(owner, pet.getOwner());
    }
}
