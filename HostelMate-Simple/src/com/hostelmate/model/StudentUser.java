package com.hostelmate.model;

public record StudentUser(int id, String name, String email) implements User {
}
