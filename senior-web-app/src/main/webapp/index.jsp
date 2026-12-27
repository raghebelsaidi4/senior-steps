<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html dir="rtl" lang="ar">
<head><meta charset="UTF-8"><title>Senior</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css"></head>
<body>
<a href="${pageContext.request.contextPath}/">Home</a>
<h1>Dashbord</h1>
<ul>
<li><a href="cities">City</a></li>
<li><a href="areas">Area</a></li>
<li><a href="providers">Provider</a></li>
<li><a href="consumers">Consumer</a></li>
<li><a href="admins">AdminUser</a></li>
<li><a href="orders">Orders</a></li>
<li><form action="branches">Branch: providerId <input type="number" name="providerId" required><button>f</button></form></li>
<li><form action="deliveryAreas">DeliveryArea: providerId <input type="number" name="providerId" required><button>view</button></form></li>
<li><form action="categories">Category: providerId <input type="number" name="providerId" required><button>view</button></form></li>
<li><form action="products">Product: providerId <input type="number" name="providerId" required><button>view</button></form></li>
<li><form action="addresses">Address: consumerId <input type="number" name="consumerId" required><button>view</button></form></li>
<li><form action="providerUsers">ProviderUser: providerId <input type="number" name="providerId" required><button>view</button></form></li>
<li><form action="orders">consumer orders: consumerId <input type="number" name="consumerId" required><button>view</button></form></li>
<li><form action="orders">branch orders: providerId <input type="number" name="providerId" required> branchId <input type="number" name="branchId" required><button>view</button></form></li>
</ul>
</body></html>
