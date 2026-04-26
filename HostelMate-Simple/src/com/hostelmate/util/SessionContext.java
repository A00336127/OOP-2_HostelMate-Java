package com.hostelmate.util;

public final class SessionContext {
    private SessionContext() {
    }

    public static final ScopedValue<String> CURRENT_USER_EMAIL = ScopedValue.newInstance();
}
