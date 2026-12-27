<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html dir="rtl" lang="ar">
<head><meta charset="UTF-8"><title>Orders</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">الرئيسية</a>
<h1>الطلبات</h1>
<p class="error"><c:out value="${error}"/></p>
<c:if test="${not empty param.consumerId}"><a href="orders?action=new&consumerId=<c:out value="${param.consumerId}"/>">+ طلب جديد</a></c:if>
<table>
<tr><th>ID</th><th>التاريخ</th><th>الحالة</th><th>الإجمالي</th><th></th></tr>
<c:forEach var="x" items="${items}">
<tr><td>${x.id}</td><td>${x.orderAt}</td><td>${x.status}</td><td>${x.grandTotal}</td>
<td><a href="orders?action=view&id=${x.id}&consumerId=<c:out value="${param.consumerId}"/>&providerId=<c:out value="${param.providerId}"/>&branchId=<c:out value="${param.branchId}"/>">تفاصيل</a></td></tr>
</c:forEach>
</table>
</body></html>
