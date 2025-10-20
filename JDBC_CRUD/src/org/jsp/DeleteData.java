package org.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteData {
	public static void main(String[] args) {
		Connection con = null;
		Statement st = null;
		String qry = "delete from User where uid=103";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_crud", "root", "root");
			st = con.createStatement();
			int rs = st.executeUpdate(qry);
			if (rs != 0)
				System.out.println("user succesfully deleted");
			else
				System.out.println("user not found for this id");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}

	}
}
