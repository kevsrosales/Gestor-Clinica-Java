package persistencia;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import logica.Medico;
import logica.Paciente;
import logica.Turno;

public class ControladoraPersistencia {
    
    MedicoJpaController medicoJpa;
    PacienteJpaController pacienteJpa;
    TurnoJpaController turnoJpa;
    
    public ControladoraPersistencia(){
        try {
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("ClinicaPU");
            
            pacienteJpa = new PacienteJpaController(emf);
            medicoJpa = new MedicoJpaController(emf);
            turnoJpa = new TurnoJpaController(emf);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Error Fatal: No se pudo conectar a la base de datos.\nPor favor, verifique que XAMPP (MySQL) esté encendido.", "Error de Conexión", javax.swing.JOptionPane.ERROR_MESSAGE);
            
            System.exit(0);
        }
    }
    
    public List<Paciente> traerPacientes(){
        return pacienteJpa.findPacienteEntities();
    }

    public void crearPaciente(Paciente pac1) {
        pacienteJpa.create(pac1);
    }

    public List<Medico> traerMedico() {
        return medicoJpa.findMedicoEntities();
    }

    public void crearMedico(Medico med1) {
        medicoJpa.create(med1);
    }

    public Paciente traerPacientes(int idDatos) {
        return pacienteJpa.findPaciente(idDatos);
    }

    public List<Turno> traerTurno() {
        return turnoJpa.findTurnoEntities();
    }

    public void crearTurno(Turno sacarTurno) {
        turnoJpa.create(sacarTurno);
    }

    public Turno traerTurno(int idDatos) {
        return turnoJpa.findTurno(idDatos);
    }

    public void eliminarTurno(int idPac) {
        try {
            turnoJpa.destroy(idPac);
        } catch (Exception ex) {
            System.out.println("Error al intentar eliminar el turno: " + ex.getMessage());
        }
    }

    public Paciente traerPacientePorDni(String dni) {
        return pacienteJpa.findPacienteByDni(dni);
    }

    public void editarPaciente(Paciente pacEditar) {
        try {
            pacienteJpa.edit(pacEditar);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void eliminarPaciente(int idPac) {
        try {
            pacienteJpa.destroy(idPac);
        } catch (Exception ex) {
            System.out.println("Error al intentar eliminar el paciente: " + ex.getMessage());
        }
    }
}
