<%@page import="java.util.Iterator"%>
<%@page import="dto.UserDetailsDTO"%>
<%@page import="java.util.ArrayList"%>
<%@page import="dao.UserDetails"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All User Details</title>
</head>
<body bgcolor="lavender">
	<%
		UserDetails ob1 = new UserDetails();
		ArrayList<UserDetailsDTO> l1 = ob1.getAlluserDeatils();
		
		Iterator<UserDetailsDTO> i = l1.iterator();
	%>
	<table border=1>
		<tr>
			<td><strong>Emp ID</strong></td>
			<td><strong>Emp Name</strong></td>
			<td><strong>Emp Password</strong></td>
			<td><strong>Emp Salary</strong></td>
			<td><strong>Emp City</strong></td>
		</tr>
		
	<%
		while(i.hasNext())
		{
			UserDetailsDTO user = i.next();
	%>
		<tr>
			<td><strong><%=user.getEmpId()%></strong></td>
			<td><strong><%=user.getEmpName()%></strong></td>
			<td><strong><%=user.getEmpPassword()%></strong></td>
			<td><strong><%=user.getEmpSalary()%></strong></td>
			<td><strong><%=user.getEmpCity()%></strong></td>
		</tr>
	<% 

		}
	%>	
	</table>
</body>
</html>