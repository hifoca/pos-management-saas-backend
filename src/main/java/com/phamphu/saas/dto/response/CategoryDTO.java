package com.phamphu.saas.dto.response;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class CategoryDTO {

    private Long id;
    private String name;
}
