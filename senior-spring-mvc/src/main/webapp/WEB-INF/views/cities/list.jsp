<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html dir="ltr" lang="en">
<head><meta charset="UTF-8"><title>City</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">Home</a>
<h1>City</h1>
<p class="error"><c:out value="${error}"/></p>
<a href="cities?action=new">+ Add</a>
<table>
<tr><th>ID</th><th>nameAr</th><th>nameEn</th><th>Actions</th></tr>
<c:forEach var="x" items="${items}">
<tr><td>${x.id}</td><td><c:out value="${x.nameAr}"/></td><td><c:out value="${x.nameEn}"/></td>
<td><a href="cities?action=edit&id=${x.id}">Edit</a> <form method="post" action="cities" class="inline" onsubmit="return confirm('Are you sure?')"><input type="hidden" name="csrf" value="${csrf}"><input type="hidden" name="action" value="delete"><input type="hidden" name="id" value="${x.id}"><button>Delete</button></form></td></tr>
</c:forEach>
</table>
</body></html>
