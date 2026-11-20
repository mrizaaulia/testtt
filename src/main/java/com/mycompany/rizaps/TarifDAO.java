package com.mycompany.rizaps;

import java.math.BigDecimal;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

@Repository
public class TarifDAO {

    private final SessionFactory sessionFactory;

    public TarifDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    // Mengambil semua data tarif
    public List<TarifPS> ambilSemuaTarif() {
        try (Session session = sessionFactory.openSession()) {

            return session.createQuery(
                "FROM TarifPS ORDER BY jenisPS",
                TarifPS.class
            ).list();
        }
    }

    // Mengubah tarif berdasarkan ID
    public void ubahTarif(int id, BigDecimal tarifBaru) {

        Transaction transaction = null;

        try (Session session = sessionFactory.openSession()) {

            transaction = session.beginTransaction();

            TarifPS tarif = session.get(TarifPS.class, id);

            if (tarif == null) {
                throw new RuntimeException("Data tarif tidak ditemukan!");
            }

            if (tarifBaru == null ||
                tarifBaru.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException(
                    "Tarif harus lebih dari nol!"
                );
            }

            tarif.setTarifPerJam(tarifBaru);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw new RuntimeException(
                "Gagal mengubah tarif: " + e.getMessage(), e
            );
        }
    }
}