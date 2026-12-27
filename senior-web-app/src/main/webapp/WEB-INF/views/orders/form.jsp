<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html dir="rtl" lang="ar">
<head><meta charset="UTF-8"><title>New order</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">الرئيسية</a>
<h1>طلب جديد</h1>
<p class="error"><c:out value="${error}"/></p>
<form method="post" action="orders">
<input type="hidden" name="consumerId" value="<c:out value="${param.consumerId}"/>"><input type="hidden" name="providerId" value="<c:out value="${param.providerId}"/>"><input type="hidden" name="csrf" value="${csrf}"><input type="hidden" name="action" value="create">
<label>branchId <input type="number" name="branchId" required></label>
<label>areaId <input type="number" name="areaId" required></label>
<label>consumerAddressId <input type="number" name="consumerAddressId" required></label>
<c:forEach begin="1" end="5">
<label>productId <input type="number" name="productId"> quantity <input type="number" name="quantity" value="1" min="1"></label>
</c:forEach>
<button>تأكيد الطلب</button>
</form>
</body></html>
