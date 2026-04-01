<%@page import="hibernate.models.studentregister"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%List<studentregister> l=(List<studentregister>) request.getAttribute("data"); %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>studentdetails</h1>
<table id="table-1">
	<thead>
		<tr>
			<th>id</th>
			<th>name</th>
			<th>username</th>
			<th>pinnumber</th>
			<th>email</th>
			<th>password</th>
			<th>mobilenumber</th>
		</tr>
	</thead>
	
	<tbody>
		<%if(l!=null &&!l.isEmpty()){
		for(studentregister sd:l){
		%>
	
	
		<tr>
			<td><%=sd.getId() %></td>
			<td><%=sd.getName() %></td>
			<td><%=sd.getUsername() %></td>
			<td><%=sd.getPinnumber() %></td>
			<td><%=sd.getEmail() %></td>
			<td><%=sd.getPassword() %></td>
			<td><%=sd.getMobilenumber() %></td>
		</tr>
		<%}
	}else{
		
		
	%>
	
	<%
	}%>
	</tbody>
	
	
</table>
</body>
</html>