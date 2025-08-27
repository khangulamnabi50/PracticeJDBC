package com.jtc.Practice;
import com.jtc.jdbc.util.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.CallableStatement;


public class Test5 {
    public static void main(String[] args) {
		Connection con =null;
		ResultSet rs =null;
		CallableStatement cs = null;
		
		try {
			con = JDBCUtil.getMySQLConnection();
			cs = con.prepareCall("{call insertEmployees4(?,?)}");
			cs.setInt(1, 101);
			cs.setString(2, "khan");
			int x = cs.executeUpdate();
			if(x>0) {
				System.out.println("Data Insert");
			}else {
				System.out.println("Data not Insert");
			}
			
			cs = con.prepareCall("{call getShow()}");
			rs= cs.executeQuery();
			
			while(rs.next()) {
				int eid = rs.getInt("eid");
				String ename = rs.getString("ename");
				System.out.println("\teid " + eid + "\tename "+ename);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}finally {
			JDBCUtil.cleanup(rs, cs, con);
		}
	}
}
