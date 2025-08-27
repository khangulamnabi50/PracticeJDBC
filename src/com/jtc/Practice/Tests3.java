

                              // CRUD OPERATION USING PREPARESTATEMENT

package com.jtc.Practice;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class Tests3 {

	public static void main(String[] args) {
		Connection con =null;
		PreparedStatement ps =null;
		ResultSet rs =null;
		
		try {
			//step 1:Load the drive class.
			Class.forName("com.mysql.cj.jdbc.Driver");
			//step2. Establish the Connection.
			 con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myjdbcdb","root","khan123");
			
          // Delete Query for Duplicate data 
		/*	
			String deleteQuery = "delete from employees where eid IN(101,102,103)";
			
			ps = con.prepareStatement(deleteQuery);
			int deleteRow = ps.executeUpdate();
			
			if(deleteRow>0) {
				System.out.println("Duplicate data deleted");
			}else {
				System.out.println("Data not deleted");
			}
			*/
			// write Sql query Insert Data 
			
			String insertQuery = "insert IGNORE into employees (eid,ename) values (?,?),(?,?),(?,?),(?,?)";
			
			// create Prepared statement
			ps = con.prepareStatement(insertQuery);
			
			// set values
			
			ps.setInt(1, 101);
			ps.setString(2, "khan");
			ps.setInt(3, 102);
			ps.setString(4, "shan");
			ps.setInt(5, 103);
			ps.setString(6, "jhan");
			ps.setInt(7, 104);
			ps.setString(8, "aman");
			
			   int rows =ps.executeUpdate();
			   
			   if(rows>0) {
				   System.out.println("Data inserted");
			   }else {
				   System.out.println("Data not inserted");
			   }
			
			   // read the data
			   
			   // write select query
			   
			   System.out.println("Show all employess");
			   
			   String selectQuery = "select * from employees";
			   
			   ps = con.prepareStatement(selectQuery);
			   rs = ps.executeQuery();
			
			while(rs.next()) {
				int eid = rs.getInt("eid");
				String ename = rs.getString("ename");
				
				System.out.println("eid " + eid + "ename  " +  ename);
			}
			
			// delete id =102
			
			
			String deleteQur = "delete from employees where eid =?";
			ps = con.prepareStatement(deleteQur);
			ps.setInt(1, 102);  // setInt method always start index/placeholder 1
			ps.executeUpdate();
			
			System.out.println("Show all employess After delete eid = 102");
			
			String selectQuery1 = "select * from employees";
			   
			   ps = con.prepareStatement(selectQuery1);
			   rs = ps.executeQuery();
			
			while(rs.next()) {
				int eid = rs.getInt("eid");
				String ename = rs.getString("ename");
				
				System.out.println("eid " + eid + "ename  " +  ename);
			} 
			
			// Update Data
			
			String updateQuery = "update employees set ename = ? where eid = ?";
			ps = con.prepareStatement(updateQuery);
			ps.setString(1, "Azan");  // phle aap name set kr rhe ho tu setString use krenge na ki setInt
			ps.setInt(2,103 );
			
			ps.executeUpdate();
			
			System.out.println("Show all employess After Update");
			String selectQuery2 = "select * from employees";
			   
			   ps = con.prepareStatement(selectQuery2);
			   rs = ps.executeQuery();
			
			while(rs.next()) {
				int eid = rs.getInt("eid");
				String ename = rs.getString("ename");
				
				System.out.println("eid " + eid + "ename  " +  ename);
			} 
					
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			try{
				if(con!=null) 
					con.close();
				if(ps!=null) 
					ps.close();
				if(rs!=null) 
					rs.close();
				
				
				}catch(Exception e){
				System.out.println(e);
				}
		}
	}
}
