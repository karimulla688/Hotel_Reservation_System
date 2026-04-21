import jdk.swing.interop.SwingInterOpUtils;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;
import  java.util.Scanner;
class makeReservation {
    public static  void reserveRoom(Connection  con, Scanner sc) throws SQLException{
        sc.nextLine();
        System.out.print("Enter guest name:  ");
        String name=sc.nextLine();

        System.out.print("Enter room number: ");
        int room=sc.nextInt();
        System.out.print("Contact Number: ");
        String contact=sc.next();

          String query="INSERT INTO reservations(Guest_Name,Contact_no,Reserved_Room_No)" +
                  " VALUES ('"+ name  +"',"+contact+",'"+room+"');";
        try(Statement st=con.createStatement()){

             int rowsAffected=st.executeUpdate(query);
             int res=st.getUpdateCount();
            System.out.println( res+" rows affected");
        }
    }

}