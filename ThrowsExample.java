import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ThrowsExample {

    // 1. Declare the exception using 'throws' instead of handling it here
    public static void readFile(String filePath) throws IOException {
        FileReader file = new FileReader(filePath);
        BufferedReader reader = new BufferedReader(file);
        System.out.println(reader.readLine());
        reader.close();
    }

    public static void main(String[] args) {
        // 2. The caller (main) must handle the declared exception using try-catch
        try {
            readFile("missing_file.txt");
        } catch (IOException e) {
            System.out.println("Error handled in main: " + e.getMessage());
        }
    }
}