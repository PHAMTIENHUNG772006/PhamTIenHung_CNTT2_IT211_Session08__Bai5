package com.re.session8.model.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class PlaceOrderRequest {

    @Pattern(
            regexp = "^[A-Z]{3}$",
            message = "Mã chứng khoán phải gồm 3 ký tự viết hoa"
    )
    private String stockCode;

    @NotNull
    private Integer quantity;

    @NotNull
    @Positive
    private Double price;

    @Pattern(
            regexp = "^(BUY|SELL)$"
    )
    private String orderType;

    @AssertTrue(
            message = "Khối lượng phải là bội số của 100"
    )
    public boolean isValidLotSize() {

        return quantity != null
                && quantity >= 100
                && quantity % 100 == 0;
    }
}