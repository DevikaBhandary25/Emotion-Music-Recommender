<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<link rel="stylesheet" href="style.css">

<div class="container">
    <h1>🎵 Emotion Music Recommender</h1>
    <h2>How are you feeling today?</h2>

    <form action="detectMood" method="post">
        <input type="text" name="emotion" placeholder="I feel happy / sad / stressed..." required>
        <br>
        <button type="submit">Get Playlist 🎧</button>
    </form>
</div>
