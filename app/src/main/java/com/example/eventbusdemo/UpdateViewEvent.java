package com.example.eventbusdemo;

public class UpdateViewEvent {
    private String text;
    public UpdateViewEvent(String text) { this.text = text; }
    public String getText() { return text; }
}
