package finals;
final public class Final {
    //final variable 
    final int i = 20;
     

    //final method 
    final void showMethod(){
        //if you uncomment this it will give yo an error because final varible cannot be change
        //i = i + 20;  
        System.out.println(i);
     
        System.out.println("this is final method show");
    }
    
}
//if you uncomment this it will give yo an error because we cannot inherit the final class
//public class final2  extends Final{}

