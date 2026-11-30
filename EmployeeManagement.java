import java.sql.*;
import java.util.Scanner;

class DBConnection {
    static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/company_db", "root", "root");
    }
}

public class EmployeeManagement {
    static Scanner sc = new Scanner(System.in);

    static void addEmployee() throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO employees VALUES(?,?,?,?,?)");
        System.out.print("Enter ID: ");
        ps.setInt(1, sc.nextInt());
        sc.nextLine();
        System.out.print("Enter Name: ");
        ps.setString(2, sc.nextLine());
        System.out.print("Enter Designation: ");
        ps.setString(3, sc.nextLine());
        System.out.print("Enter Department: ");
        ps.setString(4, sc.nextLine());
        System.out.print("Enter Salary: ");
        ps.setDouble(5, sc.nextDouble());
        ps.executeUpdate();
        System.out.println("Employee added successfully!");
        con.close();
    }

    static void viewEmployees() throws Exception {
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM employees");
        while (rs.next()) {
            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " "
                + rs.getString(3) + " " + rs.getString(4) + " "
                + rs.getDouble(5));
        }
        con.close();
    }

    static void updateEmployee() throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "UPDATE employees SET salary=? WHERE employee_id=?");
        System.out.print("Enter new salary: ");
        ps.setDouble(1, sc.nextDouble());
        System.out.print("Enter Employee ID: ");
        ps.setInt(2, sc.nextInt());
        int rows = ps.executeUpdate();
        System.out.println(rows > 0 ? "Salary updated!" : "Employee not found!");
        con.close();
    }

    static void deleteEmployee() throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM employees WHERE employee_id=?");
        System.out.print("Enter Employee ID: ");
        ps.setInt(1, sc.nextInt());
        int rows = ps.executeUpdate();
        System.out.println(rows > 0 ? "Employee deleted!" : "Employee not found!");
        con.close();
    }

    public static void main(String[] args) throws Exception {
        int choice;
        do {
            System.out.println("\n1.Add Employee\n2.View Employees");
            System.out.println("3.Update Employee\n4.Delete Employee\n5.Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: viewEmployees(); break;
                case 3: updateEmployee(); break;
                case 4: deleteEmployee(); break;
                case 5: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }
}