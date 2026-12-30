package lk.jobs.service.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

//public class jdbc_per {
//    static String  url="jdbc:mysql://172.20.10.10:3306/cus_perspective_uat?zeroDateTimeBehavior=convertToNull";
//    static Connection co=null;
//    static Statement st=null;
//    public static Connection con() throws Exception {
//
//        Class.forName("com.mysql.cj.jdbc.Driver");
//
//        Connection c= DriverManager.getConnection(url,"perspective", "Pe@1234");
//        return c;
//    }
//}

public class jdbc_per {
    static String url = "jdbc:mysql://localhost:3306/cus_perspective_uat?useSSL=false&allowPublicKeyRetrieval=true&zeroDateTimeBehavior=convertToNull&serverTimezone=UTC";
    static Connection co=null;
    static Statement st=null;
    public static Connection con() throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection c= DriverManager.getConnection(url,"root", "1234");
        return c;
    }
}
