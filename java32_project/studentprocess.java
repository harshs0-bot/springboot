package java32_project;

// import java.io.*;
import java.util.*;
// import java.util.stream.*;

// import org.junit.jupiter.params.shadow.com.univocity.parsers.annotations.LowerCase;

public class studentprocess {
    public static void main(String[] args) {
        List<student>students=FileReaderUtil.readstudentformfile("students.txt");

        System.out.println("Total Students: "+students.size());
        System.out.println("All Records: ");
        students.forEach(System.out::println);

        //average marks
        double avg=students.stream()
        .mapToDouble(student::getMarks)
        .average()
        .orElse(0.0);
        System.out.println("\n Average Marks: "+avg);

        //top scorers(>85)
        System.out.println("\n Top Scores(marks>85):");
        students.stream()
        .filter(s->s.getMarks()>85)
        .forEach(System.out::println);

        //sorted by marks
        System.out.println("\n Sorted by Marks(High->low):");
        students.stream()
        .sorted((a,b)->Double.compare(b.getMarks(), a.getMarks()))
        .forEach(System.out::println);

        //Highest & lowest Marks
        double highest=students.stream()
        .mapToDouble(student::getMarks).max().orElse(0);

        double lowest =students.stream()
        .mapToDouble(student::getMarks).min().orElse(0);

        System.out.println("\n Highest Marks: "+highest);
        System.out.println("\n Lowest Marks: "+lowest);

    }
}
