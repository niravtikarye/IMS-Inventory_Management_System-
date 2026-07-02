<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <title>Category Data</title>
    <script src="script.js" ></script>
</head>
<body>
    <h1>Category Data</h1>
        	<form action="/category/add" method="post" modelAttribute="categoryVO">
            <label for="categoryIdInput">Category Id :</label>
            <input type="text" id="categoryIdInput" name="categoryIdInput" required>
            <label for="categoryNameInput">Category Name:</label>
            <input type="text" id="categoryNameInput" name="categoryNameInput" required>
            <button type="submit" onclick="addCategory()">Add Category</button>
        </form>
    <table id="categoryTable">
        <!-- Table content will be dynamically added by JavaScript -->
    </table>

    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <!-- Display other properties as needed -->
        </tr>
        <c:forEach var="category" items="${categories}">
            <tr>
                <td>${category.categoryId}</td>
                <td>${category.categoryName}</td>
                <!-- Display other properties as needed -->
            </tr>
        </c:forEach>
    </table>
</body>
</html>
