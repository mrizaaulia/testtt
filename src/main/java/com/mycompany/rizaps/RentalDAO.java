
package com.mycompany.rizaps;

import java.math.BigDecimal;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

@Repository
public class RentalDAO {

    private final SessionFactory sessionFactory;

    public RentalDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void simpanRental(
            Pelanggan pelanggan,
            String jenisPS,
            String kodeKonsol,
            int durasi) {

        Transaction transaction = null;

        try (Session session = sessionFactory.openSession()) {

            transaction = session.beginTransaction();

            // Mengambil tarif terbaru dari database
            TarifPS tarif = session.createQuery(
                "FROM TarifPS WHERE jenisPS = :jenis",
                TarifPS.class
            )
            .setParameter("jenis", jenisPS)
            .uniqueResult();

            if (tarif == null) {
                throw new RuntimeException("Tarif PS tidak ditemukan!");
            }

            if (durasi <= 0) {
                throw new IllegalArgumentException(
                    "Durasi rental harus lebih dari nol!"
                );
            }

            BigDecimal total = tarif.getTarifPerJam()
                .multiply(BigDecimal.valueOf(durasi));

            // Membuat transaksi rental
            Rental rental = new Rental();
            rental.setPelanggan(pelanggan);
            rental.setJenisPS(jenisPS);
            rental.setKodeKonsol(kodeKonsol);
            rental.setDurasi(durasi);
            rental.setTarifPerJam(tarif.getTarifPerJam());
            rental.setTotalBiaya(total);
            rental.setStatus("Disewa");

            session.persist(rental);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw new RuntimeException(
                "Gagal menyimpan rental: " + e.getMessage(), e
            );
        }
    }
}
