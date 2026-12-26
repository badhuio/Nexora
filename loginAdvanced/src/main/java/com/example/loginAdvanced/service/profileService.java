package com.example.loginAdvanced.service;

import com.example.loginAdvanced.Dto.responseDto;
import com.example.loginAdvanced.dao.signupDao;
import com.example.loginAdvanced.entity.signupEntity;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class profileService {

    @Autowired
    jwtService jwtService;
    @Autowired
    signupDao signupDao;

    public responseDto profile(String token){
        if(token == null){
            responseDto responseDto = new responseDto();
                responseDto.setResult("Invalid Token");
                responseDto.setMessage("Invalid Token : please contact our team support");
            return responseDto;
        }else {

            try {
                Claims claims = jwtService.verifyJwtToken(token);
                String email = claims.getSubject();
                System.out.println("email : " + email);
                Optional<signupEntity> user = signupDao.findByEmail(email);
                if (user.isEmpty()) {
                    responseDto responseDto = new responseDto();
                    responseDto.setResult("invalid email");
                    responseDto.setMessage("Invalid email : please contact our team support");
                        return responseDto;
                } else {
                    String role = user.get().getRole();
                    if (role.equals("user")) {
                        responseDto responseDto = new responseDto();

                            responseDto.setResult("success");
                            responseDto.setMessage("profile authentication success-full");

                            Map<String, Object> users =  new HashMap<>();
                            users.put("email", user.get().getEmail());
                            users.put("role", user.get().getRole());
                            users.put("fullName", user.get().getFullName());
                            users.put("userName", user.get().getUserName());
                            users.put("ac_status", user.get().isAcStatus());
                            users.put("dob", user.get().getDob());
                            users.put("country", user.get().getCountry());
                            users.put("join_date", user.get().getJoinDate());

                            responseDto.setUsers(users);

                            return responseDto;
                    }else{
                        responseDto responseDto = new responseDto();
                        responseDto.setResult("invalid role");
                        return responseDto;
                    }
                }
            }catch (Exception e){
                responseDto responseDto = new responseDto();
                responseDto.setResult("profile authentication failed");
                responseDto.setMessage("profile authentication failed : please contact our team support");
                 return responseDto;
            }
        }
    }
}
