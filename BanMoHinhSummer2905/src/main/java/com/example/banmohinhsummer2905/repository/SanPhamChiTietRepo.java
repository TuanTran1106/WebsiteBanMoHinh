package com.example.banmohinhsummer2905.repository;

import com.example.banmohinhsummer2905.entity.SanPham;
import com.example.banmohinhsummer2905.entity.SanPhamChiTiet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SanPhamChiTietRepo extends JpaRepository<SanPhamChiTiet,Integer> {
}
