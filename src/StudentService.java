import java.sql.*;
import java.util.*;

public class StudentService {

              public void addStudent(String name) {
                            try {
                                          Connection con = DBConnection.getConnection();
                                          String query = "INSERT INTO students(name) VALUES (?)";
                                          PreparedStatement ps = con.prepareStatement(query);
                                          ps.setString(1, name);
                                          ps.executeUpdate();
                                          System.out.println("Student added");
                            } catch (Exception e) {
                                          System.out.println(e);
                            }
              }

              public void viewStudents() {
                            try {
                                          Connection con = DBConnection.getConnection();
                                          Statement st = con.createStatement();
                                          ResultSet rs = st.executeQuery("SELECT * FROM students");

                                          while (rs.next()) {
                                                        System.out.println(rs.getInt("student_id") + " - "
                                                                                    + rs.getString("name"));
                                          }
                            } catch (Exception e) {
                                          System.out.println(e);
                            }
              }
}