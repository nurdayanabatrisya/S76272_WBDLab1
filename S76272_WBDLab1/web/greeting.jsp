<%-- 
    Document   : greeting
    Created on : 31 Mar 2026, 4:27:53 pm
    Author     : S76272_Nurdayana Batrisya
--%>

<%@page import="java.util.Date"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Greeting Page</title>
        <% 
            // Refresh every 5 seconds
            response.setIntHeader("Refresh", 5); 
        %>
    </head>
    <body>
        <h1>Hello, <%= request.getAttribute("userName") %>!</h1>

        <p>The current date and time is: 
        <% 
            Date date = new Date();
            out.print(date.toString());
        %>
        </p>
    </body>
</html>