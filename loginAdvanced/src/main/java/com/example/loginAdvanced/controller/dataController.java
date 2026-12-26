package com.example.loginAdvanced.controller;

import com.example.loginAdvanced.Dto.loginDto;
import com.example.loginAdvanced.Dto.responseDto;
import com.example.loginAdvanced.Dto.signupDto;
import com.example.loginAdvanced.service.loginService;
import com.example.loginAdvanced.service.profileService;
import com.example.loginAdvanced.service.rateLimiterService;
import com.example.loginAdvanced.service.signupService;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.apache.el.parser.Token;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class dataController {

    public static final Logger log = LoggerFactory.getLogger(dataController.class);

    @Autowired
    signupService signupService;
    @Autowired
    loginService loginService;
    @Autowired
    rateLimiterService rateLimiterService;
    @Autowired
    profileService profileService;

    @PostMapping("/signupUser")
    public responseDto signup(@Valid @RequestBody signupDto Dto, HttpServletRequest request){
            log.trace("data pass to save(service) for signup");
                String ip = request.getRemoteAddr();
                    System.out.println("Signup IP" + ip);
                        if(!rateLimiterService.rateLimit(ip)){
                            responseDto responseDto = new responseDto();
                             responseDto.setResult("Signup Failed");
                             responseDto.setMessage("Token Expired");
                                log.trace("user address pass to rateLimiterService to check token available");
                            return responseDto;
                        }
        return signupService.signup(Dto);
    }

    @PostMapping("/loginUser")
    public responseDto login(@Valid @RequestBody loginDto Dto, HttpServletRequest request,HttpServletResponse response){

        log.trace("data pass to loginService() for login");

            String ip = request.getRemoteAddr();
                System.out.println("Login IP :" + ip);

                        if(!rateLimiterService.rateLimit(ip)){
                            responseDto responseDto = new responseDto();
                                responseDto.setResult("Login Failed");
                                responseDto.setMessage("Token Expired");

                                    log.trace("user address pass to rateLimiterService to check token available");

                                    return responseDto;
                        }
        return loginService.login(Dto,response);
    }

    @GetMapping("/profileData")
    public responseDto profile(HttpServletRequest request){

        log.trace("profile() controller : ready to filter cookie");

        String token = null;

        Cookie[] cookies = request.getCookies();
            if(cookies != null){
                for(Cookie cookie :cookies){
                    if(cookie.getName().equals("jwt")){
                         token = cookie.getValue();
                            System.out.println("token From Frontend :" + token);
                        break;
                    }else {
                        responseDto responseDto =  new responseDto();
                            responseDto.setMessage("Invalid Cookie");
                            responseDto.setResult("Please contact our team support");
                        return responseDto;
                    }
                }
            }
        return profileService.profile(token);
    }
}
