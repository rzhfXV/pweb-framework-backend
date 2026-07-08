package com.projectweb.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "pesanan")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idpesanan")
    private Integer idpesanan;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_client")
    private ClientAccount clientAccount;

    @Column(name = "nama", nullable = false, length = 100)
    private String nama;

    @Column(name = "jenispesanan", nullable = false, length = 100)
    private String jenispesanan;

    @Column(name = "panjang", nullable = false)
    private Double panjang;

    @Column(name = "lebar")
    private Double lebar;

    @Column(name = "jumlah", nullable = false)
    private Integer jumlah;

    @Column(name = "harga", nullable = false)
    private Integer harga;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "dibuat", nullable = false, updatable = false)
    private LocalDateTime dibuat;

    @Column(name = "diupdate", nullable = false)
    private LocalDateTime diupdate;

    @Column(name = "linkfile")
    private String linkfile;

    @Column(name = "catatan")
    private String catatan;

    @Column(name = "sumber")
    private String sumber; // 'offline', 'online'

    @Column(name = "metode_pembayaran")
    private String metodePembayaran;

    @Column(name = "bukti_pembayaran")
    private String buktiPembayaran;

    @PrePersist
    protected void onCreate() {
        dibuat = LocalDateTime.now();
        diupdate = LocalDateTime.now();
        if (sumber == null) sumber = "offline";
    }

    @PreUpdate
    protected void onUpdate() {
        diupdate = LocalDateTime.now();
    }
}
