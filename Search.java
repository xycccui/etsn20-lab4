import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * A simple program that searches for a word in a file.
 *
 * Usage: java Search <pattern> <file>
 */
public class Search {

    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java Search <pattern> <file>");
            return;
        }

        String pattern = args[0];
        String fileName = args[1];

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.contains(pattern)) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read file: " + fileName);
        }
    }
}
