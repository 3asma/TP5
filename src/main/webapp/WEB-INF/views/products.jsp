<html>
<body>
<h2>Liste des produits</h2>
<ul>
  <c:forEach var="p" items="${products}">
    <li>${p.name} (${p.category.name}) - ${p.price}</li>
  </c:forEach>
</ul>
</body>
</html>
