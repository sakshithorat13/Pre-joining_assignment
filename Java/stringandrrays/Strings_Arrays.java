package stringandrrays;
public class Strings_Arrays {

    public static void main(String[] args) {
        String name = "Sakshi Thorat";
        String st = new String("Hello");
        System.out.println("Name: " + name);

        // String methods
        System.out.println("length: " + name.length());
        System.out.println("Uppercase: " + st.toUpperCase());
        System.out.println("Lowercase: " + name.toLowerCase());
        System.out.println("substring (0, 4): " + st.substring(0, 4));
        System.out.println("contains 'Thorat': " + name.contains("Thorat"));
        System.out.println("character at 2"+ st.charAt(2));
        System.out.println("is s1 and name equal: " + st.equals(name));
        System.out.println("trimed"+name.trim());

        //stringbuilder
        StringBuilder sb = new StringBuilder("sakshi");
        sb.append(" Thorat");
        System.out.println(sb);

        // Arrays
        int[] numbers = {14, 28, 36, 44, 55};
        System.out.println(" elements:");
        for(int i = 0;i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
        //2d array
        int[] [] marks ={
            {80, 90},
            {90, 95},
            {88, 79}
        };
        for(int i=0; i<marks.length; i++){
            for(int j=0; j<marks[i].length; j++){
                System.out.print(marks[i][j]+" ");
            }
            System.out.println();
        }
    }
    
}
