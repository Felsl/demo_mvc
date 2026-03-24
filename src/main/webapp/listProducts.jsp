<%@ page import="java.util.*, model.ProductClass" %>
<a href="ProductController?action=new">Thêm sản phẩm</a>
<table border="1">
<tr><th>ID</th><th>Name</th><th>Order</th><th>Active</th><th>Action</th></tr>
<%
    List<ProductClass> products = (List<ProductClass>) request.getAttribute("products");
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
<% } %>
</table>
