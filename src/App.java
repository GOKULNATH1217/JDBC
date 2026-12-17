import java.sql.*;
import java.util.*;
public class App {
        static String url="jdbc:mysql://localhost:3306/companydb";
        static    String username="root";
        static   String password = "@thangoo1217!";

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
            String input=sc.next();
            

            String query="select * from employees where employee_id = " + input;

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
    public static void main(String[] args) throws Exception {
            // App.getRecords();
            App.getRecordsById();
    }
}
