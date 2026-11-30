import java.sql.*;

public class JdbConnectivity {


// ---------------Creating Table--------------

    public static void CreateTable() throws Exception{
        String url = "jdbc:mysql://localhost:3306/it";
        String username = "your user name";
        String password = "your password";


Connection con = DriverManager.getConnection(url,username,password);
Statement st = con.createStatement();
String sql = "Create Table Course(C_id int,C_name varchar(100))";
st.executeUpdate(sql);
        System.out.println("Table Create Sucessful");
con.close();

    }
//----------------Insert-----------------

    public static void Insert() throws Exception {
        String url = "jdbc:mysql://localhost:3306/it";
        String username = "your user name";
        String password = "your password";


        Connection con = DriverManager.getConnection(url, username, password);
        Statement st = con.createStatement();
        String sql = "INSERT INTO Std_Details values (19,'Jagadesh',7.54)";
        int val = st.executeUpdate(sql);

        con.close();


        System.out.println("Insert sucessfull");
    }

//----------------Select-----------------------

    public static void Select() throws Exception{
        String url = "jdbc:mysql://localhost:3306/it";
        String username = "your user name";
        String password = "your password";
        String sql = "Select * from Std_Details";


Connection con = DriverManager.getConnection(url , username , password);
Statement st = con.createStatement();
ResultSet rs = st.executeQuery(sql);
       while ( rs.next()) {
           System.out.println(rs.getInt(1));
       }
con.close();


        System.out.println("Connection Sucessfully");

    }


//-----------------Update-------------------

    public static void Update() throws Exception {
        String url = "jdbc:mysql://localhost:3306/it";
        String username = "your user name";
        String password = "your password";


        Connection con = DriverManager.getConnection(url, username, password);
        Statement st = con.createStatement();
        String sql = "update Std_Details set reg_no = 45 where Std_Name = 'jagadesh' ";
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
        Statement st = con.createStatement();
        String sql = "DELETE from Std_Details where reg_no = 45";
        int val = st.executeUpdate(sql);

        con.close();


        System.out.println("Delet sucessfull");
    }


    public static void main(String[] args) throws Exception {
       // CreateTable();
        //Select();
        //Insert();
        //Update();
       // Delete();


    }
}

