import java.sql.*;
import java.util.*;
public class App {
        static String url="jdbc:mysql://localhost:3306/companydb";
        static    String username="root";
        static   String password = "*";

    public static Connection getConnection() throws Exception
    {
        return DriverManager.getConnection(url,username,password);
    }




    public static void getRecords() throws Exception
        {

            String query="select * from employees";

            Connection connection = getConnection();

            Statement statement = connection.createStatement();

            ResultSet resultset = statement.executeQuery(query);

            while(resultset.next())
            {
                System.out.println(resultset.getInt("Employee_ID"));
                System.out.println(resultset.getString("Employee_Name"));
                System.out.println(resultset.getString("Department"));
                System.out.println(resultset.getString("Gender"));
                System.out.println(resultset.getString("City"));
                System.out.println(resultset.getDouble("Salary"));
                System.out.println("--------------------");
            }

            resultset.close();
            statement.close();
            connection.close();

        }



        public static void getRecordsById() throws Exception
        {
            
            Scanner sc = new Scanner(System.in);
            System.out.print("ENTER THE ID :");
            int input=sc.nextInt();
            

            String query="select * from employees where employee_id = ? " ;

            Connection connection = getConnection();

            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, input);
            ResultSet resultset = ps.executeQuery();

           while(resultset.next())
            {
                
                System.out.println(resultset.getInt("Employee_ID"));
                System.out.println(resultset.getString("Employee_Name"));
                System.out.println(resultset.getString("Department"));
                System.out.println(resultset.getString("Gender"));
                System.out.println(resultset.getString("City"));
                System.out.println(resultset.getDouble("Salary"));
                System.out.println("--------------------");
            }
            

            resultset.close();
            ps.close();
            connection.close();

        }




         public static void getRecordsBySalary() throws Exception
        {
            Scanner sc = new Scanner(System.in);
            
            int count=0;
            System.out.print("ENTER THE SALARY STARING :");
            int input=sc.nextInt();
            System.out.print("ENTER THE SALARY ENDING :");
            int input2=sc.nextInt();

            String query="select * from employees where Salary BETWEEN ? AND ?" ;

            Connection connection = getConnection();

            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, input);
            ps.setInt(2, input2);
            ResultSet resultset = ps.executeQuery();

           while(resultset.next())
            {
                count++;
                System.out.println(resultset.getInt("Employee_ID"));
                System.out.println(resultset.getString("Employee_Name"));
                System.out.println(resultset.getString("Department"));
                System.out.println(resultset.getString("Gender"));
                System.out.println(resultset.getString("City"));
                System.out.println(resultset.getDouble("Salary"));
                System.out.println("--------------------");
            }
            System.out.println();
            System.out.println("TOTAL COUNT : "+ count);

            resultset.close();
            ps.close();
            connection.close();

        }



        public static void insertIntoEmployee() throws Exception
        {

            String query = "INSERT INTO employees VALUES (? , ? , ? , ? , ? , ?)";
            Scanner sc = new Scanner(System.in);
            System.out.print("ENTER ID : ");
            int id=sc.nextInt();
            sc.nextLine();
            System.out.println();

            System.out.print("ENTER THE NAME : ");
            String name=sc.nextLine();
            System.out.println();

            System.out.print("ENTER THE DEPT : ");
            String dept=sc.nextLine();
            System.out.println();

            System.out.print("ENTER THE GENDER : ");
            String gender = sc.nextLine();
            System.out.println();

            System.out.print("ENTER THE CITY");
            String city=sc.nextLine();
            System.out.println();

            System.out.print("ENTER THE SALARY : ");
            double salary=sc.nextDouble();
            System.out.println();



            Connection connection=getConnection();

            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, dept);
            ps.setString(4, gender);
            ps.setString(5, city);
            ps.setDouble(6, salary);

            int rows = ps.executeUpdate();

            System.out.println(rows);

            sc.close();
            ps.close();
            connection.close();

        }

        public static void updateSalaryById() throws Exception
        {
            Scanner sc = new Scanner(System.in);

            System.out.println("ENTER THE ID : ");
            int input1=sc.nextInt();
            String query = "UPDATE employees SET Salary = ? WHERE Employee_Id = ?";

            System.out.println("ENTER THE SALARY AMOUNT : ");
            double input2 = sc.nextDouble();

            Connection connection = getConnection();

            PreparedStatement ps = connection.prepareStatement(query);
            ps.setDouble(1,input2);
            ps.setInt(2,input1);

            int rows = ps.executeUpdate();
            System.out.println(rows +" AFFECTED ");

            sc.close();
            ps.close();
            connection.close();
        }

        public static void deleteById() throws Exception

        {
            Scanner sc = new Scanner(System.in);
            String query= "DELETE FROM employees WHERE Employee_Id = ? ";

            Connection connection = getConnection();
            
            PreparedStatement ps = connection.prepareStatement(query);
            System.out.println("ENTER THE ID : ");
            int input=sc.nextInt();

            ps.setInt(1,input);

            int rows=ps.executeUpdate();
            System.out.println(rows + " AFFECTED");

        }

    public static void main(String[] args) throws Exception {
            // App.getRecords();
            // App.getRecordsById();
            // App.getRecordsBySalary();
            // App.insertIntoEmployee();
            // App.updateSalaryById();
            App.deleteById();
    }
}
