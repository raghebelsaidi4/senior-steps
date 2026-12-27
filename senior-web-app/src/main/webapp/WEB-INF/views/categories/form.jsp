<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html dir="rtl" lang="ar">
<head><meta charset="UTF-8"><title>Category</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">الرئيسية</a>
<h1>Category</h1>
<p class="error"><c:out value="${error}"/></p>
<form method="post" action="categories">
<input type="hidden" name="providerId" value="<c:out value="${param.providerId}"/>"><input type="hidden" name="csrf" value="${csrf}">
<input type="hidden" name="action" value="save">
<input type="hidden" name="id" value="${item.id}">
<label>nameAr <input type="text" name="nameAr" value="<c:out value="${item.nameAr}"/>"></label>
<label>nameEn <input type="text" name="nameEn" value="<c:out value="${item.nameEn}"/>"></label>
<label>descriptionAr <input type="text" name="descriptionAr" value="<c:out value="${item.descriptionAr}"/>"></label>
<label>descriptionEn <input type="text" name="descriptionEn" value="<c:out value="${item.descriptionEn}"/>"></label>
<button>حفظ</button>
</form>
</body></html>
