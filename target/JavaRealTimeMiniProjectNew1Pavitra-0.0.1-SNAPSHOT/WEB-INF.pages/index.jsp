<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Citizen Plan Report</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
        }

        h2 {
            color: #333;
            margin-bottom: 20px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }

        th, td {
            border: 1px solid #ddd;
            padding: 10px;
            text-align: left;
        }

        th {
            background-color: #4CAF50;
            color: white;
        }

        tr:nth-child(even) {
            background-color: #f2f2f2;
        }

        tr:hover {
            background-color: #ddd;
        }

        .btn-container {
            margin-bottom: 20px;
        }

        .btn {
            padding: 8px 15px;
            margin-right: 10px;
            background-color: #4CAF50;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            text-decoration: none;
        }

        .btn:hover {
            background-color: #45a049;
        }
    </style>
</head>
<body>
<h2>Citizen Plan Report</h2>

<div class="btn-container">
    <a href="excel" class="btn">Download Excel</a>
    <a href="pdf" class="btn">Download PDF</a>
    <a href="users" class="btn">View Users</a>
</div>

<table>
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
            <td>${plan.planStatus}</td>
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
