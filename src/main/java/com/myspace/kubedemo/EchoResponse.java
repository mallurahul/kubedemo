package com.myspace.kubedemo;

public class EchoResponse {

    private String message;
    private String sender;
    private int count;
    private String prefix;
    private String suffix;

    // Getters and setters
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }

    public String getPrefix() { return prefix; }
    public void setPrefix(String prefix) { this.prefix = prefix; }

    public String getSuffix() { return suffix; }
    public void setSuffix(String suffix) { this.suffix = suffix; }
}
