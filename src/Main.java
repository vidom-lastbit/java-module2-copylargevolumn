import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Scanner;

public class Main {

    private static void copyFileUsingJava7Files(File source, File dest) throws IOException {
        Files.copy(source.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
    }

    private static void copyFileUsingStream(File source, File dest) throws IOException {
        try (InputStream is = new FileInputStream(source);
             OutputStream os = new FileOutputStream(dest)) {
             
            byte[] buffer = new byte[1024];
            int length;
            while ((length = is.read(buffer)) > 0) {
                os.write(buffer, 0, length);
            }
        }
    }

    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            System.out.print("Enter source file:");
            String sourcePath = in.nextLine();
            System.out.print("Enter destination file:");
            String destPath = in.nextLine();

            File sourceFile = new File(sourcePath);
            File destFile = new File(destPath);

            if (!sourceFile.exists()) {
                System.out.println("Source file does not exist.");
                return;
            }

            try {
                copyFileUsingStream(sourceFile, destFile);
                // copyFileUsingJava7Files(sourceFile, destFile);
                System.out.println("Copy completed");
            } catch (IOException ioe) {
                System.out.println("Can't copy that file");
                System.out.println(ioe.getMessage());
            }
        }
    }
}