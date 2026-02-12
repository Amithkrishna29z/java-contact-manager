import java.lang.*;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ContactGroupController {

    private static String drivername = "org.sqlite.JDBC";
    private static String connstr = "jdbc:sqlite:sqlite/db/ContactDB.db";

    // Adds a new contact group to the database
    public static boolean AddContactGroup(String id, String name) {
        if (id == null || name == null)
            return false;

        try {
            String qry = "INSERT INTO ContactGroups VALUES " + "('" + id + "','" + name + "');";
            SQLAccess ac = new SQLAccess(drivername);
            ac.Open(connstr);
            ac.ExecuteNonQuery(qry);
            ac.Close();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Deletes a contact group from the database given its ID
    public static boolean DeleteContactGroup(String id) {
        if (id == null)
            return false;

        try {
            String qry = "DELETE FROM ContactGroups WHERE cgid='" + id + "';";
            SQLAccess ac = new SQLAccess(drivername);
            ac.Open(connstr);
            ac.ExecuteNonQuery(qry);
            ac.Close();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Retrieves all contact groups from the database
    public static List<ContactGroupItem> Listall() {
        List<ContactGroupItem> lst = new ArrayList<ContactGroupItem>();

        try {
            String qry = "SELECT * FROM ContactGroups;";
            SQLAccess ac = new SQLAccess(drivername);
            ac.Open(connstr);
            ResultSet res = ac.Execute(qry);
            while (res.next()) {
                ContactGroupItem it = new ContactGroupItem();
                it.id = res.getString("cgid");
                it.name = res.getString("cgname");
                lst.add(it);
            }
            ac.Close();
            return lst;
        } catch (Exception e) {
            return null;
        }
    }

    // Main method for testing the ContactGroupController functionality
    public static void main(String[] args) {
        AddContactGroup("PRE", "PRESENT FRIENDS");
        List<ContactGroupItem> lst = Listall();

        for (ContactGroupItem item : lst) {
            System.out.println(item.name);
        }

        DeleteContactGroup("PRE");

    }
}
