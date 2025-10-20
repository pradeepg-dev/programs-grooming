package org.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateData {
	public static void main(String[] args) {
		Connection con = null;
		Statement st = null;
		String qry = "update User set uname='g pradeep',phone=9008842522 where uid=101";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_crud", "root", "root");
			st = con.createStatement();
			st.executeUpdate(qry);
			System.out.println("updated succesfully.!!");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}
}
