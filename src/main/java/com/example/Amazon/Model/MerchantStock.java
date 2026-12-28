package com.example.Amazon.Model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MerchantStock {

    @NotEmpty(message = "Id must not be empty")
    private String id;

    @NotEmpty(message = "product id must not be empty")
    private String productId;

    @NotEmpty(message = "merchant id must not be empty")
    private String merchantId;

    @NotNull(message = "Stock must not be empty")
    @Min(value = 0,message = "Stock must not be negative")
    private Integer stock;

}
