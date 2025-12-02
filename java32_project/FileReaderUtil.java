package java32_project;
import java.io.*;
import java.util.*;


public class FileReaderUtil {
    public static List<student> readstudentformfile(String filename){
        List<student>students=new ArrayList<>();

        try(BufferedReader br=new BufferedReader(new FileReader(filename))){
            String line;
            while ((line=br.readLine())!=null) {
                String[]data=line.split(",");
                int roll=Integer.parseInt(data[0].trim());
                String name=data[1].trim();
                double marks=Double.parseDouble(data[2].trim());

                students.add(new student(roll, name, marks));
            }
        }catch(IOException e){
            e.printStackTrace();
        }
        return students;
    }
}
