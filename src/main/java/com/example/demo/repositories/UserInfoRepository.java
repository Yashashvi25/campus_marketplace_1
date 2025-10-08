package com.example.demo.repositories;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.dao.UserInfo;

@Repository
public interface UserInfoRepository extends CrudRepository<UserInfo, Long> {

    @Query("SELECT * FROM user_info WHERE username = :username AND password = :password")
    UserInfo findByUsernameAndPassword(String username, String password);
}

