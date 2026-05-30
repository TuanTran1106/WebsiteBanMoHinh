package com.example.banmohinhsummer2905.repository;

import com.example.banmohinhsummer2905.entity.Voucher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VoucherRepo extends JpaRepository<Voucher,Integer> {
}
