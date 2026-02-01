/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.example.assessment.controller;

import com.example.assessment.dto.UserReqDTO;
import com.example.assessment.model.ApiResponse;
import com.example.assessment.model.PaginationRequest;
import com.example.assessment.model.User;  
import com.example.assessment.service.ThirdPartyApiService;
import com.example.assessment.service.UserService;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;  
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author ASUS
 */
@RestController
@Slf4j
@RequestMapping("/api/users")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private ThirdPartyApiService thirdPartyApiService;
    

    @GetMapping("/allusers")
    public  ResponseEntity<ApiResponse<?>> getUsers(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int size){
        log.info("Controller - allusers page:{} size{}"+ page, size);
        PaginationRequest request = new PaginationRequest();
        request.setPage(page);
        request.setSize(size);
        
        return ResponseEntity.ok(userService.getUserWithPagination(request));
    }
    
    @GetMapping("/userByEmail")
    public ResponseEntity<ApiResponse<?>> getUserByEmail(@RequestParam String email){
       return ResponseEntity.ok(userService.getUserByEmail(email)); 
    }
    
    @PostMapping("/createUser")
    public ResponseEntity<ApiResponse<?>> createUser(@RequestBody UserReqDTO userReqDTO){
       return ResponseEntity.ok(userService.createUser(userReqDTO)); 
    }
    
    @PutMapping("/updateUser")
    public ResponseEntity<ApiResponse<?>> updateUser(@RequestBody UserReqDTO userReqDTO){
       return ResponseEntity.ok(userService.updateUser(userReqDTO)); 
    }
    
    @GetMapping("/external")
    public ResponseEntity<?> callExternalApi(@RequestParam String userId) {
        return ResponseEntity.ok(thirdPartyApiService.callExternalApi(userId));
    }
}
