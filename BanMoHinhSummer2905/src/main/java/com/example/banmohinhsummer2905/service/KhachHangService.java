package com.example.banmohinhsummer2905.service;

import com.example.banmohinhsummer2905.entity.KhachHang;

import java.util.List;

public interface KhachHangService {
    List<KhachHang> getAll();
    KhachHang add(KhachHang khachHang);
    KhachHang update (Integer id, KhachHang khachHang);
    void delete(Integer id);

    List<KhachHang> search(String ten,String ma, String email, String sdt);
    List<KhachHang > filter(boolean gioiTinh, boolean trangThai);

}
