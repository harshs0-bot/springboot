package java42_jdbc_project;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.Statement;
 


public class studentDAO {
    public void addStudent(student s){
        String sql="inset into students(name,age,grade) values(?,?,?)";

        try(Connection conn=DBConnection.getConnection();
        PreparedStatement stmt=conn.prepareStatement(sql)){
            stmt.setString   (1,s.getName());
            stmt.setInt      (2, s.getAge());
            stmt.setString   (3, s.getGrade());
            stmt.executeUpdate();
            System.out.println("✅ Student added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    public List<student> getAllStudents() {
        List<student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("grade")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void updateStudent(int id, String newGrade) {
        String sql = "UPDATE students SET grade=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, newGrade);
            stmt.setInt(2, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) System.out.println("✅ Updated student!");
            else System.out.println("❌ No student found with that ID.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) System.out.println("✅ Deleted student!");
            else System.out.println("❌ No student found with that ID.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
