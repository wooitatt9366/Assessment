/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.assessment.model;

import lombok.Data;

/**
 *
 * @author ASUS
 */
@Data
public class PaginationRequest {
    private int page = 1;
    private int size = 10;
    private int offset;
    //private String sortBy = "id";
    //private String sortDirection = "ASC";
    //private String search;

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int getOffset() {
        return offset;
    }

    public void setOffset(int offset) {
        this.offset = offset;
    }
    
    
    
}
