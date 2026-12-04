package com.oops.Exception_handling;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class Connect_with_sql {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/product","root","root");
		Statement st=con.createStatement();
		String sql="select * from emp";
		ResultSet rs=st.executeQuery(sql);
		while(rs.next()) {
			System.out.println(rs.getInt(1)+ " " + rs.getString(2)+ " "+rs.getString(3)+ " "+rs.getInt(4)+ " "+rs.getDate(5)+ " "+rs.getInt(6)+ " "+rs.getInt(7)+ " "+rs.getInt(8)+ " ");
//			System.out.println();
//			System.out.println(rs.getString(3)+ " ");
//			System.out.println(rs.getInt(4)+ " ");
//			System.out.print(rs.getDate(5)+ " ");
//			System.out.print(rs.getInt(6)+ " ");
//			System.out.print(rs.getInt(7)+ " ");
//			System.out.print(rs.getInt(8)+ " ");
			
		}
		rs.close();
		st.close();
		con.close();
	}

}