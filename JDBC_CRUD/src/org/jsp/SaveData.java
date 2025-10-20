package org.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class SaveData {
	public static void main(String[] args) {
		Connection con = null;
		Statement st = null;
		String str = "insert into User values(103,'Ashok',123123123,'s123')";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver class is loaded");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_crud", "root", "root");
			st = con.createStatement();
			st.executeUpdate(str);
			System.out.println("query executed succesfully");
			System.out.println("Data inserted succesfully");
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		} finally {
			if (st != null) {
				try {
					st.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}

		}
	}
}
