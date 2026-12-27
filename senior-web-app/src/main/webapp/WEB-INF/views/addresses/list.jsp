<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html dir="rtl" lang="ar">
<head><meta charset="UTF-8"><title>Address</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">الرئيسية</a>
<h1>Address</h1>
<p class="error"><c:out value="${error}"/></p>
<a href="addresses?action=new&consumerId=<c:out value="${param.consumerId}"/>">+ إضافة</a>
<table>
<tr><th>ID</th><th>label</th><th>street</th><th>building</th><th>flat</th><th>floor</th><th>landmark</th><th>lat</th><th>lng</th><th>cityId</th><th>active</th><th>إجراءات</th></tr>
<c:forEach var="x" items="${items}">
<tr><td>${x.id}</td><td><c:out value="${x.label}"/></td><td><c:out value="${x.street}"/></td><td><c:out value="${x.building}"/></td><td><c:out value="${x.flat}"/></td><td><c:out value="${x.floor}"/></td><td><c:out value="${x.landmark}"/></td><td><c:out value="${x.lat}"/></td><td><c:out value="${x.lng}"/></td><td><c:out value="${x.cityId}"/></td><td><c:out value="${x.active}"/></td>
<td><a href="addresses?action=edit&id=${x.id}&consumerId=<c:out value="${param.consumerId}"/>">تعديل</a> <form method="post" action="addresses" class="inline" onsubmit="return confirm('متأكد؟')"><input type="hidden" name="consumerId" value="<c:out value="${param.consumerId}"/>"><input type="hidden" name="csrf" value="${csrf}"><input type="hidden" name="action" value="delete"><input type="hidden" name="id" value="${x.id}"><button>حذف</button></form></td></tr>
</c:forEach>
</table>
</body></html>
