package com.theanh.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GiaoVien {
    private String maGV;
    private String hoTen;
    private String email;
    private String matKhau;

}
