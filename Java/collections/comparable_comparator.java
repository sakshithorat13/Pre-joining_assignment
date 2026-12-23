package collections;
import java.util.*;



class Student5 implements Comparable<Student5>{
    String name;
    int marks;
    Student5(String name,int marks){
        this.name = name;
        this.marks = marks;

    }
    public int compareTo(Student5 s){
        return Integer.compare(this.marks, s.marks);
    }
}
public class comparable_comparator {
    public static void main(String[] args) {
        List<Student5> students = new ArrayList<>();
        students.add(new Student5("Sakshi", 95));
        students.add(new Student5("Shamal", 98));
        students.add(new Student5("Rudra", 99));
        Comparator<Student5> comparator = 
        (s1,s2) -> s1.name.compareTo(s2.name);

        students.sort(comparator);
        for(Student5 s:students){
            System.out.println(s.name+" "+s.marks);
        }

        
        java.util.Collections.sort(students);
        for(Student5 s:students){
            System.out.println(s.name+" "+s.marks);
        }
         
    }
    
}
