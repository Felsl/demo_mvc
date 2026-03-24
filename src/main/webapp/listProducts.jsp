<%@ page import="java.util.*, model.ProductClass" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Danh sách sản phẩm</title>
</head>
<body>

<a href="ProductController?action=new">Thêm sản phẩm</a>
<table border="1">
    <tr>
        <th>ID</th><th>Name</th><th>Order</th><th>Active</th><th>Action</th>
    </tr>
<%
    List<ProductClass> products = (List<ProductClass>) request.getAttribute("products");
    if (products != null && !products.isEmpty()) {
        for(ProductClass p : products){
%>
    <tr>
        <td><%= p.getProductID() %></td>
        <td><%= p.getProName() %></td>
        <td><%= p.getOder() %></td>
        <td><%= p.isActive() %></td>
        <td>
            <a href="ProductController?action=edit&id=<%=p.getProductID()%>">Edit</a>
            <a href="ProductController?action=delete&id=<%=p.getProductID()%>">Delete</a>
        </td>
    </tr>
<%
        }
    } else {
%>
    <tr><td colspan="5">Không có sản phẩm nào để hiển thị</td></tr>
<%
    }
%>
</table>

</body>
</html>
