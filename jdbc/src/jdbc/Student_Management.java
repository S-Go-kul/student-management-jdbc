package jdbc;

import java.sql.*;
import java.util.Scanner;

public class Student_Management {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connection
            String url = "jdbc:mysql://localhost:3306/studentdb";
            String user = "root";
            String password = "root123";

            Connection con = DriverManager.getConnection(url, user, password);
            Statement st = con.createStatement();

            while (true) {

                System.out.println("\n===== Student Management System =====");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                switch (choice) {

                    // 1️⃣ INSERT
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter First Name: ");
                        String fname = sc.nextLine();

                        System.out.print("Enter Last Name: ");
                        String lname = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter City: ");
                        String city = sc.nextLine();

                        System.out.print("Enter Phone: ");
                        String phone = sc.nextLine();

                        System.out.print("Enter DOB (YYYY-MM-DD): ");
                        String dob = sc.nextLine();

                        String insert = "INSERT INTO student VALUES("
                                + id + ",'" + fname + "','" + lname + "','" +
                                email + "','" + city + "','" + phone + "','" + dob + "')";

                        st.executeUpdate(insert);

                        System.out.println("Student Added Successfully!");
                        break;

                    // 2️⃣ SELECT
                    case 2:

                        ResultSet rs = st.executeQuery("SELECT * FROM student");

                        System.out.println("\nID  FirstName  LastName  Email  City  Phone  DOB");

                        while (rs.next()) {
                            System.out.println(
                                    rs.getInt(1) + " " +
                                    rs.getString(2) + " " +
                                    rs.getString(3) + " " +
                                    rs.getString(4) + " " +
                                    rs.getString(5) + " " +
                                    rs.getString(6) + " " +
                                    rs.getString(7));
                        }

                        break;

                    // 3️⃣ UPDATE
                    case 3:
                        System.out.print("Enter Student ID to Update: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New City: ");
                        String newCity = sc.nextLine();

                        String update = "UPDATE student SET city='"
                                + newCity + "' WHERE id=" + updateId;

                        st.executeUpdate(update);

                        System.out.println("Student Updated Successfully!");
                        break;

                    // 4️⃣ DELETE
                    case 4:
                        System.out.print("Enter Student ID to Delete: ");
                        int deleteId = sc.nextInt();

                        String delete = "DELETE FROM student WHERE id=" + deleteId;

                        st.executeUpdate(delete);

                        System.out.println("Student Deleted Successfully!");
                        break;

                    // 5️⃣ EXIT
                    case 5:
                        System.out.println("Program Closed...");
                        con.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}