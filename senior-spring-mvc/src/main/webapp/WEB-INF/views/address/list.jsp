<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html dir="ltr" lang="en">
<head><meta charset="UTF-8"><title>Address</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">Home</a>
<h1>Address</h1>
<p class="error"><c:out value="${error}"/></p>
<a href="addresses?action=new&consumerId=<c:out value="${requestScope.consumerId}"/>">+ Add</a>
<table>
<tr><th>ID</th><th>label</th><th>street</th><th>building</th><th>flat</th><th>floor</th><th>landmark</th><th>lat</th><th>lng</th><th>cityId</th><th>active</th><th>Actions</th></tr>
<c:forEach var="x" items="${items}">
<tr><td>${x.id}</td><td><c:out value="${x.label}"/></td><td><c:out value="${x.street}"/></td><td><c:out value="${x.building}"/></td><td><c:out value="${x.flat}"/></td><td><c:out value="${x.floor}"/></td><td><c:out value="${x.landmark}"/></td><td><c:out value="${x.lat}"/></td><td><c:out value="${x.lng}"/></td><td><c:out value="${x.cityId}"/></td><td><c:out value="${x.active}"/></td>
<td><a href="addresses?action=edit&id=${x.id}&consumerId=<c:out value="${requestScope.consumerId}"/>">Edit</a> <form method="post" action="addresses" class="inline" onsubmit="return confirm('Are you sure?')"><input type="hidden" name="consumerId" value="<c:out value="${requestScope.consumerId}"/>"><input type="hidden" name="csrf" value="${csrf}"><input type="hidden" name="action" value="delete"><input type="hidden" name="id" value="${x.id}"><button>Delete</button></form></td></tr>
</c:forEach>
</table>
</body></html>
