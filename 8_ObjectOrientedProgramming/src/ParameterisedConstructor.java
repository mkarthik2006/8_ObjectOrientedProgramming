public class ParameterisedConstructor {

    String name;
    int id;

    ParameterisedConstructor(String name,int id){
        this.name = name;
        this.id = id;


    }
}
class Main{
    public static void main(String[]args){

        ParameterisedConstructor pcons= new ParameterisedConstructor("Karthik",100);
        System.out.println("Name=>"+pcons.name+" and Id=>"+pcons.id);
    }
}