package PersonFile;

public class Person {

    //Fields
    String name;
    int age;

    //Constructor
    Person(String name, int age){
        this.name= name;
        this.age=age;
    }

    //Getter for name
    public String getName(){
        return name;
    }

    //Setter for name
    public void changeName(String name){
        this.name=name;
    }

    //Method to print the details
    public void printDetails(){
        System.out.println("Name:"+this.name);
        System.out.println("Age:"+this.age);
        System.out.println();
    }

    //Main function
    public static void main(String[]args){

        //objects declared
        Person obj1= new Person("Karthik",33);

        Person obj2=new Person("Vijay",29);

        obj1.printDetails();
        obj2.printDetails();

        obj1.changeName("Karthi");
        System.out.println("Name Changed:"+obj1.getName());
    }
}
