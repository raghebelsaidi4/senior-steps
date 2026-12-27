<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html dir="rtl" lang="ar">
<head><meta charset="UTF-8"><title>Branch</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">الرئيسية</a>
<h1>Branch</h1>
<p class="error"><c:out value="${error}"/></p>
<form method="post" action="branches">
<input type="hidden" name="providerId" value="<c:out value="${param.providerId}"/>"><input type="hidden" name="csrf" value="${csrf}">
<input type="hidden" name="action" value="save">
<input type="hidden" name="id" value="${item.id}">
<label>nameAr <input type="text" name="nameAr" value="<c:out value="${item.nameAr}"/>"></label>
<label>nameEn <input type="text" name="nameEn" value="<c:out value="${item.nameEn}"/>"></label>
<label>phone <input type="text" name="phone" value="<c:out value="${item.phone}"/>"></label>
<label>lat <input type="number" step="any" name="lat" value="<c:out value="${item.lat}"/>"></label>
<label>lng <input type="number" step="any" name="lng" value="<c:out value="${item.lng}"/>"></label>
<label>openAt <input type="time" name="openAt" value="<c:out value="${item.openAt}"/>"></label>
<label>closeAt <input type="time" name="closeAt" value="<c:out value="${item.closeAt}"/>"></label>
<label>areaId <input type="number" name="areaId" value="<c:out value="${item.areaId}"/>"></label>
<button>حفظ</button>
</form>
</body></html>
