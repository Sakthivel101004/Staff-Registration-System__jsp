<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Staff Login</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
</head>
<body>

<form class="container w-50 border border-2 border-primary p-4 mt-4 bg-info" action="stafflogin" method="post">

<h2 class="text-center text-white">StAff LogiN</h2>

<input class="form-control mt-3" type="text" name="id" placeholder="Enter your ID:" required>
<input class="form-control mt-3" type="password" name="password" placeholder="Enter your password:" required>

<button class="form-control mt-3 btn btn-outline-success text-white" class="form-control mt-3 btn btn-outline-success"  type="submit">Login</button>

<a class="btn btn-danger  mt-3" href="staffregistration.jsp">Staff Register</a>
</form>

</body>
</html>

