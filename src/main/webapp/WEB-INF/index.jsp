<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>

<head>
  <title>WEB 2</title>
  <meta charset="UTF-8">
  <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/styles/css/main.css">
  <script src="https://unpkg.com/konva@9/konva.min.js"></script>
  <script src="https://code.jquery.com/jquery-3.7.1.slim.min.js"
    integrity="sha256-kmHvs0B+OpCW5GVHUNjv9rOmY0IvSIRcf7zGUDTDQM8=" crossorigin="anonymous"></script>
  <script src="${pageContext.request.contextPath}/resources/js/app.js" type="module"></script>
</head>

<body>
  <%@ include file="/WEB-INF/fragments/main-header.jspf" %>
  <div class="map">
    <div class="controls">
      <form action="${pageContext.request.contextPath}/api" method="POST">
        <%@ include file="/WEB-INF/fragments/controls/r.jspf" %>
        <%@ include file="/WEB-INF/fragments/controls/x.jspf" %>
        <%@ include file="/WEB-INF/fragments/controls/y.jspf" %>
        <%@ include file="/WEB-INF/fragments/submit-btn.jspf" %>
      </form>
    </div>
    <div id="canvas-container"></div>
  </div>
  <div id="log-table-container">
    <%@ include file="/WEB-INF/fragments/hit-log.jspf" %>
  </div>
</body>

</html>