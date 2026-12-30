
package com.together.backend.dto;

import jakarta.validation.constraints.Email;

import jakarta.validation.constraints.NotBlank;

import jakarta.validation.constraints.Size;

public class FriendRequestSendRequest {

    @NotBlank(message = "Receiver email is required")
    @Email(message = "Please enter a valid email")
    @Size(max = 254, message = "Email is too long")
    private String receiverEmail;

    public String getReceiverEmail() {
        return receiverEmail;
    }

    public void setReceiverEmail(String receiverEmail) {
        this.receiverEmail = receiverEmail;
    }
}
