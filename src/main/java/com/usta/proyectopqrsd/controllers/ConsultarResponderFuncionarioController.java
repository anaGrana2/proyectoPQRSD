package com.usta.proyectopqrsd.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.usta.proyectopqrsd.entities.PqrsdEntity;
import com.usta.proyectopqrsd.entities.RespuestaEntity;
import com.usta.proyectopqrsd.enums.EstadoPqrsd;
import com.usta.proyectopqrsd.enums.TipoPqrsd;
import com.usta.proyectopqrsd.models.services.PqrsdHistorialEstadoService;
import com.usta.proyectopqrsd.models.services.PqrsdMensajeService;
import com.usta.proyectopqrsd.models.services.PqrsdService;
import com.usta.proyectopqrsd.models.services.RespuestaService;

@Controller
@RequestMapping("/funcionario/pqrsd")
public class ConsultarResponderFuncionarioController {

    private final PqrsdService pqrsdService;
    private final PqrsdHistorialEstadoService historialEstadoService;
    private final RespuestaService respuestaService;
    private final PqrsdMensajeService mensajeService;

    public ConsultarResponderFuncionarioController(PqrsdService pqrsdService,
                                                   PqrsdHistorialEstadoService historialEstadoService,
                                                   RespuestaService respuestaService,
                                                   PqrsdMensajeService mensajeService) {
        this.pqrsdService = pqrsdService;
        this.historialEstadoService = historialEstadoService;
        this.respuestaService = respuestaService;
        this.mensajeService = mensajeService;
    }

    // Mostrar detalle de PQRSD y respuestas
    @GetMapping("/{id}/detalle")
    public String verDetallePqrsdFuncionario(@PathVariable Long id, Model model) {
        PqrsdEntity pqrsd = pqrsdService.findById(id);
        if (pqrsd == null) {
            throw new RuntimeException("No se encontró la PQRSD");
        }

        List<RespuestaEntity> respuestas = respuestaService.listarRespuestasPorPqrsd(pqrsd);

        model.addAttribute("pqrsd", pqrsd);
        model.addAttribute("historial", historialEstadoService.obtenerHistorialPorPqrsd(id));
        model.addAttribute("respuestas", respuestas);
        model.addAttribute("mensajes", mensajeService.obtenerMensajesPorPqrsd(id));

        if (pqrsd.getFuncionario() != null) {
            model.addAttribute("funcionario", pqrsd.getFuncionario());
        }
        
        model.addAttribute("tiposPqrsd", TipoPqrsd.getDisplayNames());
        model.addAttribute("estadosPqrsd", EstadoPqrsd.getDisplayNames());
        return "funcionarioRespuesta/respuestaPqrsd"; // Vista única combinada
    }

    // Registrar nueva respuesta
    @PostMapping("/{id}/respuesta/registrar")
public String registrarRespuesta(@PathVariable Long id,
                                 @RequestParam String texto,
                                 @RequestParam(defaultValue = "false") Boolean esFinal,
                                 @RequestParam(required = false) MultipartFile archivo) throws Exception {
    PqrsdEntity pqrsd = pqrsdService.findById(id);
    if (pqrsd == null) {
        throw new RuntimeException("No se encontró la PQRSD");
    }

    Long idFuncionario;

    // ---- MODO HÍBRIDO TEMPORAL ----
    // Aquí normalmente obtendrías el funcionario logueado de la sesión.
    // Mientras no haya login, usamos el ID fijo 4.
    idFuncionario = 4L;

    // registrar respuesta
    respuestaService.registrarRespuesta(pqrsd, idFuncionario, texto, esFinal, archivo);

    return "redirect:/funcionario/pqrsd/" + id + "/detalle";
}
@PostMapping("/{id}/mensaje/registrar")
public String registrarMensaje(@PathVariable Long id,
                               @RequestParam(required = false) String contenido,
                               @RequestParam(required = false) MultipartFile archivo) throws Exception {
    PqrsdEntity pqrsd = pqrsdService.findById(id);
    if (pqrsd == null) throw new RuntimeException("PQRSD no encontrada");

    Long idFuncionario = 4L; // temporal, reemplazar por funcionario logueado

    if (archivo != null && !archivo.isEmpty()) {
        mensajeService.crearMensajeAdjunto(id, idFuncionario, archivo, contenido);
    } else if (contenido != null && !contenido.isBlank()) {
        mensajeService.crearMensajeTexto(id, idFuncionario, contenido);
    }

    return "redirect:/funcionario/pqrsd/" + id + "/detalle";
}

@PostMapping("/{id}/estado/actualizar")
public String actualizarEstado(@PathVariable Long id,
                               @RequestParam EstadoPqrsd nuevoEstado,
                               @RequestParam(required = false) String comentario) {

    PqrsdEntity pqrsd = pqrsdService.findById(id);
    if (pqrsd == null) throw new RuntimeException("PQRSD no encontrada");

    Long idFuncionario = 4L; // temporal, reemplazar con login real

    pqrsdService.actualizarEstado(pqrsd, nuevoEstado, idFuncionario, comentario);

    return "redirect:/funcionario/pqrsd/" + id + "/detalle";
}
}