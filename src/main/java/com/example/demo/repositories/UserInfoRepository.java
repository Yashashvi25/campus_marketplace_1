package com.example.demo.repositories;

import com.example.demo.dao.UserInfo;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserInfoRepository extends CrudRepository<UserInfo, Long> {

    @Query("SELECT * FROM user_info WHERE username = :username")
    Optional<UserInfo> findByUsername(String username);

    // Not used in controller but kept if you want raw check
    @Query("SELECT * FROM user_info WHERE username = :username AND password = :password")
    Optional<UserInfo> findByUsernameAndPassword(String username, String password);
}
