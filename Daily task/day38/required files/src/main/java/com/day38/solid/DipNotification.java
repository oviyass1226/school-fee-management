package com.day38.solid;

// DIP: High-level NotificationService depends on MessageChannel abstraction
public class DipNotification {

    public interface MessageChannel {
        String send(String message);
    }

    public static class NotificationService {
        private final MessageChannel channel;

        public NotificationService(MessageChannel channel) {
            this.channel = channel;
        }

        public String notifyUser(String message) {
            return channel.send(message);
        }
    }
}
