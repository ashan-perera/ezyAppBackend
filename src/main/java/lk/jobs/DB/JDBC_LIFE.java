package lk.jobs.DB;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBC_LIFE {
   // static String url = "jdbc:oracle:thin:@192.168.1.33:1521:COOPINS";
    static String url = "jdbc:oracle:thin:@192.168.1.33:1521:COOPINS";

    public static Connection con() throws Exception {
        Class.forName("oracle.jdbc.OracleDriver");

        Connection c = DriverManager.getConnection(url, "COOPSDU", "SDUCOOP");

        return c;
    }
}
