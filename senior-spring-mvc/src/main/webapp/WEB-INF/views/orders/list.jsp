<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html dir="ltr" lang="en">
<head><meta charset="UTF-8"><title>Orders</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">Home</a>
<h1>Orders</h1>
<p class="error"><c:out value="${error}"/></p>
<c:if test="${not empty requestScope.consumerId}"><a href="orders?action=new&consumerId=<c:out value="${requestScope.consumerId}"/>">+ New order</a></c:if>
<table>
<tr><th>ID</th><th>Date</th><th>Status</th><th>Total</th><th></th></tr>
<c:forEach var="x" items="${items}">
<tr><td>${x.id}</td><td>${x.orderAt}</td><td>${x.status}</td><td>${x.grandTotal}</td>
<td><a href="orders?action=view&id=${x.id}&consumerId=<c:out value="${requestScope.consumerId}"/>&providerId=<c:out value="${requestScope.providerId}"/>&branchId=<c:out value="${requestScope.branchId}"/>">Details</a></td></tr>
</c:forEach>
</table>
</body></html>
