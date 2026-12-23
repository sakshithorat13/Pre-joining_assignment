package oops1;
public class Constructor {
    //no arg constructor
    Constructor(){
        System.out.println("no arg constructor");
    }

    //parameterized constructor
    String name;
    int age;
    Constructor(String name1 , int age1){
        name = name1;
        age = age1;
    }
    void show(){
        System.out.println(name +" "+ age);
    }
     public static void main(String[] args){
    
        Constructor c2 = new Constructor("sakshi", 22);
        c2.show();
    }


    
}


