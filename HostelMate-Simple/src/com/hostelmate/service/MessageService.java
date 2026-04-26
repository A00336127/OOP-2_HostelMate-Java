package com.hostelmate.service;

import java.util.Locale;
import java.util.ResourceBundle;

public class MessageService {
    private ResourceBundle bundle;

    public MessageService() {
        setLanguage("en");
    }

    public void setLanguage(String languageCode) {
        Locale locale = switch (languageCode.toLowerCase()) {
            case "fr" -> Locale.FRENCH;
            case "ta" -> Locale.of("ta");
            default -> Locale.ENGLISH;
        };
        bundle = ResourceBundle.getBundle("messages", locale);
    }

    public String get(String key) {
        return bundle.getString(key);
    }
}
