package com.royal.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import com.royal.bean.StudentBean;
import com.royal.util.DBConnection;

public class StudentDao 
{
	public int insertStudent(StudentBean sbean) 
	{
		String insertQuery = "INSERT INTO student(full_name,age,course,gender,hobbies,date_of_birth,email,mobile,address) "
				+ "VALUES('"+sbean.getFullname()+"',"+sbean.getAge()+",'"+sbean.getCourse()+"','"+sbean.getGender()+"','"+sbean.getHobbiesStr()+"','"+sbean.getDob()+"','"+sbean.getEmail()+"','"+sbean.getMobile()+"','"+sbean.getAddress()+"')";
		
		System.out.println("insertQuery : " + insertQuery);
		
		
		Connection conn = DBConnection.getDBInstance();
		int rowsAffected  = 0 ; 
		Statement stmt = null;
		if (conn!=null) 
		{
			try 
			{
				stmt = conn.createStatement();
				
				rowsAffected = stmt.executeUpdate(insertQuery);
			} catch (SQLException e) 
			{
				e.printStackTrace();
			}
			
		} else 
		{
			System.out.println("DB not connected : " + conn);
		}
		return rowsAffected ;	
	}
	public int updateStudent(StudentBean sbean, int id) 
	{
		String hobbiesStr = sbean.getHobbiesStr();
		String updateQuery = "UPDATE student SET full_name='"+sbean.getFullname()+"',age="+sbean.getAge()+" , course='"+sbean.getCourse()+"',gender='"+sbean.getGender()+"',hobbies='"+hobbiesStr+"',date_of_birth='"+sbean.getDob()+"',mobile='"+sbean.getMobile()+"',address='"+sbean.getAddress()+"' WHERE id="+id;

		System.out.println("updateQuery : " + updateQuery);
		
		Connection conn = DBConnection.getDBInstance();
		int rowsAffected  = 0 ; 
		Statement stmt = null;
		if (conn!=null) 
		{
			try 
			{
				stmt = conn.createStatement();
				
				rowsAffected = stmt.executeUpdate(updateQuery);
			} catch (SQLException e) 
			{
				e.printStackTrace();
			}
			
		} else 
		{
			System.out.println("DB not connected : " + conn);
		}
		return rowsAffected ;	
	}
	public StudentBean getStudentById(int id) 
	{
		String selectQuery = "SELECT * FROM student WHERE id="+id;
		
		Connection conn = DBConnection.getDBInstance();
		Statement stmt = null;
		ResultSet rs = null;
		StudentBean sbean = null;
		if (conn != null) 
		{
			try 
			{
				stmt = conn.createStatement();
			
				rs = stmt.executeQuery(selectQuery);
				
				rs.next(); 

				int id1 = rs.getInt(1);
				String fullName  = rs.getString(2);
				int age = rs.getInt(3);
				String course = rs.getString(4);
				String gender = rs.getString(5);
				String hobbiesStr = rs.getString(6);
				String dob  = rs.getString(7);
				String email = rs.getString(8);
				String mobile = rs.getString(9);
				String address = rs.getString(10);
					
				// String -- String Array --- ,
				
				String hobbies[] = hobbiesStr.split(",");
				
				sbean = new StudentBean(id, fullName, age, course, gender, hobbies, dob, email, mobile, address);
				
			} catch (SQLException e) 
			{
				e.printStackTrace();
			}
		} else 
		{
			System.out.println("StudentDao---getAllStudentRecords() DB not connected");
		}
		return sbean;
	}
	public int deleteStudentbyId(int id) 
	{
		String deleteQuery = "DELETE FROM student WHERE id = "+id;

		Connection conn = DBConnection.getDBInstance();
		int rowsAffected  = 0 ; 
		Statement stmt = null;
		if (conn!=null) 
		{
			try 
			{
				stmt = conn.createStatement();
				
				rowsAffected = stmt.executeUpdate(deleteQuery);
			} catch (SQLException e) 
			{
				e.printStackTrace();
			}
			
		} else 
		{
			System.out.println("DB not connected : " + conn);
		}
		return rowsAffected ;	
	}
	 public ArrayList<StudentBean> getStudentsByPage(int start, int total) {

	        ArrayList<StudentBean> list = new ArrayList<>();
	        try {
	            Connection conn = DBConnection.getDBInstance();

	            String sql = "SELECT * FROM student LIMIT ?, ?";
	            PreparedStatement pstmt = conn.prepareStatement(sql);

	            pstmt.setInt(1, start);   // offset
	            pstmt.setInt(2, total);   // records per page

	            ResultSet rs = pstmt.executeQuery();

	            while (rs.next()) {

	                String hobbiesStr = rs.getString("hobbies");
	                String hobbies[] = hobbiesStr.split(",");

	                StudentBean sbean = new StudentBean(
	                        rs.getInt("id"),
	                        rs.getString("full_name"),
	                        rs.getInt("age"),
	                        rs.getString("course"),
	                        rs.getString("gender"),
	                        hobbies,
	                        rs.getString("date_of_birth"),
	                        rs.getString("email"),
	                        rs.getString("mobile"),
	                        rs.getString("address")
	                );

	                list.add(sbean);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return list;
	 }
	 public ArrayList<StudentBean> getAllStudentRecords() {

	        String selectQuery = "SELECT * FROM student";

	        Connection conn = DBConnection.getDBInstance();
	        Statement stmt = null;
	        ResultSet rs = null;
	        StudentBean sbean = null;

	        ArrayList<StudentBean> list = new ArrayList<StudentBean>();

	        if (conn != null) {
	            try {
	                stmt = conn.createStatement();
	                rs = stmt.executeQuery(selectQuery);

	                while (rs.next()) {

	                    int id = rs.getInt(1);
	                    String fullName = rs.getString(2);
	                    int age = rs.getInt(3);
	                    String course = rs.getString(4);
	                    String gender = rs.getString(5);
	                    String hobbiesStr = rs.getString(6);
	                    String dob = rs.getString(7);
	                    String email = rs.getString(8);
	                    String mobile = rs.getString(9);
	                    String address = rs.getString(10);

	                    String hobbies[] = hobbiesStr.split(",");

	                    sbean = new StudentBean(id, fullName, age, course,
	                            gender, hobbies, dob, email, mobile, address);

	                    list.add(sbean);
	                }

	            } catch (SQLException e) {
	                e.printStackTrace();
	            }
	        } else {
	            System.out.println("StudentDao---getAllStudentRecords() DB not connected");
	        }

	        return list;
	    }


	public boolean isUserEmailUnique(String email) 
	{
		String isAvailableEmailQuery = "SELECT * from student WHERE email='"+email+"'";
		
		System.out.println("isAvailableEmail : " + isAvailableEmailQuery);
		
		Connection conn = DBConnection.getDBInstance();
		Statement stmt = null;
		ResultSet rs = null;
		if (conn != null) 
		{
			try 
			{
				stmt = conn.createStatement();
			
				rs = stmt.executeQuery(isAvailableEmailQuery);
				
				if (rs.next()) 
				{
					return false;
				}
				
			} catch (SQLException e) 
			{
				e.printStackTrace();
			}
		} else 
		{
			System.out.println("StudentDao---isUserEmailUnique() DB not connected");
		}
		return true;
	}
	public ArrayList<StudentBean> getStudents(int start, int limit) {

	    ArrayList<StudentBean> list = new ArrayList<>();

	    try {
	        Connection conn = DBConnection.getDBInstance();

	        String sql = "SELECT * FROM student LIMIT ?, ?";
	        PreparedStatement pstmt = conn.prepareStatement(sql);

	        pstmt.setInt(1, start);
	        pstmt.setInt(2, limit);

	        ResultSet rs = pstmt.executeQuery();

	        while (rs.next()) {

	            String hobbiesStr = rs.getString("hobbies");
	            String hobbies[] = hobbiesStr.split(",");

	            StudentBean sbean = new StudentBean(
	                    rs.getInt("id"),
	                    rs.getString("full_name"),        // ✅ correct column name
	                    rs.getInt("age"),
	                    rs.getString("course"),
	                    rs.getString("gender"),
	                    hobbies,
	                    rs.getString("date_of_birth"),
	                    rs.getString("email"),
	                    rs.getString("mobile"),
	                    rs.getString("address")
	            );

	            list.add(sbean);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}


	public int getTotalRecords() 
	{
		int count = 0;
		
		try 
		{
			Connection conn = DBConnection.getDBInstance();
			
			String sql = "SELECT COUNT(*) FROM student";
			PreparedStatement pstmt = conn.prepareStatement(sql);
			
			ResultSet rs = pstmt.executeQuery();
			
			if(rs.next()) 
			{
				count = rs.getInt(1);
			}
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		
		return count;
	}
}

