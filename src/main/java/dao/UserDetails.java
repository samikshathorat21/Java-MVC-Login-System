package dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import db.DBConnector;
import dto.UserDetailsDTO;

public class UserDetails 
{
	void getUserDetail(String username)
	{
		
	}
	public ArrayList<UserDetailsDTO> getAlluserDeatils()
	{
		ArrayList<UserDetailsDTO> l1 = new ArrayList<UserDetailsDTO>();
		
		try
		{
			Statement st = DBConnector.getStatement();
			ResultSet rs = st.executeQuery("SELECT * fROM emp");
			while(rs.next())
			{
				UserDetailsDTO user = new UserDetailsDTO();
				user.setEmpId(rs.getString(1));
				user.setEmpName(rs.getString(2));
				user.setEmpPassword(rs.getString(3));
				user.setEmpSalary(rs.getString(4));
				user.setEmpCity(rs.getString(5));
				
				l1.add(user);
			}
		}
		catch (SQLException e) 
		{
           System.out.println(e);
        }
		return l1;
	}
}
