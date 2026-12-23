package basics;

public class LoopControl {
    static int marks;
    

    
    public static void main(String[] args){
        marks = 80;

        //if statment
        if(marks >= 35){
            System.out.println(" Pass");
        }else{
            System.out.println("Fail");
        }

        //Switch
        switch(marks){
            case 36:
                System.out.println("Pass");
                break;
            case 70:
                System.out.println("Good");
                break;
             case 90:
                System.out.println("excellent");
                break;
            default:
                System.out.println("Fail");

        }

        //for loop
        for(int i=0;i<5; i++){
            System.out.println(i);
            //jump statement
            if(i==2){
                continue;
            }
        }

        //while Loop
        int j=0;
        while(j<5){
            System.out.println(j);
            j++;
        }
        // do while 
        int k=0;
        do{
            System.out.println(k);
                k++;
        }while(k<5);
    }
    
}
