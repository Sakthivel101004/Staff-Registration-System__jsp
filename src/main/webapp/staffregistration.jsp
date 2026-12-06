<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Staff Register</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC" crossorigin="anonymous">
</head>
<body>

<form class="container w-50 border border-2 border-primary p-4 mt-4 bg-info  " action="staffregistration" method="post">
<h2 class="text-center text-white">Staff Registration</h2>

<input class="form-control mt-3"  type="text" name="id" placeholder="Enter your ID:" required>
<input class="form-control mt-3" type="text" name="name" placeholder="Enter your name:" required>
<input class="form-control mt-3" type="text" name="role" placeholder="Enter your Role:" required>
<input class="form-control mt-3" type="password" name="password" placeholder="Enter your password:" required>
<input class="form-control mt-3" type="email" name="email" placeholder="Enter your Email:" required>

<button class="form-control mt-3 btn btn-outline-success text-white" type="submit">Register</button>

<a class="btn btn-danger  mt-3" href="Stafflogin.jsp">Staff Login</a>
</form>

</body>
</html>



















