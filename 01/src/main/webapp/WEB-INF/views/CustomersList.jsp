<%@ page pageEncoding="UTF-8" %>
<%@ page contentType="text/html; charset=UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Customers List</title>

    <!-- Bootstrap -->
    <link rel="stylesheet" href="/webjars/bootstrap/5.3.8/css/bootstrap.min.css">
</head>

<body>

<header>
    <nav class="navbar navbar-dark bg-dark">
        <div class="container-fluid">
            <span class="navbar-brand">Customer Management</span>
            <a href="createCustomer" class="btn btn-light">+ Add Customer</a>
        </div>
    </nav>

    <div class="p-3 text-center bg-light">
        <h2>Customers List</h2>
    </div>
</header>

<main class="container mt-5">

    <!-- Debug -->
    <p><strong>Total customers:</strong> ${customers.size()}</p>

    <table class="table table-striped table-bordered">
        <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>First Name</th>
                <th>Last Name</th>
                <th>Email</th>
                <th>Address</th>
                <th>State</th>
                <th>Actions</th> <!-- NEW -->
            </tr>
        </thead>

        <tbody>
            <c:forEach items="${customers}" var="c">
                <tr>
                    <td>${c.id}</td>
                    <td>${c.firstName}</td>
                    <td>${c.lastName}</td>
                    <td>${c.email}</td>
                    <td>${c.address}</td>
                    <td>${c.customerState}</td>

                    <!-- ACTION BUTTONS -->
                    <td>
                        <!-- EDIT -->
                        <a href="editCustomer?id=${c.id}" 
                           class="btn btn-warning btn-sm">
                           Edit
                        </a>

                        <!-- DELETE -->
                        <a href="deleteCustomer?id=${c.id}" 
                           class="btn btn-danger btn-sm"
                           onclick="return confirm('Are you sure?')">
                           Delete
                        </a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

</main>

<footer class="text-center mt-5">
    <p>© 2026 Customer App</p>
</footer>

</body>
</html>