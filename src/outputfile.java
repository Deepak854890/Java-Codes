import java.io.FileOutputStream;
import java.io.IOException;

public class outputfile {
    public static void main(String [] args){
        String content="Hello java full stack";
        try(FileOutputStream obj=new FileOutputStream("seven.txt")) {
            byte[] bytes = content.getBytes();
            obj.write(bytes);
        } catch (IOException e) {
            System.out.println(e);
        }
        }
    }
