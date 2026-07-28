import java.sql.*;
import java.util.*;

public class SMS {

    private static final String URL = "jdbc:mysql://localhost:3306/school_db";
    private static final String USER = "root";
    private static final String PASSWORD = "iball@msi123";

    public static Connection gConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {

        boolean isRunning = true;
        Scanner sc = new Scanner(System.in);

        String queryInsert = "INSERT INTO students(id, name, age) VALUES (?, ?, ?)";
        String querySelect = "SELECT * FROM students";
        String queryDelete = "DELETE FROM students WHERE id = ?";

        try (Connection con = gConnection()) {

            while (isRunning) {

                System.out.println("\n---------- MENU ----------");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Delete Student");
                System.out.println("4. Exit");
                System.out.print("Enter Your Choice : ");
                
                int choiceMenu = sc.nextInt();
                sc.nextLine();

                switch (choiceMenu) {
                    case 1:
                        System.out.print("Enter Student ID : ");
                        int studentID = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Student Name : ");
                        String studentName = sc.nextLine();
                        
                        System.out.print("Enter Student Age : ");
                        int studentAge = sc.nextInt();
                        sc.nextLine();

                        try (PreparedStatement ppsInsert = con.prepareStatement(queryInsert)) {
                            ppsInsert.setInt(1, studentID);
                            ppsInsert.setString(2, studentName);
                            ppsInsert.setInt(3, studentAge);

                            int rowsAffected = ppsInsert.executeUpdate();
                            if (rowsAffected > 0) {
                                System.out.println("Student Added!");
                            } else {
                                System.out.println("Something went wrong.");
                            }
                        } catch (SQLException e) {
                            System.out.println("Error adding student: " + e.getMessage());
                        }
                        break;

                    case 2:
                        try (PreparedStatement ppsSelect = con.prepareStatement(querySelect);
                             ResultSet rs = ppsSelect.executeQuery()) {

                            boolean hasData = false;
                            while (rs.next()) {
                                hasData = true;
                                int id = rs.getInt("id");
                                String name = rs.getString("name");
                                int age = rs.getInt("age");

                                System.out.println("--------------------");
                                System.out.println("ID   : " + id);
                                System.out.println("Name : " + name);
                                System.out.println("Age  : " + age);
                            }
                            
                            if (!hasData) {
                                System.out.println("No records found in database!");
                            } else {
                                System.out.println("--------------------");
                            }
                        } catch (SQLException e) {
                            System.out.println("Error reading records: " + e.getMessage());
                        }
                        break;

                    case 3:
                        System.out.print("Enter the ID of the student to be deleted : ");
                        int idDelete = sc.nextInt();
                        sc.nextLine();

                        try (PreparedStatement ppsDelete = con.prepareStatement(queryDelete)) {
                            ppsDelete.setInt(1, idDelete);

                            int rowsD = ppsDelete.executeUpdate();
                            if (rowsD > 0) {
                                System.out.println("Student Deleted!");
                            } else {
                                System.out.println("No student found with that ID!");
                            }
                        } catch (SQLException e) {
                            System.out.println("Error deleting record: " + e.getMessage());
                        }
                        break;

                    case 4:
                        System.out.println("Thanks For Using!\nSee You Soon!");
                        isRunning = false;
                        break;
                
                    default:
                        System.out.println("Invalid Choice, Try Again!");
                        break;
                }
            }

        } catch (SQLException e) {
            System.out.println("Couldn't Connect to Database: " + e.getMessage());
        }
        
        sc.close();
    }
}