package com.example.rabbitmessage;

public record CustomMessage(String messageId, String message, java.time.Instant messageDate) { }
