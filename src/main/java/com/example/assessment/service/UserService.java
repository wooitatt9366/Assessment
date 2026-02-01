/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.example.assessment.service;

import com.example.assessment.dto.UserReqDTO;
import com.example.assessment.dto.UserRespDTO;
import com.example.assessment.model.ApiResponse;
import com.example.assessment.model.PaginationRequest;
import java.util.List; 
import com.example.assessment.model.User;  


/**
 *
 * @author ASUS
 */
public interface UserService {
    
    ApiResponse<UserRespDTO> getUserByEmail(String email);
    
    ApiResponse<UserRespDTO> createUser(UserReqDTO userReqDto);
    
    ApiResponse<UserRespDTO> updateUser(UserReqDTO userReqDto);
      
    ApiResponse<List<UserRespDTO>> getUserWithPagination(PaginationRequest request);
}
