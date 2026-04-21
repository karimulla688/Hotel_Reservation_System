import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

class updateReservations{
    public  static void updateReservations(Connection con, Scanner sc) throws SQLException{

         // update data like when you entered wrong number or  name  or  the room you  are looking for is already booked

         // By entering Res_ID you can update data
        System.out.print("Please enter the Reservation ID :  ");
        int reservation_ID = sc.nextInt();

        System.out.println("what do you want to update?");
        System.out.println("NOTE:  Select any of these:  name,contact,room,all ");
        //use switch to update  data

        String update = sc.next();

        //   CAN USE THROWS, CALLING FUNCTION WILL CATCH  need to check

             switch (update) {
                 case "name":
                     updateName(con, sc, reservation_ID);
                         break;
                 case "contact":
                     updateContact(con, sc, reservation_ID);
                         break;
                 case "room":
                      updateRoom(con, sc, reservation_ID);
                         break;
                 case "all":
                     updateAll(con, sc, reservation_ID);
                         break;
                 default:
                     System.out.println("Invalid Input");


             }

    }


        public static   void updateName(Connection con,Scanner sc,int reservation_ID) throws SQLException{

        // NO NEED TO CLOSE  THE FILE IT  IS AUTO_CLOSABLE

           System.out.print("Enter new name:  ");
           String newName = sc.next();

          String query="UPDATE reservations SET Guest_Name='"+newName+"' WHERE Reservation_id="+reservation_ID+" ";
         try(Statement st =con.createStatement()){
             st.executeUpdate(query);
             int rows=st.getUpdateCount();
             System.out.println(rows+" rows affected");
         }
    }

    public static   void updateContact(Connection con,Scanner sc,int reservation_ID) throws SQLException{

        System.out.print("Enter new Contact:  ");
        String newContact = sc.next();
        String query="UPDATE reservations SET Contact_no='"+newContact+"' WHERE Reservation_id="+reservation_ID+" ";
        try(Statement st =con.createStatement()){
            st.executeUpdate(query);
            int rows=st.getUpdateCount();
            System.out.println(rows+" rows affected");
        }
    }

    public static   void updateRoom(Connection con,Scanner sc,int reservation_ID) throws SQLException{



        System.out.print("Enter new Room_No:  ");
        int newRoom = sc.nextInt();

        String query="UPDATE reservations SET Reserved_Room_No='"+newRoom+"'   WHERE Reservation_id="+reservation_ID+" ";
        try(Statement st =con.createStatement()){
            st.executeUpdate(query);
            int rows=st.getUpdateCount();
            System.out.println(rows+" rows affected");
        }
    }
    public static   void updateAll(Connection con,Scanner sc,int reservation_ID) throws SQLException{

        // NO NEED TO CLOSE  THE FILE IT  IS AUTO_CLOSABLE

        System.out.print("Enter  new  Guest_Name : ");
        String newName = sc.next();
        sc.nextLine();

        System.out.print("Enter  new  Contact : ");
        String newContact = sc.next();

        System.out.print("Enter  new Reserved_Room_No :");
        int newRoom = sc.nextInt();

        String query="UPDATE reservations SET Guest_Name='"+newName+"',Contact_no='"+newContact+"',Reserved_Room_No="+newRoom+" WHERE Reservation_id="+reservation_ID+" ";
        try(Statement st =con.createStatement()){
            st.executeUpdate(query);
            int rows=st.getUpdateCount();
            System.out.println(rows+" rows affected");
        }
    }
}