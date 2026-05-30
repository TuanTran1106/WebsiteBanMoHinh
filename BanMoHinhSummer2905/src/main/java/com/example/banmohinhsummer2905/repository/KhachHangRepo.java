package com.example.banmohinhsummer2905.repository;

import com.example.banmohinhsummer2905.entity.KhachHang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KhachHangRepo extends JpaRepository<KhachHang, Integer> {
    List<KhachHang> findByTenOrMaOrEmailOrSdt(String ten,
                                              String ma,
                                              String email,
                                              String sdt);

    List<KhachHang> findByGioiTinhOrTrangThai(boolean gioiTinh, boolean trangThai);
}
