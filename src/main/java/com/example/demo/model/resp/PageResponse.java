package com.example.demo.model.resp;
import lombok.*;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PageResponse<T> {
    private List<T> data;
    private long totalElements;
    private int totalPages;
    private Boolean isFirst;
    private Boolean isLast;
    private int pageNo;
    private int pageSize;
}
