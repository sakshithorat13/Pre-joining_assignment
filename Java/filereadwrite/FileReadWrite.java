
package filereadwrite;

import java.io.*;

public class FileReadWrite {

    public static void main(String[] args) {

        try {
            // Write into file
            FileWriter fw = new FileWriter("./Java/filereadwrite/student.txt");

            fw.write("Name: Sakshi\n");
            fw.write("Age: 21\n");
            fw.write("Branch: CMPN");

            fw.close();

            System.out.println("File written successfully!");

            // Read from file
            FileReader fr = new FileReader("./Java/filereadwrite/student.txt");

            BufferedReader br = new BufferedReader(fr);

            String line;

            System.out.println("\nReading File:");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
