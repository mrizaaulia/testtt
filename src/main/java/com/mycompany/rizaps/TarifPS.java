package com.mycompany.rizaps;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "tarif_ps")
public class TarifPS {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "jenis_ps", nullable = false, unique = true)
    private String jenisPS;

    @Column(name = "tarif_per_jam", nullable = false)
    private BigDecimal tarifPerJam;

    public TarifPS() {
    }

    public int getId() {
        return id;
    }

    public String getJenisPS() {
        return jenisPS;
    }

    public void setJenisPS(String jenisPS) {
        this.jenisPS = jenisPS;
    }

    public BigDecimal getTarifPerJam() {
        return tarifPerJam;
    }

    public void setTarifPerJam(BigDecimal tarifPerJam) {
        this.tarifPerJam = tarifPerJam;
    }
}