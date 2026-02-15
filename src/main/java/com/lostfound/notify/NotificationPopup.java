package com.lostfound.notify;

import javax.swing.*;
import java.awt.*;

public class NotificationPopup {

    public static void show(String message) {
        JOptionPane optionPane = new JOptionPane(
                message,
                JOptionPane.INFORMATION_MESSAGE);

        JDialog dialog = optionPane.createDialog("Notification");
        dialog.setAlwaysOnTop(true);
        dialog.setVisible(true);
    }
}
