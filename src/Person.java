import java.util.List;
import java.util.ArrayList;

public class Person {
    private String name;
    private String middleName;
    private String lastName;
    private String sex;
    private int age;

    private Person mother;
    private Person father;

    private List<Person> siblings;
    private List<Person> children;
    private List<Pet> pets;

    //LEGE CONSTRUCTOR
    public Person() {
        this.siblings = new ArrayList<>();
        this.children = new ArrayList<>();
        this.pets = new ArrayList<>();
    }

    //CONSTRUCTOR
    public Person(String name, String lastName, int age, String sex) {
        this(); // roept de lege constructor^ aan
        this.name = name;
        this.lastName = lastName;
        this.age = age;
        this.sex = sex;
    }

    //CONSTRUCTOR
    public Person(String name, String middleName, String lastName, int age, String sex) {
        this(); // roept de lege constructor^ aan
        this.name = name;
        this.middleName = middleName;
        this.lastName = lastName;
        this.age = age;
        this.sex = sex;
    }

    //GETTERS AND SETTERS
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Person getMother() {
        return mother;
    }

    public void setMother(Person mother) {
        this.mother = mother;
    }

    public Person getFather() {
        return father;
    }

    public void setFather(Person father) {
        this.father = father;
    }

    public List<Person> getSiblings() {
        return siblings;
    }

    public void setSiblings(List<Person> siblings) {
        this.siblings = siblings;
    }

    public List<Person> getChildren() {
        return children;
    }

    public void setChildren(List<Person> children) {
        this.children = children;
    }

    public List<Pet> getPets() {
        return pets;
    }

    public void setPets(List<Pet> pets) {
        this.pets = pets;
    }

    //METHODS
    public void addParents(Person mother, Person father) {
        this.mother = mother;
        this.father = father;
    }

    public void addChild(Person child) {
        children.add(child);
    }

    public void addPet(Pet pet) {
        pets.add(pet);
    }

    public void addSibling(Person sibling) {
        siblings.add(sibling);
    }

    public List<Person> getGrandChildren() {
        List<Person> grandChildren = new ArrayList<>();
        for (Person child : children) {
            grandChildren.addAll(child.getChildren());
        }
        return grandChildren;
    }

    //BONUS METHODS

    public List<Pet> getGrandChildrenPets() {
        // Maak een nieuwe lijst aan om alle pets in op te slaan
        List<Pet> petsOfGrandChildren = new ArrayList<>();

        // Loop over alle kinderen van deze persoon
        for (Person child : children) {
            // Loop over alle kinderen van deze kinderen (kleinkinderen), child.getChildren() is dus de 'getter'
            for (Person grandChild : child.getChildren()) {
                // Voeg alle pets van de kleinkinderen toe aan de lijst, hier is de getPets() de 'getter'
                petsOfGrandChildren.addAll(grandChild.getPets());
            }
        }
        return petsOfGrandChildren;
    }

    public List<Person> getNieces() {
        // Maak nieuwe lijst om alle nichtjes in op te slaan
        List<Person> nieces = new ArrayList<>();

        // Loop over al je broers/zussen
        for (Person sibling : siblings) {
            // Loop over de kinderen van die broers/zussen
            for (Person child : sibling.getChildren()) {
                // Alleen female kinderen toevoegen, want 'nieces'
                if ("female".equalsIgnoreCase(child.getSex())) {
                    nieces.add(child);
                }
            }
        }

        return nieces;
    }
}
