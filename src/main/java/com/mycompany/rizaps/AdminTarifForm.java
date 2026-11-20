package com.mycompany.rizaps;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class AdminTarifForm extends javax.swing.JFrame {

    private final TarifDAO tarifDAO;

    private JComboBox<String> pilihanPS;
    private JTextField inputTarif;

    private List<TarifPS> daftarTarif;

    public AdminTarifForm(TarifDAO tarifDAO) {

        this.tarifDAO = tarifDAO;

        // Pengaturan JFrame
        setTitle("Pengaturan Tarif Rental PS");
        setSize(400, 250);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Membuat panel
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // Membuat komponen
        JLabel labelJudul = new JLabel("Pengaturan Tarif Rental PS");
        JLabel labelPS = new JLabel("Pilih PlayStation:");
        JLabel labelTarif = new JLabel("Tarif per Jam:");

        pilihanPS = new JComboBox<>(
            new String[]{"PS3", "PS4", "PS5"}
        );

        inputTarif = new JTextField();

        JButton tombolSimpan = new JButton("Simpan Tarif");

        // Memasukkan komponen ke panel
        panel.add(labelJudul);
        panel.add(new JLabel(""));

        panel.add(labelPS);
        panel.add(pilihanPS);

        panel.add(labelTarif);
        panel.add(inputTarif);

        panel.add(new JLabel(""));
        panel.add(tombolSimpan);

        add(panel);

        // Ketika pilihan PS berubah
        pilihanPS.addActionListener(e -> tampilkanTarif());

        // Ketika tombol simpan ditekan
        tombolSimpan.addActionListener(e -> simpanTarif());

        // Mengambil data tarif dari database
        muatTarif();
    }

    // Mengambil semua tarif dari database
    private void muatTarif() {

        try {

            daftarTarif = tarifDAO.ambilSemuaTarif();

            tampilkanTarif();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Gagal mengambil data tarif: " + e.getMessage()
            );
        }
    }

    // Menampilkan tarif sesuai jenis PS
    private void tampilkanTarif() {

        String jenis = (String) pilihanPS.getSelectedItem();

        if (jenis == null || daftarTarif == null) {
            return;
        }

        for (TarifPS tarif : daftarTarif) {

            if (tarif.getJenisPS().equals(jenis)) {

                inputTarif.setText(
                    tarif.getTarifPerJam().toPlainString()
                );

                return;
            }
        }

        inputTarif.setText("");
    }

    // Menyimpan perubahan tarif
    private void simpanTarif() {

        try {

            String jenis = (String) pilihanPS.getSelectedItem();

            BigDecimal tarifBaru = new BigDecimal(
                inputTarif.getText().trim()
            );

            for (TarifPS tarif : daftarTarif) {

                if (tarif.getJenisPS().equals(jenis)) {

                    tarifDAO.ubahTarif(
                        tarif.getId(),
                        tarifBaru
                    );

                    JOptionPane.showMessageDialog(
                        this,
                        "Tarif " + jenis + " berhasil diperbarui!"
                    );

                    muatTarif();

                    return;
                }
            }

            JOptionPane.showMessageDialog(
                this,
                "Data tarif tidak ditemukan!"
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Masukkan tarif dalam bentuk angka!"
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Gagal menyimpan tarif: " + e.getMessage()
            );
        }
    }
}