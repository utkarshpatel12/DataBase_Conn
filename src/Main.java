import java.awt.*;
import java.sql.*;

public class Main {

    private static final String url = "jdbc:mysql://127.0.0.1:3306/registration";
    private static final String username = "root";
    private static final String password = "root";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            Statement Statement = connection.createStatement();
            String query =String.format("INSERT INTO info(patient_name,department,visitdate,visittime,roomno) VALUES('%s', '%s', '%s', '%s', %d)", "Jash", "urologist", "2026-12-26", "10:30:00", 100);
            int rowsAff = Statement.executeUpdate(query);

            if(rowsAff > 0){
                System.out.println("Data Inserted Successfully");
            } else{
                System.out.println("Data Not Inserted");
            }


        } catch (SQLException e){
            System.out.println(e.getMessage());
        }



    }
}
