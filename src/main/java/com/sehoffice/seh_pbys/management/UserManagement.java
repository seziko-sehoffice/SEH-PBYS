package com.sehoffice.seh_pbys.management;

import com.sehoffice.seh_pbys.dao.UserDao;
import com.sehoffice.seh_pbys.entity.Users;
import com.sehoffice.seh_pbys.services.UserService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Map;

@Service
public class UserManagement implements UserService {

    private UserDao userDao;

    @Override
    public String save(Map<String,Object> userMap) {
        Users users = new Users();
        users.setUsername(userMap.get("username").toString());
        users.setPassword(userMap.get("password").toString());
        users.setCreateDate(new Date());
        users.setDeleted(false);
        this.userDao.save(users);
        return "success";
    }
}
