public class ConstructorOverloading {

    ConstructorOverloading(String name){

        System.out.println("Constructor-1:>"+name);
    }
    ConstructorOverloading(String name,int age){
        System.out.println("Constructor-2:>"+name+" "+age);
    }
    ConstructorOverloading(long id){
        System.out.println("Constructor-3:>"+id);
    }
}
class Overloading{

    public static void main(String[]args){

        ConstructorOverloading obj1 = new ConstructorOverloading("Karthik");

        ConstructorOverloading obj2 = new ConstructorOverloading("Karthik",33);

        ConstructorOverloading obj3 = new ConstructorOverloading(325643738);
    }
}
