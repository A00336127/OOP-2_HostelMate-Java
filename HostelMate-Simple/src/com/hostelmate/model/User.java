package com.hostelmate.model;

public sealed interface User permits Admin, StudentUser {
    int id();
    String name();
    String email();
}
