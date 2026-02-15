package com.lostfound.chatbot;

public class ChatBotBrain {

    public static String respond(IntentType intent, String userMsg) {

        if (userMsg == null)
            userMsg = "";

        switch (intent) {

            case GREETING:
                return "Hello! 😊 How can I assist you with the Lost & Found system today?";

            case HELP:
                return "I'm here to assist you.\n\n"
                        + "You can ask me things like:\n"
                        + "• How to report a lost item?\n"
                        + "• How to report a found item?\n"
                        + "• How to login?\n"
                        + "• Where is my item stored?\n";

            case LOST_ITEM_PROCESS:
                return "To report a lost item:\n"
                        + "1. Go to **Report Lost** in the side menu.\n"
                        + "2. Fill the form with item details.\n"
                        + "3. Submit it to save into the system.";

            case FOUND_ITEM_PROCESS:
                return "To report a found item:\n"
                        + "1. Open **Report Found**.\n"
                        + "2. Add item name, description, and where you found it.\n"
                        + "3. Submit the form.";

            case HOW_TO_LOGIN:
                return "To login:\n"
                        + "• Enter your username and password on the login page.\n"
                        + "• Default admin username is **admin** and password is **admin123**.\n"
                        + "• You can change these later in the settings.";

            case UNKNOWN:
            default:
                return "I'm not fully sure what you mean 😅.\n"
                        + "Try asking something like *help*, *lost item*, *found item*, or *login*.";
        }
    }
}
