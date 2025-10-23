import java.io.*;
import java.util.Scanner;

public class FileHandlingUtility {

    private static final String FILE_PATH = "sample.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n==== FILE HANDLING UTILITY ====");
            System.out.println("1. Create/Write to File");
            System.out.println("2. Read File");
            System.out.println("3. Modify File (Append Text)");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            
            int option = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (option) {
                case 1:
                    writeFile(scanner);
                    break;
                case 2:
                    readFile();
                    break;
                case 3:
                    modifyFile(scanner);
                    break;
                case 4:
                    System.out.println("Exiting... Goodbye!");
                    return;
                default:
                    System.out.println("Invalid Option! Try again.");
            }
        }
    }

    // Write or create a file
    private static void writeFile(Scanner scanner) {
        System.out.print("Enter text to write to file: ");
        String content = scanner.nextLine();

        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            writer.write(content);
            System.out.println("✅ File created/written successfully!");
        } catch (IOException e) {
            System.out.println("❌ Error writing to file: " + e.getMessage());
        }
    }

    // Read contents of a file
    private static void readFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            System.out.println("\n📄 File Contents:\n");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("❌ Error reading file: " + e.getMessage());
        }
    }

    // Append/modify content in the file
    private static void modifyFile(Scanner scanner) {
        System.out.print("Enter text to append to file: ");
        String content = scanner.nextLine();

        try (FileWriter writer = new FileWriter(FILE_PATH, true)) {
            writer.write("\n" + content);
            System.out.println("✅ Text appended successfully!");
        } catch (IOException e) {
            System.out.println("❌ Error modifying file: " + e.getMessage());
        }
    }
}