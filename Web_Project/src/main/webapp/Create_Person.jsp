<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

	<body>
	
	     <%-- Instancitating a bean of type Person and putting it into SESSION Scope --%>
	     <jsp:useBean id="pers" class="example.beans.Person" scope="session"/>
	     <%--Setting values for all the properties of the bean --%>
	     <jsp:setProperty property="*" name="pers"/>   //Approach No 1st
	     <h1>
	     
	     Person Created, To View , Please <a href="Show_Person.jsp">Click Here...</a> 
	     
	     </h1>
	
	
	</body>
	
</html>