package com.myspace.kubedemo;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class EchoRequest {

    @NotBlank
    @JsonProperty("user_message")
    private String message;

    @NotBlank
    @JsonProperty("sent_by")
    private String sender;

    @Min(1)
    @JsonProperty("repeat_count")
    private int count;

    // Getters and setters (Jackson needs these to populate fields)
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }
}
