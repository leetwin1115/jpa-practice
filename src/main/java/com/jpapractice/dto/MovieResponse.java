package com.jpapractice.dto;

import lombok.Getter;

@Getter
public class MovieResponse {

    private Long id;
    private String title;

    public MovieResponse(Long id, String title) {
        this.id = id;
        this.title = title;
    }
}
