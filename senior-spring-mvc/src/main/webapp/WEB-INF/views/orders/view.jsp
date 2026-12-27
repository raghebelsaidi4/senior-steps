<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html dir="ltr" lang="en">
<head><meta charset="UTF-8"><title>Order</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">Home</a>
<h1>Order details</h1>
<p class="error"><c:out value="${error}"/></p>
<p>#${order.id} | ${order.status} | Delivery ${order.deliveryFees} | Total ${order.grandTotal}</p>
<table><tr><th>Product</th><th>Quantity</th><th>Price</th><th>Subtotal</th></tr>
<c:forEach var="i" items="${order.items}">
<tr><td><c:out value="${i.productName}"/></td><td>${i.quantity}</td><td>${i.price}</td><td>${i.subtotal}</td></tr>
</c:forEach></table>
<form method="post" action="orders"><input type="hidden" name="consumerId" value="<c:out value="${requestScope.consumerId}"/>"><input type="hidden" name="providerId" value="<c:out value="${requestScope.providerId}"/>"><input type="hidden" name="branchId" value="<c:out value="${requestScope.branchId}"/>"><input type="hidden" name="csrf" value="${csrf}"><input type="hidden" name="id" value="${order.id}">
<c:if test="${not empty requestScope.consumerId}"><button name="action" value="cancel">Cancel order</button></c:if>
<c:if test="${not empty requestScope.providerId}">
<select name="status"><c:forTokens var="s" items="CONFIRMED,PREPARING,OUT_FOR_DELIVERY,DELIVERED,CANCELLED" delims=","><option>${s}</option></c:forTokens></select>
<button name="action" value="status">تغيير Status</button></c:if>
</form>
</body></html>
