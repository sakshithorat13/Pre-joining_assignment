package json;

import org.json.JSONObject;
import org.json.JSONArray;

public class JsonExample {

    public static void main(String[] args) {

        JSONObject student = new JSONObject();
        student.put("id", 101);
        student.put("name", "Riya");
        student.put("branch", "CMPN");
        student.put("marks", 90);

       
        JSONArray subjects = new JSONArray();
        subjects.put("Java");
        subjects.put("Python");
        subjects.put("SQL");

        student.put("subjects", subjects);

    
        JSONObject address = new JSONObject();
        address.put("city", "Mumbai");
        address.put("pincode", 421301);

        student.put("address", address);

       
        System.out.println("Student Details:");
        System.out.println(student.toString(4));

        
        JSONArray students = new JSONArray();

        JSONObject s1 = new JSONObject();
        s1.put("id", 102);
        s1.put("name", "Amit");

        JSONObject s2 = new JSONObject();
        s2.put("id", 103);
        s2.put("name", "Sneha");

        students.put(s1);
        students.put(s2);

        System.out.println("\nAll Students:");
        System.out.println(students.toString(4));

       
        System.out.println("\nReading Student Details:");

        System.out.println("Name: " + student.getString("name"));
        System.out.println("Marks: " + student.getInt("marks"));
        System.out.println("Branch: " + student.getString("branch"));

        
        JSONArray sub = student.getJSONArray("subjects");

        System.out.println("\nSubjects:");

        for (int i = 0; i < sub.length(); i++) {
            System.out.println(sub.getString(i));
        }
    }
}