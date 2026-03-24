<%@ page import="model.ProductClass"%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
ProductClass p = (ProductClass) request.getAttribute("product");
%>
<form action="ProductController?action=update" method="post">
	<input type="hidden" name="productID" value="<%=p.getProductID()%>">
	Name: <input type="text" name="proName" value="<%=p.getProName()%>"><br>
	Order: <input type="number" name="oder" value="<%=p.getOder()%>"><br>
	Active: <input type="checkbox" name="isActive"
		<%=p.isActive()?"checked":""%>><br> <input type="submit"
		value="Update">
</form>
