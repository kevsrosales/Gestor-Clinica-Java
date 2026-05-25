package logica;

import java.util.List;
import persistencia.ControladoraPersistencia;

public class Controladora {
    
    ControladoraPersistencia controlPersis = new ControladoraPersistencia();
    
    public List<Paciente> traerPaciente(){
        return controlPersis.traerPacientes();
    }
    
    public boolean existePaciente(String dni){
        List<Paciente> listaPacientes = this.traerPaciente();   
        
        for (Paciente pac : listaPacientes){
            if (pac.getDni().equalsIgnoreCase(dni)){
                return true;
            }
        }
        
        return false;
    }

    public void crearPaciente(Paciente pac1) {
        controlPersis.crearPaciente(pac1);
    }

    public boolean existeMatricula(String matricula) {
        List<Medico> listaMatricula = this.traerMedico();
        
        for (Medico med : listaMatricula){
            if (med.getMatricula().equalsIgnoreCase(matricula)){
                return  true;
            }
        }
        
        return false;
    }

    public List<Medico> traerMedico() {
        return controlPersis.traerMedico();
    }

    public void crearMedico(Medico med1) {
        controlPersis.crearMedico(med1);
    }

    public Paciente traerPaciente(int idDatos) {
        return controlPersis.traerPacientes(idDatos);
    }

    public List<Turno> traerTurno(){
        return controlPersis.traerTurno();
    }

    public void crearTurno(Turno sacarTurno) {
        controlPersis.crearTurno(sacarTurno);
    }

    public Turno traerTurno(int idDatos) {
        return controlPersis.traerTurno(idDatos);
    }

    public void eliminarTurno(int idPac) {
        controlPersis.eliminarTurno(idPac);
    }

    public Paciente traerPacientePorDni(String dni) {
        return controlPersis.traerPacientePorDni(dni);
    }

    public void editarPaciente(Paciente pacEditar) {
        controlPersis.editarPaciente(pacEditar);
    }

    public void eliminarPaciente(int idPac) {
        controlPersis.eliminarPaciente(idPac);
    }
}
