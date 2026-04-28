import java.util.*;

public class Main {
              public static void main(String[] args) {

                            Scanner sc = new Scanner(System.in);
                            StudentService ss = new StudentService();
                            MarksService ms = new MarksService();

                            while (true) {
                                          System.out.println("\n1. Add Student");
                                          System.out.println("2. View Students");
                                          System.out.println("3. Add Marks");
                                          System.out.println("4. View Marks");
                                          System.out.println("5. Generate Report");
                                          System.out.println("6. Exit");

                                          int choice = sc.nextInt();

                                          switch (choice) {
                                                        case 1:
                                                                      sc.nextLine();
                                                                      System.out.print("Enter name: ");
                                                                      String name = sc.nextLine();
                                                                      ss.addStudent(name);
                                                                      break;

                                                        case 2:
                                                                      ss.viewStudents();
                                                                      break;

                                                        case 3:
                                                                      System.out.print("Student ID: ");
                                                                      int id = sc.nextInt();
                                                                      sc.nextLine();
                                                                      System.out.print("Subject: ");
                                                                      String subject = sc.nextLine();
                                                                      System.out.print("Marks: ");
                                                                      int marks = sc.nextInt();
                                                                      ms.addMarks(id, subject, marks);
                                                                      break;

                                                        case 4:
                                                                      System.out.print("Student ID: ");
                                                                      int sid = sc.nextInt();
                                                                      ms.viewMarks(sid);
                                                                      break;

                                                        case 5:
                                                                      ms.generateReport();
                                                                      break;

                                                        case 6:
                                                                      System.exit(0);
                                          }
                            }
              }
}