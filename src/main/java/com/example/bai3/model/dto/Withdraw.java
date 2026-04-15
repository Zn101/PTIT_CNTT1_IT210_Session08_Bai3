package com.example.bai3.model.dto;

import com.example.bai3.custom_validator.MultipleOfTenThousand;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class Withdraw {

    @NotNull(message = "Số tiền rút không được để trống")
    @Min(value = 50000, message = "Số tiền rút tối thiểu là 50.000 VNĐ")
    @MultipleOfTenThousand(message = "Số tiền rút không hợp lệ, máy ATM chỉ hỗ trợ bội số của 10.000 VNĐ")
    private Long withdrawAmount;

    public Withdraw() {}

    public Long getWithdrawAmount() { return withdrawAmount; }
    public void setWithdrawAmount(Long withdrawAmount) { this.withdrawAmount = withdrawAmount; }
}