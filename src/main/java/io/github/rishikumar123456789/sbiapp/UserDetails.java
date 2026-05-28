package io.github.rishikumar123456789.sbiapp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserDetails {
   private String username;
   private String password;
   private String role;
}
