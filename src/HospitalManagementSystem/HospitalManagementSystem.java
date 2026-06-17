package HospitalManagementSystem;

import java.sql.*;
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
                System.out.println("......WELCOME TO THE HOSPITAL MANAGEMENT SYSTEM......");
                System.out.println("1. Add patients.");
                System.out.println("2. View patients");
                System.out.println("3. View doctors");
                System.out.println("4. Book an appointment");
                System.out.println("5. Exit the code");
                System.out.println("ENTER YOUR CHOICE...");
                int choice = sc.nextInt();
                switch(choice){
                    case 1:
                        // add patients
                        patient.addPatient();
                        System.out.println();
                        break;


                    case 2:
                        //view patients
                        patient.viewPatient();
                        System.out.println();
                        break;
                    case 3:
                        //view doctors
                        doctors.viewDoctors();
                        System.out.println();
                        break;


                    case 4:
                        //Book an appointment
                        bookAppointment(patient,doctors,connection,sc);
                        System.out.println();
                        break;


                    case 5:
                        return;


                    default :
                        System.out.println("enter the vallid n.o!!!");
                        break;

                }
            }
        }catch(SQLException e){
            e.printStackTrace();
        }

    }
    public static void bookAppointment(patient patient,Doctors doctor,Connection connection, Scanner sc){
        System.out.println("Enter the patient id..");
        int patientId = sc.nextInt();
        System.out.println("Enter doctor id..");
        int doctorId = sc.nextInt();
        System.out.println("enter the dat u want to appointed (YYYY-MM-DD)..");
        String appointmentDate = sc.next();
        if(patient.getPatientById(patientId) && doctor.getDoctorsById(doctorId) ){
            if (checkDoctorAvailability(doctorId,appointmentDate,connection)){
                String appointmentquery = "INSERT INTO appointments(patient_Id,doctor_Id,appointment_date) VALUES (? ,? ,? )";
                try{
                    PreparedStatement preparedStatement = connection.prepareStatement(appointmentquery);

                    preparedStatement.setInt(1,doctorId);
                    preparedStatement.setInt(2,patientId);
                    preparedStatement.setString(3,appointmentDate);

                    int rowsaffected = preparedStatement.executeUpdate();
                    if (rowsaffected>0){
                        System.out.println("appointment booked");
                    }else{
                        System.out.println("appointment  not  booked");
                    }

                }catch(SQLException e){
                    e.printStackTrace();

                }
            }else {
                System.out.println("doctor not available");
            }
        }else {
            System.out.println("either doc ot patient unavailable a t the date");
        }
    }


    public static boolean checkDoctorAvailability(int doctorId,String appointmentDate, Connection connection){
        String query = "SELECT COUNT(*) FROM  APPOINTMENTS WHERE doctor_id = ? AND appointment_date = ?";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1,doctorId);
            preparedStatement.setString(2,appointmentDate);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                int count = resultSet.getInt(1);
                if (count==0){
                    return true;
                }else{
                    return false;
                }
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }

}
