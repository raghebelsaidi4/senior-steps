<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html dir="rtl" lang="ar">
<head><meta charset="UTF-8"><title>AdminUser</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">الرئيسية</a>
<h1>AdminUser</h1>
<p class="error"><c:out value="${error}"/></p>
<form method="post" action="admins">
<input type="hidden" name="csrf" value="${csrf}">
<input type="hidden" name="action" value="save">
<input type="hidden" name="id" value="${item.id}">
<label>username <input type="text" name="username" value="<c:out value="${item.username}"/>"></label>
<label>password <input type="password" name="password" autocomplete="new-password"></label>
<label>active <select name="active"><option value="true">نعم</option><option value="false" ${item.active == false ? "selected" : ""}>لا</option></select></label>
<button>حفظ</button>
</form>
</body></html>
