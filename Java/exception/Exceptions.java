package exception;


public class Exceptions {
    
    public static void main(String[] args){
        
        int a =100;
        int b = 0;

        //arithmetic exception
        try{
            int result = a/b;
            System.out.println("Result: " + result);
        }catch(ArithmeticException e){
            System.out.println("Cannot fivide by zero");
        }

        //null pointer Exception
        String name = null;
        try{
            System.out.println(name.length());
        }catch(NullPointerException e){
            System.out.println("Cannot access a null object");
        }

        // array index out of bounds exception
        int[] arr = {90,80,75,60,50};
        try{
            System.out.println(arr[10]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array index is out of bounds");
        }
        finally{
            System.out.println("This block is always executed");
        }

       
        

}
    
}

