package id.ac.uniska.pbo2.siperpus.view;

import com.formdev.flatlaf.FlatLaf;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.util.Validator;
import java.awt.Color;
import java.awt.Window;
import javax.swing.JTextField;

/** Dialog modal untuk menambah atau mengubah data anggota. */
public class DialogAnggota extends javax.swing.JDialog {

    private final int id;
    private Anggota hasil; // tetap null jika dibatalkan

    /** @param awal anggota yang diubah atau isian sebelumnya, null untuk form kosong */
    public DialogAnggota(Window pemilik, String judul, Anggota awal) {
        super(pemilik, judul, ModalityType.APPLICATION_MODAL);
        initComponents();
        id = awal == null ? 0 : awal.id();

        if (awal != null) {
            npmField.setText(awal.npm());
            namaField.setText(awal.nama());
            prodiField.setText(awal.prodi());
            emailField.setText(awal.email() == null ? "" : awal.email());
        }
        npmField.putClientProperty("JTextField.placeholderText", "10 digit angka");
        emailField.putClientProperty("JTextField.placeholderText", "Opsional");
        pesanLabel.putClientProperty("FlatLaf.styleClass", "small");
        pesanLabel.setForeground(FlatLaf.isLafDark()
                ? new Color(0xFF8A80) : new Color(0xC62828));
        getRootPane().setDefaultButton(simpanButton);
        pack();
        setLocationRelativeTo(pemilik);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        formPanel = new javax.swing.JPanel();
        labelPanel = new javax.swing.JPanel();
        npmLabel = new javax.swing.JLabel();
        namaLabel = new javax.swing.JLabel();
        prodiLabel = new javax.swing.JLabel();
        emailLabel = new javax.swing.JLabel();
        isianPanel = new javax.swing.JPanel();
        npmField = new javax.swing.JTextField();
        namaField = new javax.swing.JTextField();
        prodiField = new javax.swing.JTextField();
        emailField = new javax.swing.JTextField();
        bawahPanel = new javax.swing.JPanel();
        pesanLabel = new javax.swing.JLabel();
        tombolPanel = new javax.swing.JPanel();
        batalButton = new javax.swing.JButton();
        simpanButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        formPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 8, 16));
        formPanel.setLayout(new java.awt.BorderLayout(12, 0));

        labelPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 8));

        npmLabel.setLabelFor(npmField);
        npmLabel.setText("NPM");
        labelPanel.add(npmLabel);

        namaLabel.setLabelFor(namaField);
        namaLabel.setText("Nama");
        labelPanel.add(namaLabel);

        prodiLabel.setLabelFor(prodiField);
        prodiLabel.setText("Prodi");
        labelPanel.add(prodiLabel);

        emailLabel.setLabelFor(emailField);
        emailLabel.setText("Email");
        labelPanel.add(emailLabel);

        formPanel.add(labelPanel, java.awt.BorderLayout.WEST);

        isianPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 8));

        npmField.setColumns(22);
        isianPanel.add(npmField);
        isianPanel.add(namaField);
        isianPanel.add(prodiField);
        isianPanel.add(emailField);

        formPanel.add(isianPanel, java.awt.BorderLayout.CENTER);

        getContentPane().add(formPanel, java.awt.BorderLayout.CENTER);

        bawahPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 16, 12, 16));
        bawahPanel.setLayout(new java.awt.BorderLayout(0, 8));

        pesanLabel.setText(" ");
        bawahPanel.add(pesanLabel, java.awt.BorderLayout.NORTH);

        tombolPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));

        batalButton.setText("Batal");
        batalButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                batalButtonActionPerformed(evt);
            }
        });
        tombolPanel.add(batalButton);

        simpanButton.setText("Simpan");
        simpanButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                simpanButtonActionPerformed(evt);
            }
        });
        tombolPanel.add(simpanButton);

        bawahPanel.add(tombolPanel, java.awt.BorderLayout.SOUTH);

        getContentPane().add(bawahPanel, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void batalButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_batalButtonActionPerformed
        dispose();
    }//GEN-LAST:event_batalButtonActionPerformed

    private void simpanButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_simpanButtonActionPerformed
        simpan();
    }//GEN-LAST:event_simpanButtonActionPerformed

    private void simpan() {
        String npm = npmField.getText().trim();
        String nama = namaField.getText().trim();
        String prodi = prodiField.getText().trim();
        String email = emailField.getText().trim();

        String errNpm = Validator.npm(npm);
        if (errNpm != null) {
            tandai(npmField, errNpm);
            return;
        }
        String errNama = Validator.wajibDiisi(nama, "Nama");
        if (errNama != null) {
            tandai(namaField, errNama);
            return;
        }
        String errProdi = Validator.wajibDiisi(prodi, "Prodi");
        if (errProdi != null) {
            tandai(prodiField, errProdi);
            return;
        }
        String errEmail = Validator.email(email);
        if (errEmail != null) {
            tandai(emailField, errEmail);
            return;
        }

        hasil = new Anggota(id, npm, nama, prodi, email.isEmpty() ? null : email);
        dispose();
    }

    private void tandai(JTextField field, String pesan) {
        pesanLabel.setText(pesan);
        field.requestFocusInWindow();
    }

    /** Menampilkan dialog dan menunggu sampai ditutup. */
    public Anggota tampilkan() {
        setVisible(true);
        return hasil;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton batalButton;
    private javax.swing.JPanel bawahPanel;
    private javax.swing.JTextField emailField;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JPanel isianPanel;
    private javax.swing.JPanel labelPanel;
    private javax.swing.JTextField namaField;
    private javax.swing.JLabel namaLabel;
    private javax.swing.JTextField npmField;
    private javax.swing.JLabel npmLabel;
    private javax.swing.JLabel pesanLabel;
    private javax.swing.JTextField prodiField;
    private javax.swing.JLabel prodiLabel;
    private javax.swing.JButton simpanButton;
    private javax.swing.JPanel tombolPanel;
    // End of variables declaration//GEN-END:variables
}
