<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ page import = "java.time.LocalDate,java.time.LocalTime" %>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
	<body>
	
	<%-- Including resource: Demo.html --%>
	<%@ include file="Demo.html" %>
	<h2>Welcome to jsp tags Demostration...</h2>
	
	<%--Declaring a variable and define some methods  --%>
	
	<%!
		int num=7;
		public String sayWelcome(String name){
			return "Welcome "+ name;
		}
	%>
	
	<h2>Num = <%=num %></h2>
	<h2>Square of <%=num %> is <%=(num*num) %></h2>
	<h2>Is <%=num %> &lt; 9? <%=(num<9) %></h2>
	<h2>The method is saying <%=sayWelcome("Jack") %></h2>
	
	<%--Printing Hello 5 times usiing hiii elements --%>
	<%
	
		for(int i =1;i<=5;i++){
			
	
	%>
	
	    <h1>Hello</h1>
	<%
		}
	%>
	
	
	<%-- Displaying today's Date AND today's Time --%>
	<%
	LocalDate  today = LocalDate.now();
	LocalTime now  = LocalTime.now();

	%>
	<h2>Today's Date is <%=today %></h2>
	<h2>Current Time is <%=now %></h2>
	
	
	</body>
</html>