package igu;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import logica.Controladora;
import logica.Paciente;
import logica.Turno;

public class SistemaDeTurno extends javax.swing.JFrame {
    
    Controladora control = new Controladora();

    public SistemaDeTurno() {
        initComponents();
        cargarTabla();
    }
    
    private void cargarTabla(){
        DefaultTableModel modeloTabla = new DefaultTableModel(){
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        
        String titulosString[] = {"ID", "Nombre", "Apellido", "DNI", "Telefono", "Fecha De Nacimiento"};
        modeloTabla.setColumnIdentifiers(titulosString);
        
        List<Paciente> listaPaciente = control.traerPaciente();
        
        for (Paciente pac : listaPaciente) {
            if (pac.isActivo()) { 
                Object[] objeto = {pac.getIdPaciente(), pac.getNombre(), pac.getApellido(), pac.getDni(), 
                    pac.getTelefono(), pac.getFechaNacimiento()};
                modeloTabla.addRow(objeto);
            }
        }
        
        tablaPacientes.setModel(modeloTabla);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaPacientes = new javax.swing.JTable();
        btnSacarTurno = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnListaTurno = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        jLabel1.setText("Sistema de Turnos");

        tablaPacientes.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tablaPacientes);

        btnSacarTurno.setText("Sacar Turno");
        btnSacarTurno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSacarTurnoActionPerformed(evt);
            }
        });

        btnEditar.setText("Editar");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnListaTurno.setText("Lista de Turnos");
        btnListaTurno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListaTurnoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(119, 119, 119)
                .addComponent(btnSacarTurno, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45)
                .addComponent(btnListaTurno, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(53, 53, 53)
                .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 45, Short.MAX_VALUE)
                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(119, Short.MAX_VALUE))
            .addComponent(jScrollPane1)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(291, 291, 291)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSacarTurno)
                    .addComponent(btnListaTurno)
                    .addComponent(btnEditar)
                    .addComponent(btnEliminar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 395, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSacarTurnoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSacarTurnoActionPerformed
        if (tablaPacientes.getRowCount() > 0) {

            if (tablaPacientes.getSelectedRow() != -1) {

                int idPac = Integer.parseInt(String.valueOf(tablaPacientes.getValueAt(tablaPacientes.getSelectedRow(), 0)));

                SacarTurno pantallaSacarTurno = new SacarTurno(idPac);
                pantallaSacarTurno.setVisible(true);
                pantallaSacarTurno.setLocationRelativeTo(null);
                
                this.dispose();
            } else {
                mostrarMensaje("No seleccionó ningún paciente", "Error", "Error al editar");
            }
        } else {
            mostrarMensaje("No hay nada para editar en la tabla", "Error", "Error al editar");
        }
    }//GEN-LAST:event_btnSacarTurnoActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        if (tablaPacientes.getRowCount() > 0){

            if (tablaPacientes.getSelectedRow() != -1){

                int idPac = Integer.parseInt(String.valueOf(tablaPacientes.getValueAt(tablaPacientes.getSelectedRow(), 0)));

                ModificarPaciente pantallaModif = new ModificarPaciente(idPac);
                pantallaModif.setVisible(true);
                pantallaModif.setLocationRelativeTo(null);
            } else {
                mostrarMensaje("No seleccionó ningún paciente", "Error", "Error al modificar");
            }
        } else {
            mostrarMensaje("No hay nada para modificar en la tabla", "Error", "Error al modificar");
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        if (tablaPacientes.getRowCount() > 0){
            
            if (tablaPacientes.getSelectedRow() != -1){
                 
                int idPac = Integer.parseInt(String.valueOf(tablaPacientes.getValueAt(tablaPacientes.getSelectedRow(), 0)));
                
                boolean tieneTurnos = false;
                List<Turno> listaTurno = control.traerTurno();
                for (Turno t : listaTurno){
                    if (t.getPaciente().getIdPaciente() == idPac && t.getEstado().equals("Activo")){
                        tieneTurnos = true;
                        break;
                    }
                }
                
                if (tieneTurnos){
                    JOptionPane.showMessageDialog(this, "No se puede dar de baja al paciente porque tiene turnos pendientes.\n" +
                    "Por favor, cancele o finalice sus turnos primero.", 
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
                } else {
                    int confirmar = javax.swing.JOptionPane.showConfirmDialog(this, 
                    "¿Está seguro que desea dar de baja a este paciente?", 
                    "Confirmar Baja", javax.swing.JOptionPane.YES_NO_OPTION);
                
                    if (confirmar == javax.swing.JOptionPane.YES_OPTION) {
                        // Traemos al paciente, lo "apagamos" y lo guardamos
                        logica.Paciente pac = control.traerPaciente(idPac);
                        pac.setActivo(false); // <--- LA MAGIA ESTÁ AQUÍ
                        control.editarPaciente(pac);

                        javax.swing.JOptionPane.showMessageDialog(this, "Paciente dado de baja exitosamente.");
                        cargarTabla();
                    }
                }
                
            } else {
                mostrarMensaje("No selecciono ningun paciente", "Error", "Error al intentar eliminar");
            }
        } else {
            mostrarMensaje("No hay nada para eliminar en la tabla", "Error", "Error al intentar eliminar");
        }  
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnListaTurnoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListaTurnoActionPerformed
        ListaTurno pantallaListaTurno = new ListaTurno();
        pantallaListaTurno.setVisible(true);
        pantallaListaTurno.setLocationRelativeTo(null);
    }//GEN-LAST:event_btnListaTurnoActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new SistemaDeTurno().setVisible(true);
            }
        });
    }
    
    public void mostrarMensaje(String mensaje, String tipo, String titulo){
        javax.swing.JOptionPane optionPane = new javax.swing.JOptionPane(mensaje);
        if (tipo.equals("Info")){
            optionPane.setMessageType(javax.swing.JOptionPane.INFORMATION_MESSAGE);
        } else if (tipo.equals("Error")){
            optionPane.setMessageType(javax.swing.JOptionPane.ERROR_MESSAGE);
        }
        javax.swing.JDialog dialog = optionPane.createDialog(titulo);
        dialog.setAlwaysOnTop(true);
        dialog.setVisible(true);
    }     

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnListaTurno;
    private javax.swing.JButton btnSacarTurno;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaPacientes;
    // End of variables declaration//GEN-END:variables
}
