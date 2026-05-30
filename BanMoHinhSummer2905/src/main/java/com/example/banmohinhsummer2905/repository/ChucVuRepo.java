package com.example.banmohinhsummer2905.repository;

import com.example.banmohinhsummer2905.entity.ChucVu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChucVuRepo extends JpaRepository<ChucVu,Integer> {
}
