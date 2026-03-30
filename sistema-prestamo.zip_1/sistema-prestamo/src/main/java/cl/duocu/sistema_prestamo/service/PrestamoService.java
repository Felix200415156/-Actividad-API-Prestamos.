package cl.duocu.sistema_prestamo.service;

import cl.duocu.sistema_prestamo.model.Prestamo;
import cl.duocu.sistema_prestamo.repository.PrestamoRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;



@Service

public class PrestamoService {
       
    private final PrestamoRepository prestamoRepository;


   
    public PrestamoService(PrestamoRepository prestamoRepository) {
        this.prestamoRepository = prestamoRepository;
    }
   

    public Prestamo guardarPrestamo(Prestamo prestamo) {
        //verificar el cdigo del libro
         if (prestamo.getCodigoLibro() == null || prestamo.getCodigoLibro().isEmpty()) {
        throw new RuntimeException("Error: El codigo del libro no puede estar vacio");
    }

    if (prestamo.getDiaPrestamo() > 30) {
        throw new RuntimeException("Error: El plazo de el prestamo excede los 30 dias");
    }
  
    if (prestamo.getRutUsuario() == null || prestamo.getRutUsuario().length() < 8) {
        throw new RuntimeException("Error: El RUT ingresado no es valido");
    }

    prestamo.setFechaInicio(LocalDate.now());
  
    return prestamoRepository.save(prestamo);
}


    public List<Prestamo> obtenerPrestamos() {
        return prestamoRepository.findAll(); 
    }

  
    public Optional<Prestamo> obtenerPrestamoPorId(Long id) {
        return prestamoRepository.findById(id);
    }



    public Prestamo actualizarPrestamo(Long id, Prestamo prestamoActualizado) {
        
        Optional<Prestamo> prestamoExistente = prestamoRepository.findById(id);

        if (prestamoExistente.isPresent()) {
           
            Prestamo prestamo = prestamoExistente.get();
            prestamo.setCodigoLibro(prestamoActualizado.getCodigoLibro());
            prestamo.setRutUsuario(prestamoActualizado.getRutUsuario());
            prestamo.setDiaPrestamo(prestamoActualizado.getDiaPrestamo());
            prestamo.setFechaInicio(prestamoActualizado.getFechaInicio());
           
            return prestamoRepository.save(prestamo);
        } else {
            return null;
        }
    }

   
    public boolean eliminarPrestamo(Long id) {
        if (prestamoRepository.existsById(id)) {
            prestamoRepository.deleteById(id);
            return true; 
        } else {
            return false; 
        }
    }



}
