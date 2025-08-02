<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="f" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login Page</title>
</head>
<body >
    <f:form action="login" method="post" modelAttribute="k">
        <table border="2" bgcolor="cyan">
            <tr>
                <td>UID</td>
                <td><f:input path="uid" /></td>
            </tr>
            <tr>
                <td>Pass</td>
                <td><f:password path="pass" /></td>
            </tr>
            <tr>
                <td colspan="2">
                    <input type="submit" value="LOGIN" />
                </td>
            </tr>
        </table>
    </f:form>
</body>
</html>
