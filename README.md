# demo_mvc

This is a basic CRUD java web to manage Product.

=========================================================================

Tech:
-Java Servlet & JSP
-Apache Tomcat 9.x
-MySQL 8.x
-JDBC (MySQL Connector/J)
-Eclipse IDE

=========================================================================

Project Structure
src/main/java
 ├── controller
 │    └── ProductController.java
 ├── model
 │    └── ProductDAO.java
 │    └── ProductClass.java
 └── view
src/main/webapp
 ├── addProduct.jsp
 ├── editProduct.jsp
 ├── listProducts.jsp
 └── WEB-INF/web.xml

=========================================================================

How to use:

1. Install Mysql and Tomcat 9

2. Create database

3. Add data

4. Put file mysql-connector-j-x.x.xx.jar into WEB-INF/lib.

5. Deploy project to Tomcat from eclipse

6. Access using:

	- http://localhost:8080/demo_mvc/ProductController?action=list for product list

	- http://localhost:8080/demo_mvc/ProductController?action=new to add item