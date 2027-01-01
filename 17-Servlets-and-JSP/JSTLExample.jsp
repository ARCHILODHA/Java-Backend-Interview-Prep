<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<html>
<body>

    <h2>JSTL Example</h2>

    <c:set var="name" value="Rahul" />

    <h3>Hello ${name}</h3>

    <c:if test="${name == 'Rahul'}">
        <p>Welcome Rahul!</p>
    </c:if>

</body>
</html>
