public class Dog extends Animal {

    private String breed;

    public Dog(String animalName, String ownerName, int age, String breed) {
        super(animalName, ownerName, age);
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String toString() {
        return getAnimalName() + " " + getOwnerName() + " " + getAge() + " Dog " + breed;
    }

    public boolean equals(Dog d) {
        if(super.equals(d) && breed.equals(d.breed))
            return true;
        else
            return false;
    }
}