import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Detector {
   public static void main(String[] args) {

       File poem = new File("./resources/poem.txt");
       File cheat = new File("./resources/cheat.txt");

       try {
           // Read entire original text into one String
           Scanner scanner1 = new Scanner(poem);
           String text = "";

           while (scanner1.hasNextLine()) {
               text += scanner1.nextLine() + "\n";
           }
           scanner1.close();

           // Read suspicious file line by line
           Scanner scanner2 = new Scanner(cheat);

           int line = 1;

           while (scanner2.hasNextLine()) {
               String pattern = scanner2.nextLine();

               // skip empty lines
               if (pattern.isBlank()) {
                   line++;
                   continue;
               }

               boolean plagiarized = RabinKarp.search(pattern, text, 101);

               if (plagiarized) {
                   System.out.println("Plagiarism found at line " + line + ": " + pattern);
               }

               line++;
           }

           scanner2.close();

       } catch (FileNotFoundException e) {
           System.out.println("File not found: " + e.getMessage());
       }
   }
}
