<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html dir="rtl" lang="ar">
<head><meta charset="UTF-8"><title>Consumer</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">الرئيسية</a>
<h1>Consumer</h1>
<p class="error"><c:out value="${error}"/></p>
<form method="post" action="consumers">
<input type="hidden" name="csrf" value="${csrf}">
<input type="hidden" name="action" value="save">
<input type="hidden" name="id" value="${item.id}">
<label>fullname <input type="text" name="fullname" value="<c:out value="${item.fullname}"/>"></label>
<label>email <input type="email" name="email" value="<c:out value="${item.email}"/>"></label>
<label>phone <input type="text" name="phone" value="<c:out value="${item.phone}"/>"></label>
<label>password <input type="password" name="password" autocomplete="new-password"></label>
<label>gender <input type="text" name="gender" value="<c:out value="${item.gender}"/>"></label>
<button>حفظ</button>
</form>
</body></html>
