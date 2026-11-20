
package com.mycompany.rizaps;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "rental")
public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "pelanggan_id", nullable = false)
    private Pelanggan pelanggan;

    @Column(name = "jenis_ps", nullable = false)
    private String jenisPS;

    @Column(name = "kode_konsol", nullable = false)
    private String kodeKonsol;

    @Column(name = "durasi", nullable = false)
    private int durasi;

    @Column(name = "tarif_per_jam", nullable = false)
    private BigDecimal tarifPerJam;

    @Column(name = "total_biaya", nullable = false)
    private BigDecimal totalBiaya;

    @Column(name = "status", nullable = false)
    private String status;

    public Rental() {
    }

    public int getId() {
        return id;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public void setPelanggan(Pelanggan pelanggan) {
        this.pelanggan = pelanggan;
    }

    public String getJenisPS() {
        return jenisPS;
    }

    public void setJenisPS(String jenisPS) {
        this.jenisPS = jenisPS;
    }

    public String getKodeKonsol() {
        return kodeKonsol;
    }

    public void setKodeKonsol(String kodeKonsol) {
        this.kodeKonsol = kodeKonsol;
    }

    public int getDurasi() {
        return durasi;
    }

    public void setDurasi(int durasi) {
        this.durasi = durasi;
    }

    public BigDecimal getTarifPerJam() {
        return tarifPerJam;
    }

    public void setTarifPerJam(BigDecimal tarifPerJam) {
        this.tarifPerJam = tarifPerJam;
    }

    public BigDecimal getTotalBiaya() {
        return totalBiaya;
    }

    public void setTotalBiaya(BigDecimal totalBiaya) {
        this.totalBiaya = totalBiaya;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
