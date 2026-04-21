import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;
import java.sql.Timestamp;
class viewReservations {
    public static void viewReservations(Connection con,Scanner sc) {

        System.out.print("enter reservation_ID : ");
        int reservation_ID = sc.nextInt();

         String query = "SELECT * FROM reservations " +
                 "WHERE Reservation_Id ="+reservation_ID+" ";


       try( Statement st = con.createStatement()){

          ResultSet  rs=st.executeQuery(query);
           System.out.println("Res_ID  Guest_Name    Contact_No    Res_Room_No     Res_Date ");

          while(rs.next()){
              int res_id = rs.getInt("Reservation_id");
              String guest_name = rs.getString("Guest_Name");
              String guest_phone = rs.getString("Contact_no");
              int res_room=rs.getInt("Reserved_Room_No");
              Timestamp ts=rs.getTimestamp("Reservation_Date");
              System.out.println(res_id+ "    "+ guest_name+"    "+guest_phone+"    "+res_room+"    "+ts);
          }


       }catch (SQLException e){
           System.out.println(e.getMessage());

       }

    }
}