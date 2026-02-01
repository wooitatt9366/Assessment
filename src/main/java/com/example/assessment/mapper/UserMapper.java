/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.example.assessment.mapper;

import com.example.assessment.dto.UserReqDTO;
import com.example.assessment.model.PaginationRequest;
import org.apache.ibatis.annotations.Mapper;
import com.example.assessment.model.User; 
import java.util.List;
import org.apache.ibatis.annotations.Select;

/**
 *
 * @author ASUS
 */
@Mapper
public interface UserMapper {
    
    void insertUser(User user);
    
    void updateUser(User user);
    
    User getUserByEmail(String email);
    
    @Select("SELECT COUNT(*) FROM users")
    long count(PaginationRequest paginationRequest);
    
    List<User> findAllWithPagination(PaginationRequest request);
    
}
