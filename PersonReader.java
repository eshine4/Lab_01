import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class PersonReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser(".");
        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            Path file = chooser.getSelectedFile().toPath();
            ArrayList<Person> people = new ArrayList<>();

            try (BufferedReader reader = Files.newBufferedReader(file)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] fields = line.split(",\\s*");
                    if (fields.length == 5) {
                        String id = unquote(fields[0]);
                        String first = unquote(fields[1]);
                        String last  = unquote(fields[2]);
                        String title = unquote(fields[3]);
                        int yob = Integer.parseInt(fields[4]);
                        people.add(new Person(first, last, id, title, yob));
                    }
                }
            } catch (IOException e) {
                System.out.println("❌ Error reading file: " + e.getMessage());
                return;
            }

            System.out.printf("%-8s %-12s %-12s %-8s %-6s %-4s%n", "ID#", "Firstname", "Lastname", "Title", "YOB", "Age");
            System.out.println("=================================================================");
            for (Person p : people) {
                System.out.printf("%-8s %-12s %-12s %-8s %-6d %-4s%n",
                        p.getID(), p.getFirstName(), p.getLastName(), p.getTitle(), p.getYOB(), p.getAge());
            }
        } else {
            System.out.println("❌ No file selected.");
        }
    }

    private static String unquote(String s) {
        if (s == null) return "";
        s = s.trim();
        if (s.length() >= 2 && s.startsWith("\"") && s.endsWith("\"")) return s.substring(1, s.length() - 1).replace("\"\"", "\"");
        return s;
    }
}
