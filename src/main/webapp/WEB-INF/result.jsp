<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<c:url value="/app" var="homeUrl" />
<html>

<head>
  <title>Result</title>
  <meta charset="UTF-8">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/styles/css/main.css">
  <script src="https://code.jquery.com/jquery-3.7.1.slim.min.js"
    integrity="sha256-kmHvs0B+OpCW5GVHUNjv9rOmY0IvSIRcf7zGUDTDQM8=" crossorigin="anonymous"></script>
  <script src="${pageContext.request.contextPath}/resources/js/app.js"></script>
</head>

<body>
  <%@ include file="/WEB-INF/fragments/main-header.jspf" %>
    <div id="log-table-container">
      <c:choose>
        <c:when test="${not empty requestScope.error}">
          <div> 
            <b>Error</b> : ${requestScope.error}
          </div>
        </c:when>
        <c:otherwise>
          <h1>HIT REULTS</h1>
          <table class="log-table">
            <tr class="log-tr">
              <th class="log-td">X</th>
              <th class="log-td">Y</th>
              <th class="log-td">R</th>
              <th class="log-td">HIT</th>
              <th class="log-td">Execution</th>
              <th class="log-td">Timestamp</th>
            </tr>
            <tr class="log-tr">
              <td class="log-td">${log.x()}</td>
              <td class="log-td">${log.y()}</td>
              <td class="log-td">${log.r()}</td>
              <td class="log-td">${log.hit()}</td>
              <td class="log-td">${log.execTime()}</td>
              <td class="log-td">${log.timestamp()}</td>
            </tr>
          </table>
        </c:otherwise>
      </c:choose>
    </div>

    <a class="main-button" href="${pageScope.homeUrl}">Go to home page</a>
</body>

</html>