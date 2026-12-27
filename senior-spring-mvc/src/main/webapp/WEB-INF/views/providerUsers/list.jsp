<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html dir="ltr" lang="en">
<head><meta charset="UTF-8"><title>ProviderUser</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">Home</a>
<h1>ProviderUser</h1>
<p class="error"><c:out value="${error}"/></p>
<a href="providerUsers?action=new&providerId=<c:out value="${requestScope.providerId}"/>">+ Add</a>
<table>
<tr><th>ID</th><th>username</th><th>branchId</th><th>active</th><th>Actions</th></tr>
<c:forEach var="x" items="${items}">
<tr><td>${x.id}</td><td><c:out value="${x.username}"/></td><td><c:out value="${x.branchId}"/></td><td><c:out value="${x.active}"/></td>
<td><a href="providerUsers?action=edit&id=${x.id}&providerId=<c:out value="${requestScope.providerId}"/>">Edit</a> <form method="post" action="providerUsers" class="inline" onsubmit="return confirm('Are you sure?')"><input type="hidden" name="providerId" value="<c:out value="${requestScope.providerId}"/>"><input type="hidden" name="csrf" value="${csrf}"><input type="hidden" name="action" value="delete"><input type="hidden" name="id" value="${x.id}"><button>Delete</button></form></td></tr>
</c:forEach>
</table>
</body></html>
