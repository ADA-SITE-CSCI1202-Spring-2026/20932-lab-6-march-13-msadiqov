public class Animal {

    private String animalName;
    private String ownerName;
    private int age;

    public Animal(String animalName, String ownerName, int age) {
        this.animalName = animalName;
        this.ownerName = ownerName;
        setAge(age);
    }

    public String getAnimalName() {
        return animalName;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public int getAge() {
        return age;
    }

    public void setAnimalName(String animalName) {
        this.animalName = animalName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setAge(int age) {
        if(age < 0)
            throw new IllegalArgumentException();
        this.age = age;
    }

    public String toString() {
        return animalName + " " + ownerName + " " + age;
    }

    public boolean equals(Animal a) {
        if(animalName.equals(a.animalName) && ownerName.equals(a.ownerName) && age == a.age)
            return true;
        else
            return false;
    }
}