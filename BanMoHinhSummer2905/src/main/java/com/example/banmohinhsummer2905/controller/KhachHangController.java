package com.example.banmohinhsummer2905.controller;

import com.example.banmohinhsummer2905.entity.KhachHang;
import com.example.banmohinhsummer2905.service.KhachHangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/khach-hang")
public class KhachHangController {
    @Autowired
    private KhachHangService khachHangService;

    @GetMapping
    public List<KhachHang> getAll(){
        return khachHangService.getAll();
    }

    @PostMapping
    public KhachHang add(@RequestBody KhachHang khachHang){
        return  khachHangService.add(khachHang);
    }

    @PutMapping({"/id"})
    public KhachHang update(@PathVariable Integer id,
                            @RequestBody KhachHang khachHang){
        return  khachHangService.update(id,khachHang);
    }

    @DeleteMapping({"/id"})
    public void delete(@PathVariable Integer id){
        khachHangService.delete(id);

    }

    @GetMapping("/search")
    public List<KhachHang > search(@RequestParam String ten,String ma, String email, String sdt){
        return khachHangService.search(ten,ma,email,sdt);
    }

    @GetMapping("/filter")
    public   List<KhachHang> filter(@RequestParam boolean gioiTinh, boolean trangThai){
        return  khachHangService.filter(gioiTinh,trangThai);
    }
}
