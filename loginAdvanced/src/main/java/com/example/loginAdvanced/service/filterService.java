package com.example.loginAdvanced.service;

import org.owasp.html.PolicyFactory;
import org.owasp.html.Sanitizers;
import org.springframework.stereotype.Service;

@Service
public class filterService {
   private final PolicyFactory filter = Sanitizers.FORMATTING;
   
   public String filterUserDetails(String userDetails){
      if(userDetails == null){
         throw new IllegalArgumentException("UserDetails cannot be null");
      }
         return filter.sanitize(userDetails);
   }
   
}
