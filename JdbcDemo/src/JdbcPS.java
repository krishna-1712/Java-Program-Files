import java.sql.*;

public class JdbcPS {
// ---------------Creating Table--------------

    public static void CreateTable() throws Exception{

        String url = "jdbc:mysql://localhost:3306/it";     // "jdbc:mysql://localhost:3306/it";
        String username = "your user name";
        String password = "your password";
        Connection con = DriverManager.getConnection(url,username,password);
        String sql = "Create table Employee(emp_id int,emp_name varchar(50) , emp_location varchar(50))";

        PreparedStatement ps = con.prepareCall(sql);
       ps.executeUpdate();
con.close();
        System.out.println("Table Created");
    }



    //----------------Insert-----------------


public static void Insert() throws Exception {

    String url = "jdbc:mysql://localhost:3306/it";     // "jdbc:mysql://localhost:3306/it";
    String username = "your user name";
    String password = "your password";
    Connection con = DriverManager.getConnection(url, username, password);
    int id = 001;
    String name = "Keerthivasan";
    String location = "pondycherry";
    String sql = "INSERT INTO employee VALUES (?,?,?)";

    PreparedStatement ps = con.prepareCall(sql);

    ps.setInt(1,id);
    ps.setString(2,name);
    ps.setString(3,location);
         int result= ps.executeUpdate();
con.close();
    System.out.println(result + "Insert sucessfuk");

}
//----------------Select-----------------------
    public static void Select() throws Exception {
        String url = "jdbc:mysql://localhost:3306/it";
        String username = "your user name";
        String password = "your password";
        String sql = "Select * from employee";
        Connection con = DriverManager.getConnection(url, username, password);

        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()){
            System.out.println("ID:" + rs.getInt( 1));
            System.out.println("Name:" + rs.getString(2));
            System.out.println("location:" + rs.getString(3));

        }
        con.close();

    }

//-----------------Update-------------------

    public static void Update() throws Exception {
        String url = "jdbc:mysql://localhost:3306/it";
        String username = "your user name";
        String password = "your password";
        String sql = "update employee set emp_name = 'Krishnakumar' where emp_id = 15 ";

        Connection con = DriverManager.getConnection(url, username, password);
        PreparedStatement st = con.prepareStatement(sql);

        int val = st.executeUpdate(sql);

        con.close();


        System.out.println("Update sucessfull");
    }

    //--------------Delete--------------------

    public static void Delete() throws Exception {
        String url = "jdbc:mysql://localhost:3306/it";
        String username = "your user name";
        String password = "your password";


        Connection con = DriverManager.getConnection(url, username, password);
        String sql = "DELETE from Employee where emp_id = 1";
        PreparedStatement st = con.prepareStatement(sql);

        int val = st.executeUpdate(sql);

        con.close();


        System.out.println("Delet sucessfull");
    }

    public static void main (String[]args) throws Exception {
       // CreateTable();
//Insert();
//Select();
        //Update();
        //Delete();


    }
}