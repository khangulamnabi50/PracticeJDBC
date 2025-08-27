package com.jtc.jdbc.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.CallableStatement;

public class JDBCUtil {
	
	public static Connection getMySQLConnection() {
		Connection con = null;
		Statement st = null;
		CallableStatement cs =null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
	        con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myjdbcdb","root","khan123");
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
	return con;
	}
	public static void cleanup(Statement st,Connection con){
	try{
	if(st!=null) 
		st.close();
	if(con!=null) 
		con.close();
	}catch(Exception e){
	e.printStackTrace();
	}
	}
	public static void cleanup(ResultSet rs,Statement st,PreparedStatement ps,Connection con){
	try{
	if(rs!=null) 
		rs.close();
	if(st!=null) 
		st.close();
	if(ps!=null) 
		ps.close();
	if(con!=null) 
		con.close();
	}catch(Exception e){
	System.out.println(e);
	}
	}
	
	public static void cleanup(ResultSet rs,CallableStatement cs,Connection con){
		try{
		if(rs!=null) 
			rs.close();
		if(cs != null) cs.close();
		if(con!=null) 
			con.close();
		}catch(Exception e){
		System.out.println(e);
		}
		}
	}

