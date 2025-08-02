<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="h" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Form Example</title>
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
    <script type="text/javascript">
    $(document).ready(function(){
        $("#stCode").change(function(){
            var selectedState = $(this).val();
            $.ajax({
                url: "distList?stCode=" + selectedState,
                type: "GET",
                success: function(response) {
                    console.log(response);
                    var distDropdown = $("#distCode");
                    distDropdown.empty();
                    distDropdown.append("<option value=''>-- Select District --</option>");
                    $.each(response, function(index, item) {
                        distDropdown.append("<option value='" + item.distCode + "'>" + item.distName + "</option>");
                    });
                },
                error: function(error) {
                    console.log("Error fetching districts:", error);
                }
            });
        });
    });
    </script>
</head>
<body>
<h:form action="save" modelAttribute="k">
    <table border="3" bgcolor="cyan">
        <tr>
            <td>State Name</td>
            <td>
                <h:select path="stCode" id="stCode">
                    <h:options items="${stlist}" itemLabel="stName" itemValue="stCode"/>
                </h:select>
            </td>
            <td>District Name</td>
            <td>
                <h:select path="distCode" id="distCode">
                </h:select>
            </td>
        </tr>
        <tr>
            <td>Name</td>
            <td><h:input path="name"/></td>
            <td>Phone</td>
            <td><h:input path="mobile"/></td>
        </tr>
        <tr>
            <td><input type="submit" value="Submit"></td>
            <td><a href="view">VIEW</a></td>
        </tr>
    </table>
</h:form>
</body>
</html>
