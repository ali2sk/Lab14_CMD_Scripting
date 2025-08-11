import javax.swing.JFileChooser;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileScan {

    public static void main(String[] args) {
        File file;

        // 1) If a command-line arg is given, use it.
        if (args.length > 0) {
            String name = args[0].trim();

            // If the user passed an absolute path, use it as-is.
            // Otherwise, resolve relative to the working directory.
            Path p = Path.of(name);
            if (p.isAbsolute()) {
                file = p.toFile();
            } else {
                file = Path.of(System.getProperty("user.dir"), name).toFile();
            }

            System.out.println("Resolved path: " + file.getAbsolutePath());
            if (!file.exists()) {
                System.out.println("File not found: " + name);
                return;
            }
        } else {
            // 2) No arg → open a file picker (starts in project folder)
            JFileChooser chooser = new JFileChooser();
            chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));
            int choice = chooser.showOpenDialog(null);
            if (choice != JFileChooser.APPROVE_OPTION) {
                System.out.println("No file selected. Exiting...");
                return;
            }
            file = chooser.getSelectedFile();
        }

        // 3) Scan file: count lines, words, characters
        try {
            List<String> lines = Files.readAllLines(file.toPath());
            int lineCount = lines.size();
            int wordCount = 0;
            int charCount = 0;

            for (String line : lines) {
                String t = line.trim();
                if (!t.isEmpty()) wordCount += t.split("\\s+").length; // split on whitespace
                charCount += line.length(); // newline chars not included
            }

            // 4) Print results
            System.out.println("File: " + file.getName());
            System.out.println("Lines: " + lineCount);
            System.out.println("Words: " + wordCount);
            System.out.println("Characters: " + charCount);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
