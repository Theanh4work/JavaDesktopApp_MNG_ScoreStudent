package com.theanh.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Diem {
    private int maDiem;
    private String maSV;
    private String maMH;
    private String maGV;
    private int hocKy;
    private String namHoc;
    private double diemSo;
    private String ghiChu;

   }
