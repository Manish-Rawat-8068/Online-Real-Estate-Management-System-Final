package com.manishrawat.realestate.thread;

import com.manishrawat.realestate.dao.NotificationDAO;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.logging.Level;
import java.util.logging.Logger;

/** Persists account notifications from a bounded background queue. */
public class NotificationWorker implements Runnable {
    private static final Logger LOG = Logger.getLogger(NotificationWorker.class.getName());
    private static final int QUEUE_CAPACITY = 1_000;
    private static final BlockingQueue<Notification> QUEUE = new ArrayBlockingQueue<>(QUEUE_CAPACITY);

    public static boolean submit(int userId, String message) {
        if (userId <= 0 || message == null || message.isBlank()) {
            return false;
        }
        boolean queued = QUEUE.offer(new Notification(userId, message.trim()));
        if (!queued) {
            LOG.warning("Notification queue is full; a notification was not queued.");
        }
        return queued;
    }

    public static int pending() {
        return QUEUE.size();
    }

    @Override
    public void run() {
        NotificationDAO dao = new NotificationDAO();
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Notification notification = QUEUE.take();
                dao.create(notification.userId(), notification.message());
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            } catch (Exception ex) {
                LOG.log(Level.SEVERE, "Could not persist a queued notification.", ex);
            }
        }
    }

    private record Notification(int userId, String message) {
    }
}
