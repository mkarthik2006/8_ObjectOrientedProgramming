public class CopyConstructor {

    String name;
    int id;

    CopyConstructor(String name,int id){
        this.name = name;
        this.id = id;
    }
    CopyConstructor(CopyConstructor obj2){
        this.name=obj2.name;
        this.id = obj2.id;
    }
}
class Copy {
    public static void main(String[]args){

        CopyConstructor obj1= new CopyConstructor("Karthik",100);
        System.out.println("Name=>"+obj1.name+" and Id=>"+obj1.id);

        System.out.println();

        CopyConstructor obj2 = new CopyConstructor(obj1);
        System.out.println("Name=>"+obj2.name+" and Id=>"+obj2.id);

    }
}