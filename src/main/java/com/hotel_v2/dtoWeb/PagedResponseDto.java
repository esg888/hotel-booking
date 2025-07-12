package com.hotel_v2.dtoWeb;

import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PagedResponseDto <T> {
    private List<T> content;
    private Long totalElements;
}
