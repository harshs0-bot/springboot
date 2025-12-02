import java.util.*;
import java.io.File;
import java.io.IOException;
public class java31_File_handling {
    public static void main(String[] args) {
        File file=new File("test.txt");
        System.out.println("File exists: "+file.exists());
        System.out.println("Path: "+file.getAbsolutePath());
        System.out.println("Is file: "+file.isFile());
        System.out.println("Is directory: "+file.isDirectory());

        //creating a new file
        try{
            File file2=new File("data.txt");
            if (file2.createNewFile()) {
                System.out.println("File created: "+file2.getName());
            }
            else{
                System.out.println("File already exists.");
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
