package com.example.RevHireproject.service;

import java.util.List;

import com.example.RevHireproject.dao.NotificationDAO;
import com.example.RevHireproject.dao.implementation.NotificationDAOImpl;
import com.example.RevHireproject.models.Notification;

public class NotificationService {
	private NotificationDAO notificationDAO = new NotificationDAOImpl();

    public boolean createNotification(int userId, String message) {
        Notification n = new Notification();
        n.setUserId(userId);
        n.setMessage(message);
        return notificationDAO.sendNotification(n);
    }
//    public boolean notifyStatusChange(int userId, int jobId, String newStatus) {
//        String msg = "Your application for Job #" + jobId + " has been updated to: " + newStatus;
//        return createNotification(userId, msg);
//    }

    public List<Notification> fetchUserNotifications(int userId) {
        return notificationDAO.getNotificationsByUserId(userId);
    }

    public boolean markNotificationRead(int id) {
        return notificationDAO.markAsRead(id);
    }
    public void notifyStatusChange(int userId, int jobId, String status) {

        String message;

        if ("SHORTLISTED".equalsIgnoreCase(status)) {
            message = " Your application for Job ID " + jobId + " has been SHORTLISTED.";
        } else if ("REJECTED".equalsIgnoreCase(status)) {
            message = " Your application for Job ID " + jobId + " has been REJECTED.";
        } else {
            return;
        }

        notificationDAO.createNotification(userId, message);
    }

//    public List<String> getUserNotifications(int userId) {
//        return notificationDAO.getNotificationsByUserId(userId);
//    }
}
