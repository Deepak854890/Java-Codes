import java.io.FileOutputStream;

public class creatinFilebinary {
    public static void main(String []args) {
        //String s="four.mp3"; //we can use this type also
        try (FileOutputStream obj = new FileOutputStream("four.mp3"))//just put 's' here //we can use try catch both inside and outside the object
        {
            System.out.println("File created successfully");
        }
        catch (Exception e) {
            System.out.println("Failed to create");
        }
    }
}
