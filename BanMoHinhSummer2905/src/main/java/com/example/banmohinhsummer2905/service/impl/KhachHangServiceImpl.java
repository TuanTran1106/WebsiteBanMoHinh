package com.example.banmohinhsummer2905.service.impl;

import com.example.banmohinhsummer2905.entity.KhachHang;

import com.example.banmohinhsummer2905.repository.KhachHangRepo;
import com.example.banmohinhsummer2905.service.KhachHangService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KhachHangServiceImpl implements KhachHangService {
    @Autowired
    private KhachHangRepo khachHangRepo;

    @Override
    public List<KhachHang> getAll(){
        return khachHangRepo.findAll();
    }

    @Override
    public KhachHang add(KhachHang khachHang){
        return khachHangRepo.save(khachHang);
    }

    @Override
    public KhachHang update(Integer id, KhachHang khachHang){

        KhachHang khachHangCu= khachHangRepo.findById(id).orElse(null);

        if(khachHangCu != null){
            khachHangCu.setMaKhachHang(khachHang.getMaKhachHang());
            khachHangCu.setTenKhachHang(khachHang.getTenKhachHang());
            khachHangCu.setEmail(khachHang.getEmail());
            khachHangCu.setGioiTinh(khachHang.isGioiTinh());
            khachHangCu.setNgaySinh(khachHang.getNgaySinh());
            khachHangCu.setSdt(khachHang.getSdt());
            khachHangCu.setHinhAnh(khachHang.getHinhAnh());
            khachHangCu.setMatKhau(khachHang.getMatKhau());
            khachHangCu.setTrangThai(khachHang.isTrangThai());
            khachHangCu.setNgayTao(khachHang.getNgayTao());
            khachHangCu.setChucVu(khachHang.getChucVu());
        return khachHangRepo.save(khachHangCu);
        }
        return null;
    }

    @Override
    public void delete(Integer id){
        khachHangRepo.deleteById(id);
    }

    @Override
    public List<KhachHang> search(String ten, String ma, String email, String sdt){
        return khachHangRepo.findByTenOrMaOrEmailOrSdt(ten,ma,email,sdt);

    }

    @Override
    public List<KhachHang> filter(boolean gioiTinh, boolean trangThai){
        return khachHangRepo.findByGioiTinhOrTrangThai(gioiTinh, trangThai);
    }

}
