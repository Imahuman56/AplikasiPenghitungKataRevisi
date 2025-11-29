package app;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class MainForm extends javax.swing.JFrame {

    public MainForm() {
        initComponents();
        addLiveCounter();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        txtArea = new javax.swing.JTextArea();
        btnHitung = new javax.swing.JButton();
        lblKata = new javax.swing.JLabel();
        lblKarakter = new javax.swing.JLabel();
        lblKalimat = new javax.swing.JLabel();
        lblParagraf = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        lblHasilCari = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Aplikasi Penghitung Kata");

        txtArea.setColumns(20);
        txtArea.setRows(5);
        jScrollPane1.setViewportView(txtArea);

        btnHitung.setText("Hitung");
        btnHitung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHitungActionPerformed(evt);
            }
        });

        lblKata.setText("Jumlah Kata: 0");
        lblKarakter.setText("Jumlah Karakter: 0");
        lblKalimat.setText("Jumlah Kalimat: 0");
        lblParagraf.setText("Jumlah Paragraf: 0");

        jLabel1.setText("Cari Kata:");

        txtCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                hitungCari();
            }
        });

        lblHasilCari.setText("Kemunculan Kata: 0");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnHitung)
                        .addGap(39, 39, 39)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblHasilCari)
                        .addGap(0, 41, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblKarakter)
                            .addComponent(lblKata)
                            .addComponent(lblKalimat)
                            .addComponent(lblParagraf))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnHitung)
                    .addComponent(jLabel1)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblHasilCari))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblKata)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblKarakter)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblKalimat)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblParagraf)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        pack();
    }

    private void btnHitungActionPerformed(java.awt.event.ActionEvent evt) {
        hitungSemua();
    }

    private void addLiveCounter() {
        txtArea.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { hitungSemua(); }
            public void removeUpdate(DocumentEvent e) { hitungSemua(); }
            public void changedUpdate(DocumentEvent e) { hitungSemua(); }
        });
    }

    private void hitungSemua() {
        String teks = txtArea.getText().trim();

        int kata = (teks.isEmpty()) ? 0 : teks.split("\s+").length;
        int karakter = teks.length();
        String[] kalimatArr = teks.split("[.!?]+");
        int kalimat = teks.isEmpty() ? 0 : kalimatArr.length;
        String[] paragrafArr = teks.split("\n+");
        int paragraf = teks.isEmpty() ? 0 : paragrafArr.length;

        lblKata.setText("Jumlah Kata: " + kata);
        lblKarakter.setText("Jumlah Karakter: " + karakter);
        lblKalimat.setText("Jumlah Kalimat: " + kalimat);
        lblParagraf.setText("Jumlah Paragraf: " + paragraf);

        hitungCari();
    }

    private void hitungCari() {
        String teks = txtArea.getText().toLowerCase();
        String cari = txtCari.getText().toLowerCase().trim();

        if (cari.isEmpty()) {
            lblHasilCari.setText("Kemunculan Kata: 0");
            return;
        }

        int count = 0;
        String[] kataArr = teks.split("\s+");

        for (String k : kataArr) {
            if (k.equals(cari)) count++;
        }

        lblHasilCari.setText("Kemunculan Kata: " + count);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainForm().setVisible(true);
            }
        });
    }

    private javax.swing.JButton btnHitung;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblHasilCari;
    private javax.swing.JLabel lblKarakter;
    private javax.swing.JLabel lblKalimat;
    private javax.swing.JLabel lblKata;
    private javax.swing.JLabel lblParagraf;
    private javax.swing.JTextArea txtArea;
    private javax.swing.JTextField txtCari;
}
