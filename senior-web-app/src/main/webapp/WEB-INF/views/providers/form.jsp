<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html dir="rtl" lang="ar">
<head><meta charset="UTF-8"><title>Provider</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">الرئيسية</a>
<h1>Provider</h1>
<p class="error"><c:out value="${error}"/></p>
<form method="post" action="providers">
<input type="hidden" name="csrf" value="${csrf}">
<input type="hidden" name="action" value="save">
<input type="hidden" name="id" value="${item.id}">
<label>nameAr <input type="text" name="nameAr" value="<c:out value="${item.nameAr}"/>"></label>
<label>nameEn <input type="text" name="nameEn" value="<c:out value="${item.nameEn}"/>"></label>
<label>hotline <input type="text" name="hotline" value="<c:out value="${item.hotline}"/>"></label>
<label>logoPathAr <input type="text" name="logoPathAr" value="<c:out value="${item.logoPathAr}"/>"></label>
<label>logoPathEn <input type="text" name="logoPathEn" value="<c:out value="${item.logoPathEn}"/>"></label>
<button>حفظ</button>
</form>
</body></html>
