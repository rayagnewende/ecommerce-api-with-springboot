package com.ecommerce.app.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.coyote.http11.upgrade.UpgradeProcessorInternal;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponse {
    private List<CategoryDTO> content ;
    private Integer pageNumber;
    private  Integer pageSize;
    private Long totalElements;
    private  Integer totalPages ;
    private boolean lastPage ;

}
