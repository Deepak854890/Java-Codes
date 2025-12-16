import java.io.File;

public class creatingFile {
    public static void main(String[] args) {
        File obj = new File("deepak.txt");
        try {
            if (obj.createNewFile()) {
                System.out.println("File created successfully");
            } else {
                System.out.println("Failed to create a file");
            }
        }
            catch(Exception e)
            {
                System.out.println(e);
            }
        }

            }

