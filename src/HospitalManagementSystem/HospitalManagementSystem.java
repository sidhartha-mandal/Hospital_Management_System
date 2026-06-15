package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.SQLOutput;
import java.util.Scanner;

public class HospitalManagementSystem {

    private static final String url = "jdbc:mysql://127.0.0.1:3306/hospital";
    private static final String username = "root";
    private static final String password = "AAzz94@#";

    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){
            e.printStackTrace();

        }
        Scanner sc = new Scanner(System.in);
        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            patient patient = new patient(connection,sc);
            Doctors doctors = new Doctors(connection);

            while(true){
                System.out.println("HOSPITAL MANAGEMENT SYSTEM");
                System.out.println("1. Add patients.");
                System.out.println("2. View patients");
                System.out.println("3. View doctors");
                System.out.println("4. Book an appointment");
                System.out.println("5. Exit the code");
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

}
