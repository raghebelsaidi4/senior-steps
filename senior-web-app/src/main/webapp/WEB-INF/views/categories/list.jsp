<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html dir="rtl" lang="ar">
<head><meta charset="UTF-8"><title>Category</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">الرئيسية</a>
<h1>Category</h1>
<p class="error"><c:out value="${error}"/></p>
<a href="categories?action=new&providerId=<c:out value="${param.providerId}"/>">+ إضافة</a>
<table>
<tr><th>ID</th><th>nameAr</th><th>nameEn</th><th>descriptionAr</th><th>descriptionEn</th><th>إجراءات</th></tr>
<c:forEach var="x" items="${items}">
<tr><td>${x.id}</td><td><c:out value="${x.nameAr}"/></td><td><c:out value="${x.nameEn}"/></td><td><c:out value="${x.descriptionAr}"/></td><td><c:out value="${x.descriptionEn}"/></td>
<td><a href="categories?action=edit&id=${x.id}&providerId=<c:out value="${param.providerId}"/>">تعديل</a> <form method="post" action="categories" class="inline" onsubmit="return confirm('متأكد؟')"><input type="hidden" name="providerId" value="<c:out value="${param.providerId}"/>"><input type="hidden" name="csrf" value="${csrf}"><input type="hidden" name="action" value="delete"><input type="hidden" name="id" value="${x.id}"><button>حذف</button></form></td></tr>
</c:forEach>
</table>
</body></html>
