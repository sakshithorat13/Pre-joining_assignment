package oops1;
//inheritance
class OOPS {
    String name;
    int roll_no;

    void displayStudent(){
        System.out.println("Name: "+ name +", Roll No: " + roll_no);
    }
}
class CollegeStudent extends OOPS{
    String dept;
    void displayDepartment(){
        System.out.println(dept);
    }
}

//polymorphism
//method overriding
class OOPS1{
    void displayResult(){
        System.out.println("Result");
    }
}
class CollegeStudent1 extends OOPS1{
    @Override 
    void displayResult(){
        System.out.println("College Result");
    }
}
//method overloading
class OOPS2{
    void calculateMarks(int a , int b){
        System.out.println(a+b);
    }
    void calculateMarks(int a , int b, int c){
        System.out.println(a+b+c);
    }
}

//abstraction
abstract class OOPS3{
    abstract void calculateResult();
    void display(){
        System.out.println("result system");
    }
}
class CollegeStudent2 extends OOPS3{
    
    void calculateResult(){
        System.out.println("Result calculated");
    }
}
interface result{
    void displayResult1();
}
class CollegeStudent3 implements result{
    public void displayResult1(){
        System.out.println("Result displayed");
    }
}
//encapsulation
class OOPS4{
   
    private int roll_no;

   

    public void setRollno(int roll_no){
        this.roll_no = roll_no;
    }

    

    public int getRollno(){
        return roll_no;
    }
}
public class Main1{
    public static void main(String[] args){
        CollegeStudent st = new CollegeStudent();
        CollegeStudent1 st1 = new CollegeStudent1();
        OOPS2 st2 = new OOPS2();
        CollegeStudent2 st3 = new CollegeStudent2();
        OOPS4 st4 = new OOPS4();
        CollegeStudent3 st5 = new CollegeStudent3();
        st.name = "Sakshi";
        st.roll_no = 55;
        st.dept = "Computer Science";
        st.displayStudent();
        st.displayDepartment();
        st1.displayResult();
        st2.calculateMarks(88, 92);
        st2.calculateMarks(89, 98, 100);
        st3.calculateResult();
        st3.display();
        st4.setRollno(55);
        System.out.println("Roll No: " + st4.getRollno());
        st5.displayResult1();
    }
}
