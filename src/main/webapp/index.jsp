<%@ page import="java.util.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Chatter Stack</title>
    <style>
        /* Same styles as you provided earlier */
        /* ... [Paste all your CSS styles here] ... */
        
        body {
            font-family: 'Segoe UI', Arial, sans-serif;
            background: url('background2.jpg') no-repeat center center fixed;
            background-size: cover;
            margin: 0;
            padding: 0;
        }
        .overlay {
            background-color: rgba(255,255,255,0.82);
            min-height: 100vh;
            padding: 40px 0;
            display: flex;
            justify-content: center;
            align-items: flex-start;
        }
        .chat-container {
            width: 1000px;
            background: linear-gradient(120deg, #fff 65%, #dff6ff 100%);
            border-radius: 14px;
            box-shadow: 0 5px 18px #b6c7ed80;
            display: flex;
            flex-direction: column;
            max-height: 108vh;
            overflow: hidden;
        }
        .chat-header {
            background: #6c63ff;
            color: #fff;
            padding: 17px 0;
            border-radius: 14px 14px 0 0;
            text-align: center;
            font-size: 1.6em;
            font-weight: 500;
            letter-spacing: 1.5px;
            user-select: none;
            box-shadow: 0px 2px 12px #8078ca44;
        }
        .messages {
            padding: 15px;
            flex: 1 1 auto;
            overflow-y: auto;
            min-height: 220px;
            background: transparent;
        }
        .timestamp {
            font-size: 0.87em;
            color: #888;
            margin-left: 6px;
        }
        .user, .bot {
            margin: 12px 0;
            display: flex;
            align-items: flex-end;
            gap: 10px;
        }
        .user {
            justify-content: flex-end;
        }
        .bot {
            justify-content: flex-start;
        }
        .avatar {
            width: 39px; height: 39px;
            display: flex;
            align-items: center;
            justify-content: center;
        }
        .avatar img {
            width: 36px;
            height: 36px;
            border-radius: 50%;
            object-fit: cover;
            border: 2px solid #fff;
            box-shadow: 0 0 11px #b6c7ed77;
            background: #e5eaff;
        }
        .bubble {
            padding: 12px 20px;
            border-radius: 22px;
            max-width: 68%;
            word-wrap: break-word;
            box-shadow: 0 2px 8px #ccd6f650;
            font-size: 1.03em;
        }
        .user .bubble {
            background: #e1eafd;
            color: #333;
            margin-right: 12px;
        }
        .bot .bubble {
            background: #6c63ff;
            color: #fff;
            margin-left: 12px;
        }
        .input-row {
            display: flex;
            border-top: 1px solid #eee;
            padding: 12px 16px;
            box-sizing: border-box;
            background: #f5f7ff;
        }
        .input-row input[type="text"] {
            flex: 1;
            border: none;
            padding: 16px;
            border-radius: 0 0 0 10px;
            font-size: 1em;
            outline: none;
            box-shadow: inset 0 1px 4px #ccd6f6cc;
        }
        .input-row input[type="submit"] {
            background: #6c63ff;
            color: #fff;
            border: none;
            padding: 0 33px;
            border-radius: 0 0 10px 0;
            font-size: 1em;
            font-weight: 600;
            cursor: pointer;
            transition: background-color 0.3s;
            box-shadow: 0 2px 5px #b6c7ed44;
        }
        .input-row input[type="submit"]:hover {
            background: #5751d6;
        }
        #exportBtn {
            background: #4a77cf;
            color: white;
            border: none;
            border-radius: 6px;
            padding: 8px 19px;
            margin: 13px 0 0 0;
            cursor: pointer;
            font-size: 1em;
            font-weight: 500;
            letter-spacing: 0.5px;
            align-self: flex-end;
            box-shadow: 0 1px 6px #ccd6f655;
        }
        #exportBtn:hover {
            background: #8ecae6;
            color: #333;
        }
    </style>
</head>
<body>
<div class="overlay">
    <div class="chat-container">
        <div class="chat-header">Chatter Stack</div>
        <div class="messages" id="chatMessages">
            <%
            List<String[]> chatHistory = (List<String[]>) session.getAttribute("chatHistory");
            if (chatHistory != null) {
                for (int i = 0; i < chatHistory.size(); i++) {
                    String[] entry = chatHistory.get(i);
                    String who = entry[0];
                    String message = entry[1];
                    String ts = new java.text.SimpleDateFormat("HH:mm").format(new Date());
            %>
                <div class="<%= who %>">
                <% if("user".equals(who)) { %>
                    <span class="timestamp"><%= ts %></span>
                    <span class="bubble"><%= message %></span>
                    <span class="avatar"><img src="images/generated-image (1).png" alt="User"/></span>
                <% } else { %>
                    <span class="avatar"><img src="images/generated-image.png" alt="Bot"/></span>
                    <span class="bubble"><%= message %></span>
                    <span class="timestamp"><%= ts %></span>
                <% } %>
                </div>
            <%
                }
            }
            %>
        </div>
        <form method="post" action="chatbot" class="input-row" onsubmit="scrollToBottom();">
            <input type="text" name="message" autocomplete="off" placeholder="Type your message..." autofocus required />
            <input type="submit" value="Send" />
        </form>
        <button id="exportBtn" onclick="exportChat()">Export Chat</button>
    </div>
</div>
<script>
    function scrollToBottom() {
        setTimeout(() => {
            const messages = document.getElementById('chatMessages');
            messages.scrollTop = messages.scrollHeight;
        }, 100);
    }
    window.onload = scrollToBottom;
    // Export chat as text file
    function exportChat() {
        const chatMessages = document.getElementById('chatMessages').innerText;
        const blob = new Blob([chatMessages], { type: "text/plain" });
        const url = URL.createObjectURL(blob);
        const a = document.createElement('a');
        a.href = url;
        a.download = "chat_history.txt";
        a.click();
        URL.revokeObjectURL(url);
    }
</script>
</body>
</html>