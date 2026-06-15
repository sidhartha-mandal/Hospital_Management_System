package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class patient {
    private Connection connection;
    private Scanner sc;

    public patient(Connection connection, Scanner sc) {
        this.connection = connection;
        this.sc = sc;
    }

    public void addPatient(){
        System.out.print("enter the patient name: ");
        String name = sc.next();
        System.out.print("enter the patient age: ");
        int age = sc.nextInt();
        System.out.print("enter the patient gender");
        String gender = sc.next();
        try{
            String query = "INSERT INTO patient(name,age,gender) VALUES(?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1,name);
            preparedStatement.setInt(2,age);
            preparedStatement.setString(3,gender);
            int affectedRows = preparedStatement.executeUpdate();
            if(affectedRows>0){
                System.out.println("Patient data inserted successfully...");
            }else{
                System.out.println("patient not added !!!");
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void viewPatient(){
        String query = "select * from patient";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            System.out.println("Patients");
            System.out.println("+------------+----------------------+--------+----------+");
            System.out.println("| Patient id | name                 | age    | gender   |");
            System.out.println("+------------+----------------------+--------+----------+");

            while(resultSet.next()){
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                String gender = resultSet.getString("gender");
                System.out.printf("|%-12s|%-22s|%-8s|%-10s|\n",id,name,age,gender);
                System.out.println("+------------+----------------------+--------+----------+");

            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public boolean getPatientById(int id){
        String query = "select * form patient WHERE id = ?";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                return true;
            }else{
                return false;
            }
        }catch(SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
