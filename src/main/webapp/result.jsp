<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Emotion Result</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>

<div class="container">

    <!-- MOOD TITLE -->
    <h1>Your mood is: <%= request.getAttribute("mood") %></h1>

    <!-- PLAYLIST BOX -->
    <div class="section-box">
        <h3>🎶 Recommended Playlist</h3>
        <p>
            <%= request.getAttribute("playlist") %>
        </p>
    </div>

    <!-- HISTORY BOX -->
    <div class="section-box">
        <h3>🕒 Mood History</h3>
        <ul>
            <%
                java.util.List<String> history =
                        (java.util.List<String>) request.getAttribute("history");

                if (history != null) {
                    for (String h : history) {
            %>
                        <li><%= h %></li>
            <%
                    }
                }
            %>
        </ul>
    </div>

    <a href="index.jsp">
        <button>⬅ Go Back</button>
    </a>

</div>

</body>
</html>
