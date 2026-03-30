package cl.duocu.sistema_prestamo.controller;

import cl.duocu.sistema_prestamo.model.Prestamo;
import cl.duocu.sistema_prestamo.service.PrestamoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List; 
import java.util.Optional;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    } 

    //create con POST 
    @PostMapping
    public ResponseEntity<?> createPrestamo(@RequestBody Prestamo prestamo) {
    try {
        Prestamo nuevo = prestamoService.guardarPrestamo(prestamo);
        return ResponseEntity.status(201).body(nuevo); 
    } catch (RuntimeException e) {
        return ResponseEntity.status(400).body(e.getMessage()); 
    }
    } 
   
     
    @GetMapping
    public ResponseEntity<List<Prestamo>> getAllPrestamos() {
    return ResponseEntity.ok(prestamoService.obtenerPrestamos());
    }




    @GetMapping("/{id}")
    public ResponseEntity<?> getPrestamoById(@PathVariable Long id) {
    Optional<Prestamo> prestamo = prestamoService.obtenerPrestamoPorId(id);

    if (prestamo.isPresent()) {
        return ResponseEntity.ok(prestamo.get()); 
    } else {
        return ResponseEntity
                .status(404)
                .body("El préstamo no existe."); 
    }
    }

    
    public ResponseEntity<Prestamo> updatePrestamo(@PathVariable Long id, @RequestBody Prestamo prestamoActualizado) {
        Prestamo prestamo = prestamoService.actualizarPrestamo(id, prestamoActualizado);
        if (prestamo != null) {
            return ResponseEntity.ok(prestamoActualizado);
        } else {
            return ResponseEntity.notFound().build(); 
        }

    }

   @DeleteMapping("/{id}")
   public ResponseEntity<Void> deletePrestamo(@PathVariable Long id) {
       boolean eliminado = prestamoService.eliminarPrestamo(id);
       if (eliminado) {
           return ResponseEntity.noContent().build(); 
       } else {
           return ResponseEntity.notFound().build(); 
       }    
    }


}
