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
<a href="consumers?action=new">+ إضافة</a>
<table>
<tr><th>ID</th><th>fullname</th><th>email</th><th>phone</th><th>gender</th><th>إجراءات</th></tr>
<c:forEach var="x" items="${items}">
<tr><td>${x.id}</td><td><c:out value="${x.fullname}"/></td><td><c:out value="${x.email}"/></td><td><c:out value="${x.phone}"/></td><td><c:out value="${x.gender}"/></td>
<td><a href="consumers?action=edit&id=${x.id}">تعديل</a> </td></tr>
</c:forEach>
</table>
</body></html>
