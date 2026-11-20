
package com.mycompany.rizaps;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

@Repository
public class PelangganDAO {

    private final SessionFactory sessionFactory;

    public PelangganDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Pelanggan simpanPelanggan(
            String nama,
            String noHp,
            String alamat) {

        Transaction transaction = null;

        try (Session session = sessionFactory.openSession()) {

            transaction = session.beginTransaction();

            Pelanggan pelanggan = new Pelanggan();
            pelanggan.setNama(nama);
            pelanggan.setNoHp(noHp);
            pelanggan.setAlamat(alamat);

            session.persist(pelanggan);

            transaction.commit();

            return pelanggan;

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw new RuntimeException(
                "Gagal menyimpan pelanggan: " + e.getMessage(), e
            );
        }
    }
}
