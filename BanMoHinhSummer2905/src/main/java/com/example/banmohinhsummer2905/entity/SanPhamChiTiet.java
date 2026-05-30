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
@Table(name="SanPhamChiTiet")
public class SanPhamChiTiet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "so_luong")
    private int soLuong;

    @Column(name = "gia_ban")
    private BigDecimal giaBan;

    @Column(name = "phien_ban")
    private String phienBan;

    @Column(name = "chieu_cao")
    private Float chieuCao;

    @Column(name = "trang_thai")
    private boolean trangThai;

    @Column(name = "can_nang")
    private Float canNang;

    @ManyToOne
    @JoinColumn(name = "id_chat_lieu", nullable = false)
    private ChatLieu chatLieu;

    @ManyToOne
    @JoinColumn(name = "id_xuat_xu", nullable = false)
    private XuatXu xuatXu;

    @ManyToOne
    @JoinColumn(name = "id_ty_le_kich_thuoc", nullable = false)
    private TyLeKichThuoc tyLeKichThuoc;

    @ManyToOne
    @JoinColumn(name = "id_san_pham", nullable = false)
    private SanPham sanPham;


}
