import java.io.File;

public class DEletingfiles {
    public static void main(String []args){
        File obj=new File("seven1.txt");
        if(obj.exists())
        {
            if(obj.delete())
            {
                System.out.println("Deleted successfully");

            }
            else {
                System.out.println("Failed to delete the file");
            }
        }
        else {
            System.out.println("File not found");
        }
    }
}
