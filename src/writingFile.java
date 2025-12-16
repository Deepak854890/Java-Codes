import java.io.IOException;
import java.nio.file.Paths;
import java.nio.file.Files;

public class writingFile {
    public static void main(String[] args) {
        String s = "five.txt";
        try {
            Files.write(Paths.get(s), "Hello world".getBytes());
            System.out.println("File created successfully");
    }
            catch(IOException e)
        {
            System.out.println(e);
        }
    }
}
