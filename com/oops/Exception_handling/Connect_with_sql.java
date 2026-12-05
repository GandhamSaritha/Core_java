package com.oops.Exception_handling;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


public class Connect_with_sql {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
///		Step 1: Loading the Driver class
//		forName method : Returns the Class object associated with the class 
//		or interface with the given string name.
//		Loading or creating the Objects from Secondary Memory to Primary memory is the concept of 
//		Reflection API, Because of this Java is Dynamic.
		Class.forName("com.mysql.cj.jdbc.Driver");
///		Step 2: Establish the Connection Between the JDBC & MYSQL
//		Attempts to establish a connection to the given database URL.
//		A connection(interface) (session) with a specific database. 
//		SQL statements are executed and results are returned within the context of a connection.
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/product","root","root");
		Statement st=con.createStatement();
///		Step 3: Create a Statement Object
//		createStatement() -> Creates a Statement object for sending SQL statements to the database.
//		Statement(interface): The object used for executing a static SQL statement and returning the results it produces.	
		String sql="select * from emp";			
/// Step 4: Create a ResultSet
//		executeQuery() -> Executes the given SQL statement, 
//		which returns a single ResultSet object.

		ResultSet rs=st.executeQuery(sql);
/// Step 5 : Representing the Data
// next() --> Moves the cursor forward one row from its current position.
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
///		Step 6 : Closing all the Connection Related Objects.
		rs.close();
		st.close();
		con.close();
	}

}