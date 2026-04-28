import java.sql.*;

public class MarksService {

              public void addMarks(int studentId, String subject, int marks) {
                            try {
                                          Connection con = DBConnection.getConnection();
                                          String query = "INSERT INTO marks(student_id, subject, marks) VALUES (?, ?, ?)";
                                          PreparedStatement ps = con.prepareStatement(query);

                                          ps.setInt(1, studentId);
                                          ps.setString(2, subject);
                                          ps.setInt(3, marks);

                                          ps.executeUpdate();
                                          System.out.println("Marks added");
                            } catch (Exception e) {
                                          System.out.println(e);
                            }
              }

              public void viewMarks(int studentId) {
                            try {
                                          Connection con = DBConnection.getConnection();
                                          String query = "SELECT subject, marks FROM marks WHERE student_id=?";
                                          PreparedStatement ps = con.prepareStatement(query);
                                          ps.setInt(1, studentId);

                                          ResultSet rs = ps.executeQuery();

                                          while (rs.next()) {
                                                        System.out.println(rs.getString("subject") + " - "
                                                                                    + rs.getInt("marks"));
                                          }
                            } catch (Exception e) {
                                          System.out.println(e);
                            }
              }

              public void generateReport() {
                            try {
                                          Connection con = DBConnection.getConnection();

                                          System.out.println("\n--- Rank List ---");
                                          String rankQuery = "SELECT student_id, SUM(marks) as total FROM marks GROUP BY student_id ORDER BY total DESC";
                                          ResultSet rs1 = con.createStatement().executeQuery(rankQuery);
                                          while (rs1.next()) {
                                                        System.out.println("Student " + rs1.getInt("student_id")
                                                                                    + " -> " + rs1.getInt("total"));
                                          }

                                          System.out.println("\n--- Topper ---");
                                          String topQuery = "SELECT student_id, SUM(marks) as total FROM marks GROUP BY student_id ORDER BY total DESC LIMIT 1";
                                          ResultSet rs2 = con.createStatement().executeQuery(topQuery);
                                          if (rs2.next()) {
                                                        System.out.println("Topper: Student " + rs2.getInt("student_id")
                                                                                    + " with " + rs2.getInt("total"));
                                          }

                                          System.out.println("\n--- Subject Averages ---");
                                          String avgQuery = "SELECT subject, AVG(marks) as avg FROM marks GROUP BY subject";
                                          ResultSet rs3 = con.createStatement().executeQuery(avgQuery);
                                          while (rs3.next()) {
                                                        System.out.println(rs3.getString("subject") + " -> "
                                                                                    + rs3.getDouble("avg"));
                                          }

                            } catch (Exception e) {
                                          System.out.println(e);
                            }
              }
}