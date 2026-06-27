package com.example.parkingmanagement.model.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PageResponse<T> {
    private List<T> items;
    private int page;
    private int size;
    private Long totalItems;
    private int totalPages;
    private boolean isLast;

    public PageResponse() {
    }

    public PageResponse(List<T> items, int page, int size, Long totalItems, int totalPages, boolean isLast) {
        this.items = items;
        this.page = page;
        this.size = size;
        this.totalItems = totalItems;
        this.totalPages = totalPages;
        this.isLast = isLast;
    }
}
