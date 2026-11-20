package com.mycompany.rizaps;

import javax.swing.SwingUtilities;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TestAdminTarif {

    private static AnnotationConfigApplicationContext context;

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                context = new AnnotationConfigApplicationContext(
                    SpringConfig.class
                );

                TarifDAO tarifDAO = context.getBean(TarifDAO.class);

                AdminTarifForm form = new AdminTarifForm(tarifDAO);

                form.setVisible(true);

            } catch (Exception e) {

                e.printStackTrace();

                javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Gagal membuka form: " + e.getMessage()
                );
            }
        });
    }
}