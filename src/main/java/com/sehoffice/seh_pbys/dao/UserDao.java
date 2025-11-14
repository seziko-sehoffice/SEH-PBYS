package com.sehoffice.seh_pbys.dao;

import com.sehoffice.seh_pbys.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserDao extends JpaRepository<Users, Long> {
    // Gerekirse özel sorgular buraya eklenir
}
