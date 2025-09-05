<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Citizen Plan Report</title>
</head>
<body>
<h2>Citizen Plan Report</h2>
<table border="1">
    <thead>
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
    </thead>
    <tbody>
    <c:forEach var="plan" items="${plans}">
        <tr>
            <td>${plan.id}</td>
            <td>${plan.citizenName}</td>
            <td>${plan.planName}</td>
            <td>${plan.status}</td>
            <td>${plan.gender}</td>
            <td>${plan.startDate}</td>
            <td>${plan.endDate}</td>
            <td>${plan.benefitAmount}</td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
