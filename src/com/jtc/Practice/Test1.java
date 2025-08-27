package com.jtc.Practice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;



//Q      Insert the Data in mycutomers table only check insert successfull or not  

public class Test1 {
    public static void main(String[] args) {
		Connection con =null;
		Statement st = null;
		
		try {
			//step 1:Load the drive class.
			Class.forName("com.mysql.cj.jdbc.Driver");
			//step2. Establish the Connection.
			 con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myjdbcdb","root","khan123");
			// step 3: Prepare the SQL Statement.
			 String SQL = "insert into mycustomers values(112,'k"
			 		+ "shan','rom@jtc',1234567,'Delhi')";
			// Step 4: Create the JDBC Statement.
			 st = con.createStatement();
			//Step 5: Submit the SQL Statement to Database using JDBC Statement.
			 int x = st.executeUpdate(SQL);
			// Step 6:Process the result.
			 if(x==1) {
				 System.out.println("Customer Record is Inserted Succesfully");
			 }else {
				 System.out.println("Sorry, Customer Record is Not Inserted");
			 }
		}
		
		catch(Exception ex){
			ex.printStackTrace();
		} 
		finally {
			// Step 7:Close all the resources.
			try {
				if(st !=null)
					st.close();
				if(con !=null)
					con.close();
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}
	}
}
