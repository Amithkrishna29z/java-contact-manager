import java.lang.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SQLAccess {

    private Connection _con = null;
    private Statement _cmd = null;
    private ResultSet _res = null;
    private String _constr;

    // Constructor that loads the database driver
    public SQLAccess(String drivername) throws ClassNotFoundException {
        Class.forName(drivername);
    }

    // Opens a connection to the database
    public boolean Open(String constr) throws SQLException {
        _constr = constr;
        _con = DriverManager.getConnection(_constr);
        return true;
    }

    // Executes a SQL query and returns the result set
    public ResultSet Execute(String SQL) throws SQLException {
        if (_con == null)
            return null;

        if (_cmd != null)
            _cmd.close();

        _cmd = _con.createStatement();

        if (_res != null)
            _res.close();

        _res = _cmd.executeQuery(SQL);
        return _res;
    }

    // Executes a SQL non-query (UPDATE, INSERT, DELETE)
    public boolean ExecuteNonQuery(String SQL) {
        if (_con == null)
            return false;

        try {
            if (_cmd != null)
                _cmd.close();

            _cmd = _con.createStatement();
            _cmd.executeUpdate(SQL);
            return true;
        } catch (Exception e) {
            e.toString();
            return false;
        }
    }

    // Closes the database connection and resources
    public boolean Close() throws SQLException {
        if (_cmd != null) {
            _cmd.close();
            _cmd = null;
        }
        if (_con != null) {
            _con.close();
            _con = null;
        }
        return true;
    }

    // Main method for testing database operations
    public static void main(String[] args) {
        try {
            SQLAccess dal = new SQLAccess("org.sqlite.JDBC");
            dal.Open("jdbc:sqlite:sqlite/db/ContactDB.db");
            ResultSet res = dal.Execute("Select * from ContactGroups");
            while (res.next()) {
                System.out.println("Name: " + res.getString("cgname"));
            }
            System.out.println("--------------------------------------------------");
            dal.ExecuteNonQuery("insert into ContactGroups values ('FOO','FOOLISH');");
            res = dal.Execute("select * from ContactGroups;");
            while (res.next()) {
                System.out.println("Name: " + res.getString("cgname"));
            }
            dal.ExecuteNonQuery("Delete from ContactGroups where cgid='FOO';");
            System.out.println("--------------------------------------------------");
            res = dal.Execute("select * from ContactGroups;");
            while (res.next()) {
                System.out.println("Name: " + res.getString("cgname"));
            }
            dal.Close();

        } catch (Exception e) {
            System.out.println("Exception " + e.toString());
        }
    }
}
