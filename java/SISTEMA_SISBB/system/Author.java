import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;
import java.util.UUID;

public class Author {
   public Author(final String name, final String birth_day, final String death_day) {
       try (BufferedWriter writer = new BufferedWriter(new FileWriter("authors.txt", true))) {
           writer.write(UUID.randomUUID().toString() + ";" + name.toLowerCase() + ";" + birth_day + ";" + death_day);
           writer.newLine();
       } catch (IOException e) { System.out.println("Error: " + e.getMessage());}
   }
   public static int edit_author(final String id) {
       try (BufferedReader reader = new BufferedReader(new FileReader("authors.txt")); BufferedWriter writer = new BufferedWriter(new FileWriter("temporary.txt", true))) {
           String line;
           while ((line = reader.readLine()) != null && !line.isEmpty()) {
               if (line.split(";")[0].equals(id)) {
                    writer.write();
               } else {
                   writer.write(line);
                   writer.newLine();
               }
           }
       } catch (IOException e) {System.out.println("Error: " + e.getMessage());}
       return 0;
   }
   public static int del_author(final String id) {
       try (BufferedReader reader = new BufferedReader(new FileReader("authors.txt")); BufferedWriter writer = new BufferedWriter(new FileWriter("temporary.txt", true))) {
       } catch (IOException e) { System.out.println("Error: " + e.getMessage()); }
           return 0;
   }
}
