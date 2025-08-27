                  
                           /*  CRUD Operation Using Statement */


package com.jtc.Practice;
//import com.jtc.jdbc.util.*;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;


public class Test2 {
     
	public static void main(String[] args) {
		Connection con =null;
		Statement st =null;
		ResultSet rs = null;
		
		try {
			// 1) Load the Driver class
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			// 2) Establish the connection
		
			 con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myjdbcdb","root","khan123");
			
			// 3) Write SQL Query
			
			  //  1. Delete existing duplicates
//            String deleteQuery = "delete from employee where eid in (101,102)";
//            st = con.createStatement();
//            st.executeUpdate(deleteQuery);
			
			   // insert select delete update query
			
			String insertQuery = "insert IGNORE into employee (eid,name) values(101,'rihan'),(102,'shan'),(103,'khan')";
			String selectQuery = " select * from employee";
			String updateQuery = "update employee set name ='Jishan' where eid =101";
			String deleteQur   = "delete from employee where eid =102";
			
			// 4) create the statement
			
			st = con.createStatement();
			
			// 5) submit sql query to the database using statement
			
			int x = st.executeUpdate(insertQuery);
			
			if(x>0) {
				System.out.println("Insert data successfully");
			}else {
				System.out.println("Data not insert");
			}
			
			// write select query
			
			
			// 6) process the result or read the data using resultset
			
			rs = st.executeQuery(selectQuery);
			
			while(rs.next()) {
				int eid = rs.getInt("eid");
				String name = rs.getString("name");
				System.out.println("eid  "+ eid + "name "+ name);
			}
			
			// Update data
			
			st = con.createStatement();
			int y = st.executeUpdate(updateQuery);
			
			if(y>0) {
				System.out.println("Updat data successfully");
			}else {
				System.out.println(" Update Data not insert");
			}
			
           rs = st.executeQuery(selectQuery);
			System.out.println("update data");
			while(rs.next()) {
				int eid = rs.getInt("eid");
				String name = rs.getString("name");
				System.out.println("eid  "+ eid + "name "+ name);
			}
			
			// Delete eid =102  data
			
						st = con.createStatement();
						int z = st.executeUpdate(deleteQur);
						
						if(z>0) {
							System.out.println("Delete data successfully");
						}else {
							System.out.println(" Not deleted");
						}
						
			           rs = st.executeQuery(selectQuery);
						System.out.println("update data");
						while(rs.next()) {
							int eid = rs.getInt("eid");
							String name = rs.getString("name");
							System.out.println("eid  "+ eid + "name "+ name);
						}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if(con != null)
					con.close();
				if(st != null)
					st.close();
				if(rs != null)
					rs.close();
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
	}
}
