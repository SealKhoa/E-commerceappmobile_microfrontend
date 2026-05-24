package com.example.loginregisterapp;

public class Friend {
    private String name;
    private String phoneNumber;
    private boolean isSuggested;
    private boolean isPending;

    public Friend(String name, String phoneNumber, boolean isSuggested) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.isSuggested = isSuggested;
        this.isPending = false;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public boolean isSuggested() {
        return isSuggested;
    }

    public void setSuggested(boolean suggested) {
        isSuggested = suggested;
    }

    public boolean isPending() {
        return isPending;
    }

    public void setPending(boolean pending) {
        isPending = pending;
    }
}
