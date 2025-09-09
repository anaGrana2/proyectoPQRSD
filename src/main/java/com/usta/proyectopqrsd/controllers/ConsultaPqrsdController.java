package com.usta.proyectopqrsd.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.usta.proyectopqrsd.entities.PqrsdEntity;
import com.usta.proyectopqrsd.enums.TipoPqrsd;
import com.usta.proyectopqrsd.models.services.PqrsdHistorialEstadoService;
import com.usta.proyectopqrsd.models.services.PqrsdMensajeService;
import com.usta.proyectopqrsd.models.services.PqrsdService;
import com.usta.proyectopqrsd.models.services.RespuestaService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ConsultaPqrsdController {

    private final PqrsdService pqrsdService;
    private final PqrsdHistorialEstadoService historialEstadoService;
    private final RespuestaService respuestaService;
    private final PqrsdMensajeService mensajeService;

    // --- FORMULARIO de búsqueda inicial
    @GetMapping("/consultarPqrsd")
    public String mostrarFormulario() {
        return "ciudadanoPqrsd/consultaPqrsd";
    }

    // --- POST de búsqueda por radicado/identificación
    @PostMapping("/consulta")
    public String consultarPqrsd(
            @RequestParam String radicado,
            @RequestParam(required = false) String identificacion,
            @RequestParam(defaultValue = "false") boolean anonimo,
            RedirectAttributes redirectAttributes,
            Model model) {

        try {
            PqrsdEntity pqrsd = pqrsdService.consultarPqrsd(radicado, identificacion, anonimo);
            model.addAttribute("pqrsd", pqrsd);

            // historial
            model.addAttribute("historial", historialEstadoService.obtenerHistorialPorPqrsd(pqrsd.getIdPqrsd()));

            // respuestas
            model.addAttribute("respuestas", respuestaService.obtenerRespuestasPorPqrsd(pqrsd.getIdPqrsd()));

            // mensajes (chat)
            model.addAttribute("mensajes", mensajeService.obtenerMensajesPorPqrsd(pqrsd.getIdPqrsd()));

            // funcionario asociado
            if (pqrsd.getFuncionario() != null) {
                model.addAttribute("funcionario", pqrsd.getFuncionario());
            }

            model.addAttribute("tiposPqrsd", TipoPqrsd.getDisplayNames());
            return "ciudadanoPqrsd/verInformacionPqrsd";

        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/consultarPqrsd";
        }
    }

    // --- POST para enviar mensaje de chat
    @PostMapping("/pqrsd/{id}/mensaje")
    public String enviarMensaje(
            @PathVariable Long id,
            @RequestParam(required = false) String contenido,
            @RequestParam(required = false) Long funcionarioId,
            @RequestParam(required = false) MultipartFile archivo,
            RedirectAttributes redirectAttributes) {

        try {
            if ((archivo == null || archivo.isEmpty()) && (contenido == null || contenido.trim().isEmpty())) {
                redirectAttributes.addFlashAttribute("warning", "El mensaje está vacío");
                return "redirect:/pqrsd/" + id + "/detalle";
            }

            if (archivo != null && !archivo.isEmpty()) {
                mensajeService.crearMensajeAdjunto(id, funcionarioId, archivo, contenido);
            } else {
                mensajeService.crearMensajeTexto(id, funcionarioId, contenido.trim());
            }

            return "redirect:/pqrsd/" + id + "/detalle";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error al enviar mensaje: " + e.getMessage());
            return "redirect:/pqrsd/" + id + "/detalle";
        }
    }

    // --- GET detalle de PQRSD
    @GetMapping("/pqrsd/{id}/detalle")
    public String verDetallePqrsd(@PathVariable Long id, Model model) {
        PqrsdEntity pqrsd = pqrsdService.findById(id);
        if (pqrsd == null) {
            throw new RuntimeException("No se encontró la PQRSD");
        }

        model.addAttribute("pqrsd", pqrsd);
        model.addAttribute("historial", historialEstadoService.obtenerHistorialPorPqrsd(id));
        model.addAttribute("respuestas", respuestaService.obtenerRespuestasPorPqrsd(id));
        model.addAttribute("mensajes", mensajeService.obtenerMensajesPorPqrsd(id));

        // Funcionario asociado
        if (pqrsd.getFuncionario() != null) {
            model.addAttribute("funcionario", pqrsd.getFuncionario());
        }

        return "ciudadanoPqrsd/verInformacionPqrsd";
    }
}