package com.example.loginAdvanced.service;

import com.example.loginAdvanced.Dto.loginDto;
import com.example.loginAdvanced.Dto.responseDto;
import com.example.loginAdvanced.dao.signupDao;
import com.example.loginAdvanced.entity.signupEntity;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class loginService {

    @Autowired
    private filterService filterService;
    @Autowired
    private signupDao signupDao;
    @Autowired
    private jwtService jwtService;


    public responseDto login(loginDto Dto, HttpServletResponse response){
     String email = Dto.getEmail();
     String password = Dto.getPassword();

       String result1 = filterService.filterUserDetails(email);
       String result2 = filterService.filterUserDetails(password);

      if(result1 == null || result2 == null){
          throw new RuntimeException("Data invalid");
      }
        boolean userExists = signupDao.existsByEmail(email);
            if(!userExists){
                responseDto responseDto = new responseDto();
                    responseDto.setResult("user not found");
                    responseDto.setMessage("User does not exist, please signup");

                    return responseDto;
            }else{

                        Optional<signupEntity> user = signupDao.findByEmail(email);

                            System.out.println("dbFullName : " + user.get().getFullName());
                            System.out.println("dbUserName :" + user.get().getUserName());

                            if(user.isPresent()){
                                boolean acStatus = user.get().isAcStatus();
                                    if(!acStatus) {

                                        responseDto responseDto = new responseDto();
                                        responseDto.setResult("account currently inactive");
                                        responseDto.setMessage("account is inactive , contact our support team");

                                        return responseDto;

                                    }
                                        passwordService ps = new passwordService();

                                        boolean checkedPassword = ps.checkPassword(password, user.get().getPassword());

                                        System.out.println("checked password : " + checkedPassword);


                                                if(checkedPassword){

                                                    Map<String, Object> jwtData  = new HashMap<>();
                                                        jwtData.put("email", email);

                                                           Optional<String> role = findRole(email);
                                                            jwtData.put("role", role.orElse("user"));

                                                            String token = jwtService.buildJwtToken(jwtData);
                                                                System.out.println("token : " + token);

                                                            Claims claims = jwtService.verifyJwtToken(token);
                                                                System.out.println("claims : " + claims  );

                                                    if(claims.get("role").equals("user")){

                                                        ResponseCookie cookie = jwtService.saveJwtCookie(token);

                                                        if(cookie != null) {
                                                            response.addHeader("Set-Cookie",cookie.toString());
                                                            responseDto responseDto = new responseDto();
                                                            responseDto.setResult("success");
                                                            responseDto.setMessage("login success");
                                                            return responseDto;
                                                        }else {
                                                            responseDto responseDto = new responseDto();
                                                            responseDto.setResult("failed");
                                                            responseDto.setMessage("login failed");
                                                            return responseDto;
                                                        }
                                                    }
                                                }else{
                                                    responseDto responseDto = new responseDto();
                                                    responseDto.setResult("account authentication failed");
                                                    responseDto.setMessage("account authentication failed , please check your credentials");

                                                    return responseDto;
                                                }
                            }
                    }
            return null;
            }


            public Optional<String> findRole(String email){

                System.out.println("Email" + email);

                return signupDao.findRoleByEmail(email);
            }

    }

