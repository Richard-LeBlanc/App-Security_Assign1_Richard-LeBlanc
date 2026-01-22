<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>

	<div align="center">
		<h1>Student Registration Page</h1>

		<!-- form action ="StudentServlet" method="post"> -->
		<form action="<%=request.getContextPath()%>/RegisterServlet"
			method="post">
			<table style="width: 80%">
				<tr>
					<td>User id:</td>
					<td><input type="text" pattern="^\d{5,12}$" name="userId" required />
				</tr>
				<tr>
					<td>Password:</td>
					<td><input type="password" 
					name="password" 
					pattern="^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*\W)(?!.* ).{8,16}$" 
					required/></td>
				</tr>
				<tr>
					<td>Name:</td>
					<td><input type="text" name="name" required /></td>
				</tr>
				<tr>
					<td>Address:</td>
					<td><input type="text" name="address" /></td>
				</tr>
				<tr>
					<td>Country:</td>
					<td>
						<select name="country" required>
							<option value="" disabled selected hidden>(please choose a country)</option>
							<option value="Canada">Canada</option>
							<option value="United States">United Stated</option>
							<option value="United Kingdom">United Kingdom</option>
							<option value="France">France</option>
							<option value="Spain">Spain</option>
							<option value="Germany">Germany</option>
							<option value="Brazil">Brazil</option>
							<option value="Russia">Russia</option>
							<option value="India">India</option>
							<option value="Australia">Australia</option>
							<option value="Portugal">Portugal</option>
							<option value="Mexico">Mexico</option>
							<option value="Taiwan">Taiwan</option>
							<option value="Hungary">Hungary</option>
							<option value="other">Other</option>
						</select>
					</td>
				</tr>

				<tr>
					<td>PostalCode:</td>
					<td><input name="postal_code" pattern="[A-Z]{1}[0-9]{1}[A-Z]{1}[0-9]{1}[A-Z]{1}[0-9]{1}" maxlength="6" required/></td>
				</tr>

				<tr>
					<td>Email:</td>
					<td><input type="email" name="email" required />
				</tr>
				<tr>
					<td>Sex:</td>
					<td>
						<input type="radio" name="sex" value="male"/> Male
						<input type="radio" name="sex" value="female"/> Female
					</td>
				</tr>
				<tr>
					<td>Language:</td>
					<td>
						<input type="checkbox" name="language" value="english" value="selected"/>English
						<input type="checkbox" name="Language" value="not english"/>Non English
					</td>
				</tr>
				<tr>
				<td>About:</td>
				<td><textarea name="about" rows="6" cols="50"></textarea></td>
				</tr>
				
			</table>
			<input type="submit" value="Submit" />
		</form>
	</div>

</body>
</html>