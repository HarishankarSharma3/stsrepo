<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Information Table</title>
    <style>
        table {
            width: 100%;
            border-collapse: collapse;
        }
        th, td {
            padding: 10px;
            border: 1px solid #ddd;
            text-align: left;
        }
        th {
            background-color: #f2f2f2;
        }
    </style>
</head>
<body>
    <h1>User Information Table</h1>

    <table>
        <thead>
            <tr>
                <th>Name</th>
                <th>Email</th>
                <th>Date</th>
                <th>System</th>
                <th>Gender</th>
            </tr>
        </thead>
        <tbody>
            <%-- Example data insertion --%>
            <tr>
                <td>John Doe</td>
                <td>john.doe@example.com</td>
                <td>2025-03-21</td>
                <td>Windows 10</td>
                <td>Male</td>
            </tr>
            <tr>
                <td>Jane Smith</td>
                <td>jane.smith@example.com</td>
                <td>2025-03-20</td>
                <td>Mac OS</td>
                <td>Female</td>
            </tr>
            <%-- Add dynamic JSP logic here to populate table data --%>
            <% 
                // Example dynamic content for JSP
                String[] names = {"Alice", "Bob"};
                String[] emails = {"alice@example.com", "bob@example.com"};
                String[] dates = {"2025-03-22", "2025-03-23"};
                String[] systems = {"Linux", "Windows 7"};
                String[] genders = {"Female", "Male"};

                for (int i = 0; i < names.length; i++) {
            %>
                <tr>
                    <td><%= names[i] %></td>
                    <td><%= emails[i] %></td>
                    <td><%= dates[i] %></td>
                    <td><%= systems[i] %></td>
                    <td><%= genders[i] %></td>
                </tr>
            <% 
                }
            %>
        </tbody>
    </table>
</body>
</html>
