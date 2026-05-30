package com.example.banmohinhsummer2905.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="HoaDon")
public class HoaDon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ma_hoa_don")
    private String maHoaDon;

    @Column(name = "tong_tien_tam_tinh")
    private BigDecimal tongTienTamTinh;

    @Column(name = "trang_thai_don_hang")
    private boolean trangThaiDonHang;

    @Column(name = "tien_giam")
    private BigDecimal tienGiam;

    @Column(name = "tong_tien_thanh_toan")
    private BigDecimal tongTienThanhToan;

    @Column(name = "loai_hoa_don")
    private boolean  loaiHoaDon;

    @Column(name = "phuong_thuc_thanh_toan")
    private boolean phuongThucThanhToan;

    @Column(name = "trang_thai_thanh_toan")
    private boolean trangThaiThanhToan;

    @Column(name = "dia_chi")
    private String diaChi;

    @Column(name = "ten_khach_hang")
    private String tenKhachHang;

    @Column(name = "sdt_khach_hang")
    private String sdt;

    @Column(name = "ghi_chu")
    private String ghiCHu;

    @Column(name = "email")
    private String email;

    @Column(name = "phi_van_chuyen")
    private BigDecimal phiVanChuyen;

    @Column(name = "ngay_dat")
    private LocalDateTime ngayDat;

    @ManyToOne
    @JoinColumn(name = "id_khach_hang", nullable = false)
    private KhachHang khachHang;

    @ManyToOne
    @JoinColumn(name = "id_voucher", nullable = false)
    private Voucher voucher;

}
