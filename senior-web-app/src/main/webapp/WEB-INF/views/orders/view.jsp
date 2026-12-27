<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html dir="rtl" lang="ar">
<head><meta charset="UTF-8"><title>Order</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">الرئيسية</a>
<h1>تفاصيل الطلب</h1>
<p class="error"><c:out value="${error}"/></p>
<p>#${order.id} | ${order.status} | التوصيل ${order.deliveryFees} | الإجمالي ${order.grandTotal}</p>
<table><tr><th>المنتج</th><th>الكمية</th><th>السعر</th><th>المجموع</th></tr>
<c:forEach var="i" items="${order.items}">
<tr><td><c:out value="${i.productName}"/></td><td>${i.quantity}</td><td>${i.price}</td><td>${i.subtotal}</td></tr>
</c:forEach></table>
<form method="post" action="orders"><input type="hidden" name="consumerId" value="<c:out value="${param.consumerId}"/>"><input type="hidden" name="providerId" value="<c:out value="${param.providerId}"/>"><input type="hidden" name="branchId" value="<c:out value="${param.branchId}"/>"><input type="hidden" name="csrf" value="${csrf}"><input type="hidden" name="id" value="${order.id}">
<c:if test="${not empty param.consumerId}"><button name="action" value="cancel">إلغاء الطلب</button></c:if>
<c:if test="${not empty param.providerId}">
<select name="status"><c:forTokens var="s" items="CONFIRMED,PREPARING,OUT_FOR_DELIVERY,DELIVERED,CANCELLED" delims=","><option>${s}</option></c:forTokens></select>
<button name="action" value="status">تغيير الحالة</button></c:if>
</form>
</body></html>
