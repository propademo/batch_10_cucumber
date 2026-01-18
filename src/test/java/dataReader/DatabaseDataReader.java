package dataReader;

import config.BaseClass;
import org.testng.annotations.Test;

import java.io.IOException;
import java.sql.*;
import java.util.Properties;

//We use three interface 1. Connection 2. Statement 3. ResultSet
@Test
public class DatabaseDataReader {

    public void mySQLConnection() throws SQLException, IOException {
       // BaseClass.loadEnv();

        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hr", "root", "12345");
        if (connection.isClosed()) {
            System.out.println(" we are not in database");
        } else {
            System.out.println(" we are in database");
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("select * from employees where employee_id= 102;");

            while (resultSet.next()) {
                System.out.println(resultSet.getInt("EMPLOYEE_ID"));
                System.out.println(resultSet.getString("FIRST_NAME"));
            }
        }
    }

}
