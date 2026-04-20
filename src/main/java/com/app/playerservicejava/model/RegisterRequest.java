package com.app.playerservicejava.model;

public class RegisterRequest {
  private String username;
  private String password;

  // getters/setters


  public String getPassword() {
    return password;
  }

  public RegisterRequest setPassword(String password) {
    this.password = password;
    return this;
  }

  public String getUsername() {
    return username;
  }

  public RegisterRequest setUsername(String username) {
    this.username = username;
    return this;
  }
}
