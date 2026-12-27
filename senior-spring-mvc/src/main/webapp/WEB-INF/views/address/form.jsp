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
<form method="post" action="addresses">
<input type="hidden" name="consumerId" value="<c:out value="${requestScope.consumerId}"/>"><input type="hidden" name="csrf" value="${csrf}">
<input type="hidden" name="action" value="save">
<input type="hidden" name="id" value="${item.id}">
<label>label <input type="text" name="label" value="<c:out value="${item.label}"/>"></label>
<label>street <input type="text" name="street" value="<c:out value="${item.street}"/>"></label>
<label>building <input type="text" name="building" value="<c:out value="${item.building}"/>"></label>
<label>flat <input type="text" name="flat" value="<c:out value="${item.flat}"/>"></label>
<label>floor <input type="text" name="floor" value="<c:out value="${item.floor}"/>"></label>
<label>landmark <input type="text" name="landmark" value="<c:out value="${item.landmark}"/>"></label>
<label>lat <input type="number" step="any" name="lat" value="<c:out value="${item.lat}"/>"></label>
<label>lng <input type="number" step="any" name="lng" value="<c:out value="${item.lng}"/>"></label>
<label>cityId <input type="number" name="cityId" value="<c:out value="${item.cityId}"/>"></label>
<label>active <select name="active"><option value="true">Yes</option><option value="false" ${item.active == false ? "selected" : ""}>No</option></select></label>
<button>Save</button>
</form>
</body></html>
