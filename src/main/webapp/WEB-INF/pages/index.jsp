<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Dashboard</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; }
        h1 { color: #333; }
        table { border-collapse: collapse; width: 100%; margin-top: 20px; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #f2f2f2; }
        a.button { display: inline-block; padding: 8px 12px; margin: 5px; background-color: #4CAF50; color: white; text-decoration: none; border-radius: 4px; }
        a.button:hover { background-color: #45a049; }
    </style>
</head>
<body>
<h1>Dashboard</h1>

<!-- Section for Users -->
<h2>Users</h2>
<a class="button" href="/users">View Users</a>
<a class="button" href="/users/export/excel">Download Excel</a>
<a class="button" href="/users/export/pdf">Download PDF</a>

<!-- Section for Citizen Plans -->
<h2>Citizen Plans</h2>
<a class="button" href="/citizen-plans">View Citizen Plans</a>
<a class="button" href="/citizen-plans/download/excel">Download Excel</a>
<a class="button" href="/citizen-plans/download/pdf">Download PDF</a>

<!-- Optional: Display sample table if "plans" attribute exists -->
<c:if test="${not empty plans}">
    <table>
        <tr>
            <th>ID</th>
            <th>Citizen Name</th>
            <th>Plan Name</th>
            <th>Plan Status</th>
            <th>Gender</th>
            <th>Start Date</th>
            <th>End Date</th>
            <th>Benefit Amount</th>
        </tr>
        <c:forEach var="plan" items="${plans}">
            <tr>
                <td>${plan.id}</td>
                <td>${plan.citizenName}</td>
                <td>${plan.planName}</td>
                <td>${plan.planStatus}</td>
                <td>${plan.gender}</td>
                <td>${plan.startDate}</td>
                <td>${plan.endDate}</td>
                <td>${plan.benefitAmount}</td>
            </tr>
        </c:forEach>
    </table>
</c:if>

</body>
</html>
