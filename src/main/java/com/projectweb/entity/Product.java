package com.projectweb.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "jenis_pesanan")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "nama_pesanan", nullable = false, length = 100)
    private String namaPesanan;

    @Column(name = "harga", nullable = false, precision = 10, scale = 2)
    private BigDecimal harga;

    @Column(name = "default_lebar", precision = 4, scale = 2)
    private BigDecimal defaultLebar;

    @Column(name = "is_lebar_editable")
    private Boolean isLebarEditable;

    @Column(name = "image_url", columnDefinition = "LONGTEXT")
    private String imageUrl;

    @Column(name = "deskripsi", columnDefinition = "TEXT")
    private String deskripsi;
}
