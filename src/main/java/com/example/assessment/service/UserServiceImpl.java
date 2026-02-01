/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.example.assessment.service;

import com.example.assessment.dto.UserReqDTO;
import com.example.assessment.dto.UserRespDTO;
import com.example.assessment.mapper.UserMapper;
import com.example.assessment.model.ApiResponse;
import com.example.assessment.model.PaginationRequest;
import org.springframework.stereotype.Service;
import java.util.List; 
import com.example.assessment.model.User;  
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
/**
 *
 * @author ASUS
 */
@Service
@Slf4j
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserMapper userMapper;
    
 
    @Override
    public ApiResponse<UserRespDTO> getUserByEmail(String email){
        log.info("getUserByEmail{}",email);
        User user = userMapper.getUserByEmail(email);
        if(user != null){
            UserRespDTO userRespDTO = convertToDTO(user);
            return ApiResponse.success(userRespDTO);
        }
        
        return ApiResponse.error("User EMAIL ID is NOT FOUND!");
    }
    
    @Override
    @Transactional(rollbackFor = { Exception.class })
    public ApiResponse<UserRespDTO> createUser(UserReqDTO userReqDto){
        log.info("createUser{}",userReqDto);
        if(userReqDto.getName().equalsIgnoreCase("") || userReqDto.getEmail().equalsIgnoreCase("")){
            return ApiResponse.error("Name OR Email do not empty!");
        }
        User user = new User();
        user.setName(userReqDto.getName());
        user.setEmail(userReqDto.getEmail());
        try{
            userMapper.insertUser(user);
        }catch(Exception e){return ApiResponse.error("User created failed!");}
        
        return ApiResponse.success("User created successfully");
    }
    
    @Override
    @Transactional(rollbackFor = { Exception.class })
    public ApiResponse<UserRespDTO> updateUser(UserReqDTO userReqDto){
        log.info("updateUser{}",userReqDto);
        if(userReqDto.getName().equalsIgnoreCase("") || userReqDto.getEmail().equalsIgnoreCase("")){
            return ApiResponse.error("Name OR Email do not empty!");
        }
        User user = new User();
        user.setId(userReqDto.getId());
        user.setName(userReqDto.getName());
        user.setEmail(userReqDto.getEmail());
        try{
            userMapper.updateUser(user);
        }catch(Exception e){return ApiResponse.error("User update failed");}
        
        return ApiResponse.success("User update successfully");
    }


    
    @Transactional(readOnly = true)
    @Override
    public ApiResponse<List<UserRespDTO>> getUserWithPagination(PaginationRequest request) {
        log.info("Fetching user with pagination: page={}, size={}", request.getPage(), request.getSize());

        int offset = (request.getPage() - 1) * request.getSize();
        
        PaginationRequest paginationRequest = new PaginationRequest();
        paginationRequest.setPage(request.getPage());
        paginationRequest.setSize(request.getSize());
        paginationRequest.setOffset(offset);
        
        // Get total count
        long totalItems = userMapper.count(paginationRequest);
        
        // Get paginated data
        List<User> users = userMapper.findAllWithPagination(paginationRequest);
        List<UserRespDTO> userRespDTO = users.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        
        // Create pagination info
        ApiResponse.PaginationInfo paginationInfo = new ApiResponse.PaginationInfo();
        paginationInfo.setCurrentPage(request.getPage());
        paginationInfo.setPageSize(request.getSize());
        paginationInfo.setTotalItems(totalItems);
        paginationInfo.setTotalPages((int) Math.ceil((double) totalItems / request.getSize()));
        
        return ApiResponse.success(userRespDTO, paginationInfo);
    }
    
    private UserRespDTO convertToDTO(User user) {   
        UserRespDTO dto = new UserRespDTO();
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        return dto;
    }
    
}
