<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html dir="ltr" lang="en">
<head><meta charset="UTF-8"><title>Branch</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">Home</a>
<h1>Branch</h1>
<p class="error"><c:out value="${error}"/></p>
<a href="branches?action=new&providerId=<c:out value="${requestScope.providerId}"/>">+ Add</a>
<table>
<tr><th>ID</th><th>nameAr</th><th>nameEn</th><th>phone</th><th>lat</th><th>lng</th><th>openAt</th><th>closeAt</th><th>areaId</th><th>Actions</th></tr>
<c:forEach var="x" items="${items}">
<tr><td>${x.id}</td><td><c:out value="${x.nameAr}"/></td><td><c:out value="${x.nameEn}"/></td><td><c:out value="${x.phone}"/></td><td><c:out value="${x.lat}"/></td><td><c:out value="${x.lng}"/></td><td><c:out value="${x.openAt}"/></td><td><c:out value="${x.closeAt}"/></td><td><c:out value="${x.areaId}"/></td>
<td><a href="branches?action=edit&id=${x.id}&providerId=<c:out value="${requestScope.providerId}"/>">Edit</a> <form method="post" action="branches" class="inline" onsubmit="return confirm('Are you sure?')"><input type="hidden" name="providerId" value="<c:out value="${requestScope.providerId}"/>"><input type="hidden" name="csrf" value="${csrf}"><input type="hidden" name="action" value="delete"><input type="hidden" name="id" value="${x.id}"><button>Delete</button></form></td></tr>
</c:forEach>
</table>
</body></html>
