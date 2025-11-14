package com.sehoffice.seh_pbys.services;

import com.sehoffice.seh_pbys.entity.Users;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public interface UserService {

    public String save(Map<String,Object> userMap);
}
