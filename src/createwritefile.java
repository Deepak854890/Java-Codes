import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class createwritefile {
    public static void main(String[] args){
        File obj = new File("Abc.txt");
        try{
            if(obj.createNewFile())
            {
                System.out.println("File created successfully");
            }
            else {
                System.out.println("File is not created");
            }
           FileWriter obj1=new FileWriter("Abc.txt");
            obj1.write("Bangalore is  coolest city");
            obj1.close();
        }
        catch (IOException e)
        {
            System.out.println(e);
        }
    }
}
