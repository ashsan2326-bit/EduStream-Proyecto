
package vista;

import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Curso;
import modelo.Estudiante;
import negocio.EstudianteNegocio;
import negocio.InscripcionDuplicadaException;

public class CursosEstudianteFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CursosEstudianteFrame.class.getName());

   
   
   private Estudiante estudiante;
private final EstudianteNegocio estudianteNegocio =
        new EstudianteNegocio();

public CursosEstudianteFrame() {
    initComponents();
}

public CursosEstudianteFrame(Estudiante estudiante) {
    this();
    this.estudiante = estudiante;
    setLocationRelativeTo(null);

    lblBienvenida.setText("Bienvenido, " + estudiante.getNombre());
    cargarCursos();
}

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jColorChooser1 = new javax.swing.JColorChooser();
        lblBienvenida = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblCursos = new javax.swing.JTable();
        btnInscribirse = new javax.swing.JButton();
        btnMisInscripciones = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JButton();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        jColorChooser1.setBackground(new java.awt.Color(255, 255, 255));

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblBienvenida.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        lblBienvenida.setText("Bienvenido");
        lblBienvenida.setToolTipText("");

        tblCursos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane3.setViewportView(tblCursos);

        btnInscribirse.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnInscribirse.setText("Inscribirse");
        btnInscribirse.addActionListener(this::btnInscribirseActionPerformed);

        btnMisInscripciones.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnMisInscripciones.setText("Mis Inscripciones");
        btnMisInscripciones.addActionListener(this::btnMisInscripcionesActionPerformed);

        btnCerrarSesion.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnCerrarSesion.setText("Cerrar Sesión");
        btnCerrarSesion.addActionListener(this::btnCerrarSesionActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 626, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblBienvenida, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnInscribirse, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(41, 41, 41)
                        .addComponent(btnMisInscripciones, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCerrarSesion)
                        .addGap(63, 63, 63))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(lblBienvenida, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 376, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnMisInscripciones, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnInscribirse, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCerrarSesion))
                .addContainerGap(47, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnInscribirseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInscribirseActionPerformed
        int filaSeleccionada = tblCursos.getSelectedRow();

if (filaSeleccionada == -1) {
    JOptionPane.showMessageDialog(
            this,
            "Selecciona un curso de la tabla."
    );
    return;
}

int idCurso = ((Number) tblCursos
        .getValueAt(filaSeleccionada, 0)).intValue();

try {
    boolean guardada = estudianteNegocio.inscribirse(
            estudiante.getId(),
            idCurso
    );

    if (guardada) {
        JOptionPane.showMessageDialog(
                this,
                "La inscripción fue guardada."
        );
         cargarCursos();
    } else {
        JOptionPane.showMessageDialog(
                this,
                "No se pudo guardar la inscripción."
        );
    }

} catch (InscripcionDuplicadaException e) {
    JOptionPane.showMessageDialog(this, e.getMessage());

} catch (IllegalArgumentException e) {
    JOptionPane.showMessageDialog(this, e.getMessage());

} catch (SQLException e) {
    JOptionPane.showMessageDialog(
            this,
            "Error al guardar en MySQL: " + e.getMessage()
    );
   
}
  
    }//GEN-LAST:event_btnInscribirseActionPerformed

    private void btnMisInscripcionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMisInscripcionesActionPerformed
         {
    new MisInscripcionesFrame(estudiante).setVisible(true);
}
    }//GEN-LAST:event_btnMisInscripcionesActionPerformed

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesionActionPerformed
       Object[] opciones = {"Sí", "No"};

int opcion = JOptionPane.showOptionDialog(
        this,
        "¿Deseas cerrar sesión?",
        "Cerrar sesión",
        JOptionPane.DEFAULT_OPTION,
        JOptionPane.QUESTION_MESSAGE,
        null,
        opciones,
        opciones[1] // Deja "No" seleccionado inicialmente
);

if (opcion == 0) { // "Sí"
    new LoginFrame().setVisible(true);
    dispose();
}
    }//GEN-LAST:event_btnCerrarSesionActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new CursosEstudianteFrame().setVisible(true));
    }
    
    private void cargarCursos() {
    DefaultTableModel modelo =
            (DefaultTableModel) tblCursos.getModel();

    modelo.setColumnIdentifiers(new Object[]{
        "ID", "Curso", "Descripción", "ID Profesor"
    });
    modelo.setRowCount(0);

    try {
        List<Curso> cursos =
                estudianteNegocio.listarCursosDisponibles();

        for (Curso curso : cursos) {
            modelo.addRow(new Object[]{
                curso.getIdCurso(),
                curso.getNombreCurso(),
                curso.getDescripcion(),
                curso.getIdProfesor()
            });
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(
                this,
                "No se pudieron cargar los cursos: " + e.getMessage()
        );
    }
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnInscribirse;
    private javax.swing.JButton btnMisInscripciones;
    private javax.swing.JColorChooser jColorChooser1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JLabel lblBienvenida;
    private javax.swing.JTable tblCursos;
    // End of variables declaration//GEN-END:variables
}
