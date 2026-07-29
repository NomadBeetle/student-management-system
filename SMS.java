import java.sql.*;
import java.util.*;

public class SMS {

    private static final String URL = "jdbc:mysql://localhost:3306/school_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Enter_Your_Password_Here";

    public static Connection gConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {

        boolean isRunning = true;
        Scanner sc = new Scanner(System.in);

        String queryInsert = "INSERT INTO students(id, name, email, semester, cgpa) VALUES (?, ?, ?, ?, ?)";
        String querySelect = "SELECT * FROM students";
        String queryDelete = "DELETE FROM students WHERE id = ?";
        String queryUpdate = "UPDATE students SET name = ?, email = ?, semester = ?, cgpa = ? WHERE id = ?";
        String querySearchName = "SELECT * FROM students WHERE name LIKE ?";
        String querySearchID = "SELECT * FROM students WHERE id = ?";

        try (Connection con = gConnection()) {

            while (isRunning) {

                System.out.println("\n---------- STUDENT MANAGER V2 ----------");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Search Student");
                System.out.println("6. Exit");
                System.out.print("Enter Your Choice : ");
                
                int choiceMenu = sc.nextInt();
                sc.nextLine();

                switch (choiceMenu) {
                    // 1. Add Student
                    case 1:
                        System.out.print("Enter Student ID : ");
                        int studentID = sc.nextInt();
                        sc.nextLine(); // Fix: Flush newline buffer!

                        System.out.print("Enter Student Name : ");
                        String studentName = sc.nextLine();
                        
                        System.out.print("Enter Student Email : ");
                        String studentEmail = sc.nextLine();

                        System.out.print("Enter Student Semester : ");
                        int studentSem = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Student CGPA : ");
                        double studentGpa = sc.nextDouble();
                        sc.nextLine();

                        try (PreparedStatement ppsInsert = con.prepareStatement(queryInsert)) {
                            ppsInsert.setInt(1, studentID);
                            ppsInsert.setString(2, studentName);
                            ppsInsert.setString(3, studentEmail);
                            ppsInsert.setInt(4, studentSem);
                            ppsInsert.setDouble(5, studentGpa);

                            int rowsAffected = ppsInsert.executeUpdate();
                            if (rowsAffected > 0) {
                                System.out.println("Student Added Successfully!");
                            } else {
                                System.out.println("Something went wrong.");
                            }
                        } catch (SQLException e) {
                            System.out.println("Error adding student: " + e.getMessage());
                        }
                        break;

                    // 2. View All Students
                    case 2:
                        try (PreparedStatement ppsSelect = con.prepareStatement(querySelect);
                             ResultSet rs = ppsSelect.executeQuery()) {

                            boolean hasData = false;
                            while (rs.next()) {
                                hasData = true;
                                int id = rs.getInt("id");
                                String name = rs.getString("name");
                                String email = rs.getString("email");
                                int semester = rs.getInt("semester");
                                double cgpa = rs.getDouble("cgpa");

                                System.out.println("--------------------");
                                System.out.println("ID       : " + id);
                                System.out.println("Name     : " + name);
                                System.out.println("Email    : " + email);
                                System.out.println("Semester : " + semester);
                                System.out.println("CGPA     : " + cgpa);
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

                    // 3. Update Student Record
                    case 3:
                        System.out.print("Enter The ID of the student to be updated : ");
                        int idUpdate = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Updated Name : ");
                        String nameUpdate = sc.nextLine();

                        System.out.print("Enter Updated Email : ");
                        String emailUpdate = sc.nextLine();

                        System.out.print("Enter Updated Semester : ");
                        int semUpdate = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Updated CGPA : ");
                        double cgpaUpdate = sc.nextDouble();
                        sc.nextLine();

                        try (PreparedStatement ppsUpdate = con.prepareStatement(queryUpdate)) {
                            // Match query parameters: name, email, semester, cgpa WHERE id
                            ppsUpdate.setString(1, nameUpdate);
                            ppsUpdate.setString(2, emailUpdate);
                            ppsUpdate.setInt(3, semUpdate);
                            ppsUpdate.setDouble(4, cgpaUpdate);
                            ppsUpdate.setInt(5, idUpdate); // WHERE clause match

                            int rowsA = ppsUpdate.executeUpdate();
                            if (rowsA > 0) {
                                System.out.println("Student Updated Successfully!");
                            } else {
                                System.out.println("No student found with ID: " + idUpdate);
                            }

                        } catch (SQLException e) {
                            System.out.println("Error updating record: " + e.getMessage());
                        }
                        break;

                    // 4. Delete Student
                    case 4:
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

                    // 5. Search By ID or Name
                    case 5:
                        System.out.println("\nSearch Menu:");
                        System.out.println("1. By ID");
                        System.out.println("2. By Name");
                        System.out.print("Enter Your Choice : ");
                        int searchChoice = sc.nextInt();
                        sc.nextLine();

                        if (searchChoice == 1) {
                            System.out.print("Enter The ID of the Student : ");
                            int idSearch = sc.nextInt();
                            sc.nextLine();

                            try (PreparedStatement ppsSearchId = con.prepareStatement(querySearchID)) {
                                ppsSearchId.setInt(1, idSearch);
                                ResultSet rs = ppsSearchId.executeQuery();

                                if (rs.next()) {
                                    System.out.println("--------------------");
                                    System.out.println("ID       : " + rs.getInt("id"));
                                    System.out.println("Name     : " + rs.getString("name"));
                                    System.out.println("Email    : " + rs.getString("email"));
                                    System.out.println("Semester : " + rs.getInt("semester"));
                                    System.out.println("CGPA     : " + rs.getDouble("cgpa"));
                                    System.out.println("--------------------");
                                } else {
                                    System.out.println("Student Not Found!");
                                }
                            } catch (SQLException e) {
                                System.out.println("Error searching record: " + e.getMessage());
                            }
                        } else if (searchChoice == 2) {
                            System.out.print("Enter The Name of The Student : ");
                            String nameSearch = sc.nextLine();

                            try (PreparedStatement ppsSearchName = con.prepareStatement(querySearchName)) {
                                ppsSearchName.setString(1, "%" + nameSearch + "%"); // Wildcard search
                                ResultSet rs = ppsSearchName.executeQuery();
                                
                                boolean hasDataSearch = false;
                                while (rs.next()) {
                                    hasDataSearch = true;
                                    System.out.println("--------------------");
                                    System.out.println("ID       : " + rs.getInt("id"));
                                    System.out.println("Name     : " + rs.getString("name"));
                                    System.out.println("Email    : " + rs.getString("email"));
                                    System.out.println("Semester : " + rs.getInt("semester"));
                                    System.out.println("CGPA     : " + rs.getDouble("cgpa"));
                                }

                                if (!hasDataSearch) {
                                    System.out.println("No matching students found!");
                                } else {
                                    System.out.println("--------------------");
                                }
                            } catch (SQLException e) {
                                System.out.println("Error searching record: " + e.getMessage());
                            }
                        } else {
                            System.out.println("Invalid search option!");
                        }
                        break;

                    // 6. Exit
                    case 6:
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
