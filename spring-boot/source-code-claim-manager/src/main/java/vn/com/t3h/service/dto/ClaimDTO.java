package vn.com.t3h.service.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
// tự động tạo ra các method getter, setter hoặc có thể sử dụng @Data
@Getter
@Setter
public class ClaimDTO {

    private String code;
    private String customerName;
    private String nameProduct;
    private LocalDate claimDate;
    private String coverageProduct;
    private String statusName;



}
