import java.sql.*;
import java.util.Scanner;

public class StudentManagement {
    private Connection con;

    public StudentManagement(Connection con) {
        this.con = con;
    }

    void add(int rollNo, String name, int totalMark) throws SQLException {
        String sql = "INSERT INTO students (rollNo, name, totalMark) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, rollNo);
        ps.setString(2, name);
        ps.setInt(3, totalMark);
        ps.executeUpdate();
        ps.close();
    }

    void display() throws SQLException {
        System.out.println("============Student Table==========");
        String sql = "SELECT * FROM students";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            int roll = rs.getInt("rollNo");
            String name = rs.getString("name");
            int mark = rs.getInt("totalMark");
            System.out.printf("Roll : %d | Name : %s | Total Mark : %d%n", roll, name, mark);
        }
        rs.close();
        st.close();
        System.out.println("===================================");
    }

    void getStd(int id) throws SQLException {
        System.out.println("===============Student=============");
        String sql = "SELECT * FROM students WHERE rollNo = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            int roll = rs.getInt("rollNo");
            String name = rs.getString("name");
            int mark = rs.getInt("totalMark");
            System.out.printf("Roll : %d | Name : %s | Total Mark : %d%n", roll, name, mark);
        } else {
            System.out.println("Student not found.");
        }
        rs.close();
        ps.close();
        System.out.println("===================================");
    }

    public static void main(String[] args) {
        String URL = "jdbc:mysql://localhost:3306/student_db?useSSL=false&serverTimezone=UTC";
        String USER = "root"; // MySQL username
        String PASS = "root"; //MySQL password

        try {
            // Load the MySQL JDBC driver 
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC driver not found.");
            e.printStackTrace();
            return;
        }

        Connection con = null;
        try {
            con = DriverManager.getConnection(URL, USER, PASS);
            StudentManagement obj = new StudentManagement(con);

            boolean flag = true;
            Scanner input = new Scanner(System.in);
            while (flag) {
                System.out.print("1.Add Student details\n2.Display\n3.Search By Id\n4.Exit\nEnter your choice : ");
                int choice = input.nextInt();
                switch (choice) {
                    case 1:
                        System.out.print("Enter the roll number : ");
                        int roll = input.nextInt();
                        System.out.print("Enter the name : ");
                        String name = input.next();
                        System.out.print("Enter total marks : ");
                        int mark = input.nextInt();
                        obj.add(roll, name, mark);
                        break;
                    case 2:
                        obj.display();
                        break;
                    case 3:
                        System.out.print("Enter the roll number : ");
                        int find = input.nextInt();
                        obj.getStd(find);
                        break;
                    case 4:
                        flag = false;
                        break;
                    default:
                        System.out.println("Enter valid choice ");
                        break;
                }
            }
            input.close();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (con != null) {
                try {
                    con.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}

//java -cp ".;mysql-connector-j-9.4.0.jar" StudentManagement