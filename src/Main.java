import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {

   private static final  String url="jdbc:mysql://localhost:3306/hotel_reservation_system";
   private static final String user="root";
   private  static   final   String password="karimulla125";

    public static void main(String[] args) {
        System.out.println("Welcome to Hotel Reservation System");

        //  CHECKING IF DRIVERS INSTALLLED OR NOT
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("connected to  drivers");
        }catch (ClassNotFoundException e){
            System.out.println("Driver not found");
        }

       try{
           Connection  con=DriverManager.getConnection(url,user,password);
           System.out.println("Connected to the database");
           Scanner sc=new Scanner(System.in);

           Runnable obj=new exit();
           Thread obj1=new Thread(obj);

            while(true) {
                System.out.println("Select Operation : \n " +
                        "1.Make Reservation(s) \n" +
                        " 2.View Reservation \n " +
                        "3.Update Reservation(s) \n " +
                        "4.Delete Reservation(s) \n" +
                        " 5.View All Reservations \n " +
                        "6.Exit");
                //  USE SWITCH --   NOTE IN VIEW USE ONLY
                int operation = sc.nextInt();
                switch (operation) {
                    case 1:
                        makeReservation.reserveRoom(con, sc);
                        break;
                    case 2:
                        viewAllReservations.viewReservations(con, sc);
                        break;
                    case 3:
                        updateReservations.updateReservations(con, sc);
                        break;
                    case 4:
                        deleteReservation.deleteReservations(con, sc, password);
                        break;
                    case 5:
                        viewAllReservations.viewAllReservations(con, sc);
                        break;
                    case 6:
                        obj1.start();

                        return;
                    default:
                        System.out.println("Invalid Input");

                }
                System.out.println("Do you want to Continue Edits : yes/no");
                String choice=sc.next();
                if(choice.equalsIgnoreCase("No")) {
                    return;
                }

            }

       } catch (SQLException e) {
           System.out.println("something went wrong  i.e "  +e.getMessage());
       }
    }
}