package com.example.banmohinhsummer2905.repository;

import com.example.banmohinhsummer2905.entity.GioHang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GioHangRepo extends JpaRepository<GioHang,Integer> {
}
