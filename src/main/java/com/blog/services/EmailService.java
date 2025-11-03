package com.blog.services;

public interface EmailService {

    /**
     * Sends a plain text email.
     *
     * @param to      recipient email address
     * @param subject email subject
     * @param body    email message
     */
    void sendEmail(String to, String subject, String body);
}

