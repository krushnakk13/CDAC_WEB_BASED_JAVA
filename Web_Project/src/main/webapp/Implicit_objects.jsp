<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

	<body bgcolor="Pink">
		<%-- Depostrating some implicit objects --%>
		<%-- Obtaining Session Id --%>
		
		<%
		    String sessionId = session.getId();
		%>
		
		<%-- Obtaining our slogan from application specific objects --%>
		<%
		     Object slogan = application.getAttribute("ourSlogan");
		%>
		<%-- Displaying session ID and slogan --%>
		<%
		out.println("<h2>Session ID: "+ sessionId + "<h2>");
		out.println("<h2>Our Slogan: "+ slogan + "<h2>");
		%>
	</body>
</html>