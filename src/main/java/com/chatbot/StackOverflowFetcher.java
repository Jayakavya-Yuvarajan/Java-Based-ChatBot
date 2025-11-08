package com.chatbot;

import java.io.*;
import java.net.*;
import java.net.URLEncoder;
import com.google.gson.*;
import org.jsoup.Jsoup;            // optional: to convert HTML to plain text

public class StackOverflowFetcher {

    private static final String BASE = "https://api.stackexchange.com/2.3";
    private static final String SITE = "stackoverflow";
    // Optional: register an api key to increase quota and append "&key=YOUR_KEY" to requests
    private static final String API_KEY = ""; // set if you registered an app

    private static JsonObject httpGetJson(String urlStr) throws IOException {
        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Accept","application/json");
        int code = conn.getResponseCode();
        InputStream is = (code >= 200 && code < 400) ? conn.getInputStream() : conn.getErrorStream();
        try (BufferedReader in = new BufferedReader(new InputStreamReader(is))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) sb.append(line);
            return JsonParser.parseString(sb.toString()).getAsJsonObject();
        }
    }

    // 1) Search for questions matching the user's text (title)
    public static JsonArray searchQuestionsByTitle(String title, int pageSize) throws Exception {
        String enc = URLEncoder.encode(title, "UTF-8");
        String url = BASE + "/search/advanced?title=" + enc + "&site=" + SITE + "&pagesize=" + pageSize;
        if (!API_KEY.isBlank()) url += "&key=" + API_KEY;
        JsonObject resp = httpGetJson(url);
        // handle backoff/quota if present
        if (resp.has("backoff")) {
            int backoffSec = resp.get("backoff").getAsInt();
            System.err.println("API requested backoff: " + backoffSec + "s");
            // optionally: Thread.sleep(backoffSec * 1000L);
        }
        return resp.has("items") ? resp.getAsJsonArray("items") : new JsonArray();
    }

    // 2) Fetch answers (with body) for a specific question id
    public static JsonArray fetchAnswersForQuestion(int questionId) throws Exception {
        String url = BASE + "/questions/" + questionId + "/answers?order=desc&sort=votes&site=" + SITE + "&filter=withbody";
        if (!API_KEY.isBlank()) url += "&key=" + API_KEY;
        JsonObject resp = httpGetJson(url);
        if (resp.has("backoff")) {
            int backoffSec = resp.get("backoff").getAsInt();
            System.err.println("API requested backoff: " + backoffSec + "s");
            // optionally: Thread.sleep(backoffSec * 1000L);
        }
        return resp.has("items") ? resp.getAsJsonArray("items") : new JsonArray();
    }

    // 3) Pick best answer: accept > highest score
    public static JsonObject pickBestAnswer(JsonArray answers) {
        JsonObject best = null;
        int bestScore = Integer.MIN_VALUE;
        // first prefer accepted answer
        for (JsonElement e : answers) {
            JsonObject a = e.getAsJsonObject();
            if (a.has("is_accepted") && a.get("is_accepted").getAsBoolean()) {
                return a; // best possible
            }
            int score = a.has("score") ? a.get("score").getAsInt() : 0;
            if (score > bestScore) {
                bestScore = score;
                best = a;
            }
        }
        return best;
    }

    // 4) Example: full flow that returns plain text answer (fallbacks included)
    public static String findAnswerTextForQuery(String userQuery) throws Exception {
        JsonArray qs = searchQuestionsByTitle(userQuery, 5);
        if (qs.size() == 0) return null;
        // naive: pick first match (you can pick best match using similarity or iterate until you find good answer)
        JsonObject q = qs.get(0).getAsJsonObject();
        int qid = q.get("question_id").getAsInt();
        JsonArray answers = fetchAnswersForQuestion(qid);
        JsonObject best = pickBestAnswer(answers);
        if (best == null) return null;
        String bodyHtml = best.has("body") ? best.get("body").getAsString() : "";
        // convert HTML to plain text (optional): requires Jsoup
        String plain = Jsoup.parse(bodyHtml).text();
        return plain;
    }
}
