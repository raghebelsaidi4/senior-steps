<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html dir="rtl" lang="ar">
<head><meta charset="UTF-8"><title>DeliveryArea</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">الرئيسية</a>
<h1>DeliveryArea</h1>
<p class="error"><c:out value="${error}"/></p>
<form method="post" action="deliveryAreas">
<input type="hidden" name="providerId" value="<c:out value="${param.providerId}"/>"><input type="hidden" name="csrf" value="${csrf}">
<input type="hidden" name="action" value="save">
<input type="hidden" name="id" value="${item.id}">
<label>branchId <input type="number" name="branchId" value="<c:out value="${item.branchId}"/>"></label>
<label>areaId <input type="number" name="areaId" value="<c:out value="${item.areaId}"/>"></label>
<label>deliveryFees <input type="number" step="any" name="deliveryFees" value="<c:out value="${item.deliveryFees}"/>"></label>
<label>deliverInMinutes <input type="number" name="deliverInMinutes" value="<c:out value="${item.deliverInMinutes}"/>"></label>
<button>حفظ</button>
</form>
</body></html>
