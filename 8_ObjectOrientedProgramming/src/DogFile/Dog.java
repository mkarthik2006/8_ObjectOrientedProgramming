package DogFile;

public class Dog {

    //Instance variables
    String name;
    String breed;
    int age;
    String colour;


//Constructor declaration

    public Dog(String name, String breed, int age, String colour) {
        this.name = name;
        this.breed = breed;
        this.age = age;
        this.colour = colour;
    }

    public String getName() {
        return name;
    }

    public String getBreed() {
        return breed;
    }

    public int getAge() {
        return age;
    }

    public String getColour() {
        return colour;
    }

    @Override
    public String toString() {
        return ("Name is=>" + this.getName() + "\n Breed, Age and Colour are=>" +
                this.getBreed() + "," + this.getAge() +
                "," + this.getColour());
    }

    public static void main(String[] args) {

        Dog tuffy = new Dog("Tuffy", "Labour", 5, "White");

        System.out.println(tuffy.toString());

    }
}
