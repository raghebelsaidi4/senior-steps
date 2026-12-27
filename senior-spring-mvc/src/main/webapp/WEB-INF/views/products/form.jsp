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
<form method="post" action="products">
<input type="hidden" name="providerId" value="<c:out value="${requestScope.providerId}"/>"><input type="hidden" name="csrf" value="${csrf}">
<input type="hidden" name="action" value="save">
<input type="hidden" name="id" value="${item.id}">
<label>nameAr <input type="text" name="nameAr" value="<c:out value="${item.nameAr}"/>"></label>
<label>nameEn <input type="text" name="nameEn" value="<c:out value="${item.nameEn}"/>"></label>
<label>descriptionAr <input type="text" name="descriptionAr" value="<c:out value="${item.descriptionAr}"/>"></label>
<label>descriptionEn <input type="text" name="descriptionEn" value="<c:out value="${item.descriptionEn}"/>"></label>
<label>price <input type="number" step="any" name="price" value="<c:out value="${item.price}"/>"></label>
<label>imagePath <input type="text" name="imagePath" value="<c:out value="${item.imagePath}"/>"></label>
<label>categoryId <input type="number" name="categoryId" value="<c:out value="${item.categoryId}"/>"></label>
<button>Save</button>
</form>
</body></html>
