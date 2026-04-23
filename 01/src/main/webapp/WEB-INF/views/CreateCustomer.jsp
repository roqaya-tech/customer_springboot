<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta http-equiv="X-UA-Compatible" content="IE=edge">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Customer Creation</title>
        <link rel="stylesheet" href="/webjars/bootstrap/5.3.8/css/bootstrap.min.css">
    </head>
    <body>
        <header class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
            <div class="container-fluid">
                <span class="navbar-brand mb-0 h1">Customer Creation</span>
            </div>
        </header>
        <main class="container">
            <form action="/saveCustomer" method="post">
                <div class="form-group mb-3">
                    <label for="firstName" class="form-label">First Name : </label>
                    <input type="text" class="form-control" id="firstName" name="firstName">
                </div>
                <div class="form-group mb-3">
                    <label for="lastName" class="form-label">Last Name : </label>
                    <input type="text" class="form-control" id="lastName" name="lastName">
                </div>
                <div class="form-group mb-3">
                    <label for="email" class="form-label">Email : </label>
                    <input type="email" class="form-control" id="email" name="email">
                </div>
                <div class="form-group mb-3">
                    <label for="address" class="form-label">Address : </label>
                    <input type="text" class="form-control" id="address" name="address">
                </div>
                <div>
                    <input type="submit" class="btn btn-primary" value="Save">
                </div> 
            </form>
        </main>
        <footer>
            <a href="customersList">Customers List</a>
        </footer>
    </body>
</html>