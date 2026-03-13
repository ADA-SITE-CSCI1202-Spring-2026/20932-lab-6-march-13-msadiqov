public class Main {
    public static void main(String[] args) {

        Dog d1 = new Dog("Max", "John", 5, "Labrador");
        Dog d2 = new Dog("Max", "John", 5, "Labrador");

        System.out.println(d1.toString());
        System.out.println(d1.equals(d2));

    }
}