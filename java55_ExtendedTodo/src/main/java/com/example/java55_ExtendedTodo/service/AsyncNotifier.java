package com.example.java55_ExtendedTodo.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AsyncNotifier {
    @Async
    public void onTodoCreated(String username, String title) {
        System.out.println("[Async] Notifying " + username + " for new Todo: " + title);
        // Simulate heavy work, email/SMS/integration etc.
        try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
        System.out.println("[Async] Notification done.");
    }
}

