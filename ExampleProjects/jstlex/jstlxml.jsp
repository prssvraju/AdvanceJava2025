<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/xml" prefix="x" %>
<htm>
    <body>
        <h1>JSTL XML Example</h1>
        <c:import url="books.xml" var="xmlData"/>
        <x:parse xml="${xmlData}" var="parsedXml"/>
        <x:forEach select="$parsedXml/library/book/title" var="elem">
            <p>Element Value: <x:out select="$elem"/></p>
        </x:forEach>

</htm>