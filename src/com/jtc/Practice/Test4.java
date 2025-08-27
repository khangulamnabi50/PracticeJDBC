package com.jtc.Practice;

import com.jtc.jdbc.util.*;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Test4 {
	public static void main(String[] args) {
		
		Connection con = null;
		PreparedStatement ps =null;
		Statement st =null;
		ResultSet rs =null;
		
	// Make try catch block
		
		try {
			
			// 1 Establish the connection
	          con = JDBCUtil.getMySQLConnection();
	          
	        // 2 write sql query
	          String sql = "insert into employees2 (ename ,email) values (?,?)";
	        
	        // 3 get prepared statement object
	          
	          ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			
			// set value
	          
	          ps.setString(1, "khan");
	          ps.setString(2, "khan@com");
	          int x = ps.executeUpdate();
	          
	          if (x>0){
	        	  System.out.println("Insert data successfully");
	        	  
	        	  // Get auto genereted Key
	        	  
	        	  rs = ps.getGeneratedKeys();
	        	  
	        	  if(rs.next()) {
	        		  int generatedId = rs.getInt(1); // 1 index /column number h 
	        		 
		        	  System.out.println("Auto Genereted Key - " +  generatedId);
	        	  }
	        	  
	          }else {
	        	  System.out.println("Data not insert");
	          }
	          
	          // read data using select query
	          
	          String selectQuery = "select * from employees2";
	          
	          ps = con.prepareStatement(selectQuery);
	          rs = ps.executeQuery();
	          
	          while(rs.next()) {
	        	  int eid = rs.getInt("eid"); // eid column name ha na ka cloumn number/index
	        	  String ename = rs.getString("ename");
	        	  String email = rs.getString("email");
	        	  System.out.println("eid " + eid + "ename " + ename + "email " +email);
	          }
			
		}catch(Exception e){
			e.printStackTrace();
		}finally {
			JDBCUtil.cleanup(rs, st, ps, con);
		}
         
          
          
		
	}

}
