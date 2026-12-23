package multithreading;
class Student2{
    int marks =0;
    int marks1=0;
    //synchronized method
    synchronized void updateMarks(){
        marks++;
        System.out.println(marks);
    }
    void updateMarks1(){
       synchronized(this){
        marks1++;
        System.out.println(marks1);
       }
    }
}
public class sync {
    public static void main(String[] args) throws InterruptedException{
        Student2 s = new Student2();
        Student2 s2 = new Student2();
        Thread t1 = new Thread(()->{
            for(int i=0;i<1000;i++){
                s.updateMarks();
            }
        });
        Thread t2 = new Thread(()->{
            for(int i=0;i<1000;i++){
                s.updateMarks();
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(s.marks);
        s2.updateMarks1();
        s2.updateMarks1();
    }
    
}
