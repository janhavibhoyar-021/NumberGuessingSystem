<%-- 
    Document   : result
    Created on : Jul 7, 2026, 2:48:16 PM
    Author     : janha
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Result</title>
        <link rel="stylesheet" href="style.css">
    </head>
    <body>
        <div class="container">
            
            <h1>Number Guessing Game</h1>
            <h2> <%= request.getAttribute("message") %></h2>
            
            <p class="subtitle">
                Attempts:
                <b><%= request.getAttribute("attempts") %>
                </b>
            </p>
            
            <form action="index.html">
                <button type="submit">Try again</button> 
            </form>
        </div>
    </body>
</html>
