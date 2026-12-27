<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html dir="ltr" lang="en">
<head><meta charset="UTF-8"><title>Product</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">Home</a>
<h1>Product</h1>
<p class="error"><c:out value="${error}"/></p>
<a href="products?action=new&providerId=<c:out value="${requestScope.providerId}"/>">+ Add</a>
<table>
<tr><th>ID</th><th>nameAr</th><th>nameEn</th><th>descriptionAr</th><th>descriptionEn</th><th>price</th><th>imagePath</th><th>categoryId</th><th>Actions</th></tr>
<c:forEach var="x" items="${items}">
<tr><td>${x.id}</td><td><c:out value="${x.nameAr}"/></td><td><c:out value="${x.nameEn}"/></td><td><c:out value="${x.descriptionAr}"/></td><td><c:out value="${x.descriptionEn}"/></td><td><c:out value="${x.price}"/></td><td><c:out value="${x.imagePath}"/></td><td><c:out value="${x.categoryId}"/></td>
<td><a href="products?action=edit&id=${x.id}&providerId=<c:out value="${requestScope.providerId}"/>">Edit</a> <form method="post" action="products" class="inline"><input type="hidden" name="providerId" value="<c:out value="${requestScope.providerId}"/>"><input type="hidden" name="csrf" value="${csrf}"><input type="hidden" name="action" value="activate"><input type="hidden" name="id" value="${x.id}"><button>Activate</button></form><form method="post" action="products" class="inline"><input type="hidden" name="providerId" value="<c:out value="${requestScope.providerId}"/>"><input type="hidden" name="csrf" value="${csrf}"><input type="hidden" name="action" value="deactivate"><input type="hidden" name="id" value="${x.id}"><button>Deactivate</button></form></td></tr>
</c:forEach>
</table>
</body></html>
