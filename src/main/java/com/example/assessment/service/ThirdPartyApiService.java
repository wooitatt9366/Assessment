/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.assessment.service;

import com.fasterxml.jackson.databind.JsonNode;

/**
 *
 * @author ASUS
 */
public interface ThirdPartyApiService {
    
    JsonNode callExternalApi(String param);
    
}
