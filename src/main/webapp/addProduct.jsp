<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<form action="ProductController?action=insert" method="post">

    Name: <input type="text" name="proName"><br>
    Order: <input type="number" name="oder"><br>
    Active: <input type="checkbox" name="isActive"><br>
    <input type="submit" value="Save">
</form>
