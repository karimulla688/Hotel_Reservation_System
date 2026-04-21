import java.sql.*;
import java.util.Scanner;

///  CAN VIEW SPECIFIC OR  ALL DATA
class viewAllReservations extends viewReservations{
    public static  void viewAllReservations(Connection con,Scanner sc) throws  SQLException{

        String query="SELECT * FROM reservations ";
        try( Statement st = con.createStatement()) {

            ResultSet rs = st.executeQuery(query);

         //   System.out.println("NOte:Table Order is \n res_id   guest_Name  contact_no  reserved_room_no reservation_date");
            while (rs.next()) {
                int res_id = rs.getInt("Reservation_id");
                String guest_name = rs.getString("Guest_Name");
                String guest_phone = rs.getString("Contact_no");
                int res_room = rs.getInt("Reserved_Room_No");
                Timestamp ts = rs.getTimestamp("Reservation_Date");
                System.out.println(res_id + "    " + guest_name + "    " + guest_phone + "    " + res_room + "    " + ts);
            }


        }
    }
}