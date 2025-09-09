import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class ProductReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser(".");
        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            Path file = chooser.getSelectedFile().toPath();
            ArrayList<Product> products = new ArrayList<>();

            try (BufferedReader reader = Files.newBufferedReader(file)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] fields = line.split(",\\s*");
                    if (fields.length == 4) {
                        String id = unquote(fields[0]);
                        String name = unquote(fields[1]);
                        String desc = unquote(fields[2]);
                        double cost = Double.parseDouble(fields[3]);
                        products.add(new Product(name, desc, id, cost));
                    }
                }
            } catch (IOException e) {
                System.out.println("❌ Error reading file: " + e.getMessage());
                return;
            }

            System.out.printf("%-8s %-20s %-40s %-10s%n", "ID#", "Name", "Description", "Cost");
            System.out.println("=================================================================================");
            for (Product p : products) {
                System.out.printf("%-8s %-20s %-40s $%-10.2f%n", p.getID(), p.getName(), p.getDescription(), p.getCost());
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
