package taser.Others;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Timer;

public class Team extends javax.swing.JInternalFrame implements ActionListener {

    private final Timer tmr;
    private int c;

    public Team() {
        initComponents();
        tmr = new Timer(1000, this);
        tmr.start();
        c = 0;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == tmr) {
            c = (c + 1) % 8;
            switch (c) {
                //Para compiladores Java de 11 hacia abajo, lambda desde 12.
                case 0:
                    lblSelect.setForeground(Color.RED);
                    break;
                case 1:
                    lblSelect.setForeground(Color.YELLOW);
                    break;
                case 2:
                    lblSelect.setForeground(Color.BLUE);
                    break;
                case 3:
                    lblSelect.setForeground(Color.PINK);
                    break;
                case 4:
                    lblSelect.setForeground(Color.ORANGE);
                    break;
                case 5:
                    lblSelect.setForeground(Color.GREEN);
                    break;
                case 6:
                    lblSelect.setForeground(Color.CYAN);
                    break;
                default:
                    break;
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        lblSelect = new javax.swing.JLabel();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Conoce al equipo");
        setAutoscrolls(true);
        setPreferredSize(new java.awt.Dimension(400, 500));

        jScrollPane1.setPreferredSize(new java.awt.Dimension(500, 500));

        jPanel1.setPreferredSize(new java.awt.Dimension(400, 1000));

        lblSelect.setFont(new java.awt.Font("Tahoma", 3, 24)); // NOI18N
        lblSelect.setText("Equipo de desarrollo");
        lblSelect.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblSelectMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addComponent(lblSelect)
                .addContainerGap(91, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(73, 73, 73)
                .addComponent(lblSelect)
                .addContainerGap(898, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(jPanel1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lblSelectMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblSelectMouseClicked

        dispose();
        DinosaurGame game = new DinosaurGame();
        game.setVisible(true);
    }//GEN-LAST:event_lblSelectMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblSelect;
    // End of variables declaration//GEN-END:variables
}
