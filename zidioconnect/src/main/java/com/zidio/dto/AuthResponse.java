   package com.zidio.dto;

   import com.fasterxml.jackson.annotation.JsonProperty;

   public class AuthResponse {
       @JsonProperty("token")
       private String token;

       @JsonProperty("message")
       private String message;

       // Constructors, getters, and setters
       public AuthResponse(String token, String message) {
           this.token = token;
           this.message = message;
       }

       public String getToken() {
           return token;
       }

       public void setToken(String token) {
           this.token = token;
       }

       public String getMessage() {
           return message;
       }

       public void setMessage(String message) {
           this.message = message;
       }
   }
   