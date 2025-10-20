package org.jsp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class FindAll {
	public static void main(String[] args) {
		Connection con = null;
		Statement st = null;
		ResultSet rs = null;
		String qry = "select * from User";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Class is loaded");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_crud", "root", "root");
			System.out.println("connection done");
			st = con.createStatement();
			System.out.println("statement is created");
			rs = st.executeQuery(qry);
			System.out.println("query is excecuted");
			while (rs.next()) {
				System.out.println("--------------");
				System.out.println(rs.getInt(1));
				System.out.println(rs.getString(2));

			}
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}

	}
}
