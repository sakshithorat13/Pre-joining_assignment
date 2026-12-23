package basics;

//basic creation of class and object
class Student{
    //Static variable creation
    String name = "Thorat";
    //instance variables
    int roll_no;
    double marks;
    //modifier
    private char division = 'A';

    //method 
    public void displayMarks(){
        //local variable
        int percentage = 90;
       System.out.println("Marks: " + marks);
       System.out.println("div: " + division);
    }

}
public class Main{
    public static void main(String[] args){
        Student s1 = new Student();
        s1.name = "sakshi";
        s1.roll_no = 55;
        s1.marks = 85.5;
        System.out.println(s1.name);
        System.out.println(s1.roll_no);
        s1.displayMarks();

}
}