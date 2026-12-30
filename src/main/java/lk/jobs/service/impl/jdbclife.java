package lk.jobs.service.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class jdbclife {

    static String  url="jdbc:mysql://172.20.10.10:3306/coop_life?zeroDateTimeBehavior=convertToNull";
    static Connection co=null;
    static Statement st=null;
    public static Connection con() throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection c= DriverManager.getConnection(url,"root", "sdu@fuox");
        return c;
    }


}
