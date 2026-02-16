package com.example.RevHireproject.dao;

import java.util.List;

import com.example.RevHireproject.models.Notification;

public interface NotificationDAO {
	boolean sendNotification(Notification notification);
    List<Notification> getNotificationsByUserId(int userId);
    boolean markAsRead(int notificationId);
    boolean createNotification(int userId, String message);
}
