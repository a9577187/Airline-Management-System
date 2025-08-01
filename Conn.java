package airlinemanagementsystem;

import java.sql.*;

public class Conn implements AutoCloseable {
    public Connection c;
    public PreparedStatement ps;
    public Statement s;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql:///airlinemanagementsystem", "root", "kali");
            s = c.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void close() throws SQLException {
        if (ps != null) ps.close();
        if (s != null) s.close();
        if (c != null) c.close();
    }
}