import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

class deleteReservation {
    public static void deleteReservations(Connection con, Scanner sc,String password) throws SQLException {

         //  DAD-->Delete All Data
        System.out.println("Delete by Using: res_Id,contact,room,DAD");
        String permission="SET SQL_SAFE_UPDATES=0";
        String delete = sc.next();
        switch (delete) {

            case  "res_Id":
                deleteReservationByresId(con, sc);
            case "contact":
                deleteReservationsBycontact(con, sc);
                break;
            case "room":
                deleteReservationByRoomNo(con, sc);
                break;
            case "DAD":
                System.out.println("enter Password  to  DAD");
                String password1=sc.next();
                if(password1.equals(password)) {
                    deleteAllReservations(con, sc, permission);
                }else{
                    System.out.println(" Sorry, Passwords do not match.");
                }
                break;
            default:
                System.out.println("Invalid Input");

        }

    }


    public static void deleteReservationByresId(Connection con, Scanner sc) throws SQLException {

        System.out.print("Enter reservation id:  ");
        int resId = sc.nextInt();

        String query = "DELETE from  reservations  WHERE Reservation_id='" + resId + "'";
        try (Statement st = con.createStatement()) {

            st.executeUpdate(query);
            int rows = st.getUpdateCount();
            System.out.println(rows + " rows affected");
        }
    }


        public static void deleteReservationsBycontact (Connection con, Scanner sc) throws
        SQLException {

            System.out.print("Enter contact_No:  ");
            String contact = sc.next();
            String query = "DELETE from  reservations  WHERE Contact_No='" + contact + "'";
            try (Statement st = con.createStatement()) {

                st.executeUpdate(query);
                int rows = st.getUpdateCount();
                System.out.println(rows + " rows affected");
            }
        }

        public static void deleteReservationByRoomNo (Connection con, Scanner sc) throws SQLException
        {

            System.out.print("Enter Room No:  ");
            int room = sc.nextInt();

            String query = "DELETE from  reservations  WHERE Reserved_Room_No='" + room + "'";
            try (Statement st = con.createStatement()) {

                st.executeUpdate(query);
                int rows = st.getUpdateCount();
                System.out.println(rows + " rows affected");
            }
        }
        public static void deleteAllReservations (Connection con, Scanner sc, String permission) throws SQLException {

            String query = "DELETE from reservations";
          // String query="truncate table reservations";  can use but  don't need permission
            try (Statement st = con.createStatement()) {
                st.executeUpdate(permission);
                st.executeUpdate(query);
                int rows = st.getUpdateCount();
                System.out.println(rows + " rows affected");
            }
        }


        //    most of the time dont accept because names can be similar
    /* public static void deleteReservationByName(Connection con, Scanner sc,String permission) throws SQLException {

             System.out.print("Enter name:  ");
             String name = sc.next();

        String query="DELETE from  reservations  WHERE Guest_Name='"+name+"'";
        try(Statement st =con.createStatement()){
            st.executeUpdate(permission);
            st.executeUpdate(query);
            int rows=st.getUpdateCount();
            System.out.println(rows+" rows affected");
        }
    }  */

    }
