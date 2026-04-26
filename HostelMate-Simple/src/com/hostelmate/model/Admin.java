package com.hostelmate.model;

public record Admin(int id, String name, String email) implements User {
}
