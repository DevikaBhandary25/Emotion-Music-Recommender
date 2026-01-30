package com.emotion;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class EmotionServlet extends HttpServlet {

    private static List<String> moodHistory = new ArrayList<>();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String text = request.getParameter("emotion").toLowerCase().trim();

        String mood = "neutral";
        String playlist = "";

        /* NEGATIVE moods FIRST */
        if (text.contains("unhappy") || text.contains("sad") || text.contains("depressed")) {
            mood = "sad";
        }
        else if (text.contains("angry") || text.contains("mad") || text.contains("furious")) {
            mood = "angry";
        }
        else if (text.contains("stress") || text.contains("tired") || text.contains("anxious")) {
            mood = "stressed";
        }

        /* POSITIVE moods AFTER */
        else if (text.contains("happy") || text.contains("joy") || text.contains("glad")) {
            mood = "happy";
        }
        else if (text.contains("excited") || text.contains("energetic")) {
            mood = "excited";
        }
        else if (text.contains("love") || text.contains("romantic")) {
            mood = "love";
        }

        /* PLAYLIST SELECTION */
        switch (mood) {

            case "happy":
                playlist = "1. Happy - Pharrell Williams<br>2. Cheerleader - OMI<br>3. Dynamite - BTS";
                break;

            case "sad":
                playlist = "1. Fix You - Coldplay<br>2. Someone Like You - Adele<br>3. Let Her Go - Passenger";
                break;

            case "angry":
                playlist = "1. Believer - Imagine Dragons<br>2. Numb - Linkin Park<br>3. Lose Yourself - Eminem";
                break;

            case "stressed":
                playlist = "1. Weightless - Marconi Union<br>2. Ocean Eyes - Billie Eilish<br>3. Let It Be - Beatles";
                break;

            case "excited":
                playlist = "1. Uptown Funk - Bruno Mars<br>2. Can't Stop the Feeling - JT<br>3. Titanium - David Guetta";
                break;

            case "love":
                playlist = "1. Perfect - Ed Sheeran<br>2. Love Story - Taylor Swift<br>3. All of Me - John Legend";
                break;

            default:
                playlist = "No specific mood detected. Try expressing how you feel!";
        }

        request.setAttribute("mood", mood);
        moodHistory.add(mood);
        request.setAttribute("history", moodHistory);
        request.setAttribute("playlist", playlist);

        RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
        rd.forward(request, response);
    }
}
