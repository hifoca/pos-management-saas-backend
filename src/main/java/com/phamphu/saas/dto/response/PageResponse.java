package com.phamphu.saas.dto.response;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PageResponse<T> {
    private Integer pageNo;
    private Integer pageSize;
    private Integer totalPage;
    private Integer totalElements;
    private T items;


}
