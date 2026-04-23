<%@ page pageEncoding="UTF-8" %>
<%@ page contentType="text/html; charset=UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Edit Customer</title>

    <link rel="stylesheet" href="/webjars/bootstrap/5.3.8/css/bootstrap.min.css">
</head>

<body>

<header>
    <nav class="navbar navbar-dark bg-dark">
        <div class="container-fluid">
            <a class="navbar-brand" href="#">Edit Customer</a>
            <a class="btn btn-light" href="customersList">Back to List</a>
        </div>
    </nav>
</header>

<main class="container mt-5">

    <form action="updateCustomer" method="post">

        <!-- IMPORTANT: ID (hidden) -->
        <input type="hidden" name="id" value="${customer.id}"/>

        <div class="mb-3">
            <label>First Name</label>
            <input type="text" class="form-control" name="firstName" value="${customer.firstName}">
        </div>

        <div class="mb-3">
            <label>Last Name</label>
            <input type="text" class="form-control" name="lastName" value="${customer.lastName}">
        </div>

        <div class="mb-3">
            <label>Email</label>
            <input type="email" class="form-control" name="email" value="${customer.email}">
        </div>

        <div class="mb-3">
            <label>Address</label>
            <input type="text" class="form-control" name="address" value="${customer.address}">
        </div>

        <button type="submit" class="btn btn-success">Update</button>

    </form>

</main>

</body>
</html>