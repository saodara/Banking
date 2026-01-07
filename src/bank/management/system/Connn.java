package bank.management.system;

import java.sql.*;

public class Connn {
    public Connection con;
    public Statement statement;

    public Connn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/bankmanagementsystem", "root", ""
            );
            statement = con.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
