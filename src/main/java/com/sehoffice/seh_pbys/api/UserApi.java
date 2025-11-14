package com.sehoffice.seh_pbys.api;

import com.sehoffice.seh_pbys.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/rest-api")
public class UserApi {


    private UserService userService;

    @Autowired
    public UserApi(UserService userService) {this.userService = userService;}

    @PostMapping("/userEkle")
    String add(@RequestBody Map<String,Object> objectMap){
        return this.userService.save(objectMap);
    }



}
