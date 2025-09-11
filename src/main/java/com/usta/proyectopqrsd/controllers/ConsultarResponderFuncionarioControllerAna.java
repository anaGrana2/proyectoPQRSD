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

/**
 * Controller responsible for handling requests related to PQRSD 
 * (Petitions, Complaints, Claims, Suggestions, and Denunciations) 
 * from the perspective of a government employee ("funcionario").
 *
 * This controller provides endpoints for:
 * - Viewing PQRSD details
 * - Registering new responses
 * - Sending chat messages
 * - Updating PQRSD status
 *
 * Notes:
 * - Currently, the logged-in funcionario is hardcoded with ID = 2L 
 *   as a temporary solution until authentication is implemented.
 * - All views are resolved using Thymeleaf templates.
 */
@Controller
@RequestMapping("/funcionario/pqrsd")
public class ConsultarResponderFuncionarioControllerAna {

    private final PqrsdService pqrsdService;
    private final PqrsdHistorialEstadoService historialEstadoService;
    private final RespuestaService respuestaService;
    private final PqrsdMensajeService mensajeService;

    /**
     * Constructor injection for required services.
     *
     * @param pqrsdService service handling PQRSD main operations
     * @param historialEstadoService service to retrieve PQRSD state history
     * @param respuestaService service to manage responses to PQRSD
     * @param mensajeService service to handle chat messages linked to PQRSD
     */
    public ConsultarResponderFuncionarioControllerAna(PqrsdService pqrsdService,
                                                   PqrsdHistorialEstadoService historialEstadoService,
                                                   RespuestaService respuestaService,
                                                   PqrsdMensajeService mensajeService) {
        this.pqrsdService = pqrsdService;
        this.historialEstadoService = historialEstadoService;
        this.respuestaService = respuestaService;
        this.mensajeService = mensajeService;
    }

    /**
     * Displays the details of a PQRSD, including its history, responses,
     * messages, and assigned funcionario.
     *
     * @param id ID of the PQRSD
     * @param model Spring model to pass attributes to the view
     * @return Thymeleaf view for funcionario to see PQRSD details
     * @throws RuntimeException if the PQRSD is not found
     */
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
        return "funcionarioRespuesta/respuestaPqrsd"; // Unified view for details and responses
    }

    /**
     * Registers a new response to a PQRSD.
     *
     * @param id ID of the PQRSD
     * @param texto response content (text)
     * @param esFinal flag indicating if the response is final
     * @param archivo optional file attached to the response
     * @return redirect to the detail view of the PQRSD
     * @throws Exception if response registration fails
     */
    @PostMapping("/{id}/respuesta/registrar")
    public String registrarRespuesta(@PathVariable Long id,
                                     @RequestParam String texto,
                                     @RequestParam(defaultValue = "false") Boolean esFinal,
                                     @RequestParam(required = false) MultipartFile archivo) throws Exception {
        PqrsdEntity pqrsd = pqrsdService.findById(id);
        if (pqrsd == null) {
            throw new RuntimeException("No se encontró la PQRSD");
        }

        // TODO: Replace hardcoded ID with authenticated funcionario's ID once login is implemented
        Long idFuncionario = 2L;

        respuestaService.registrarRespuesta(pqrsd, idFuncionario, texto, esFinal, archivo);

        return "redirect:/funcionario/pqrsd/" + id + "/detalle";
    }

    /**
     * Registers a new message (chat-like communication) linked to a PQRSD.
     *
     * @param id ID of the PQRSD
     * @param contenido optional text content of the message
     * @param archivo optional file attached to the message
     * @return redirect to the detail view of the PQRSD
     * @throws Exception if message registration fails
     */
    @PostMapping("/{id}/mensaje/registrar")
    public String registrarMensaje(@PathVariable Long id,
                                   @RequestParam(required = false) String contenido,
                                   @RequestParam(required = false) MultipartFile archivo) throws Exception {
        PqrsdEntity pqrsd = pqrsdService.findById(id);
        if (pqrsd == null) throw new RuntimeException("PQRSD no encontrada");

        // TODO: Replace hardcoded ID with authenticated funcionario's ID
        Long idFuncionario = 2L;

        if (archivo != null && !archivo.isEmpty()) {
            mensajeService.crearMensajeAdjunto(id, idFuncionario, archivo, contenido);
        } else if (contenido != null && !contenido.isBlank()) {
            mensajeService.crearMensajeTexto(id, idFuncionario, contenido);
        }

        return "redirect:/funcionario/pqrsd/" + id + "/detalle";
    }

    /**
     * Updates the state of a PQRSD (e.g., open, in progress, closed).
     *
     * @param id ID of the PQRSD
     * @param nuevoEstado new state to assign to the PQRSD
     * @param comentario optional comment associated with the state change
     * @return redirect to the detail view of the PQRSD
     */
    @PostMapping("/{id}/estado/actualizar")
    public String actualizarEstado(@PathVariable Long id,
                                   @RequestParam EstadoPqrsd nuevoEstado,
                                   @RequestParam(required = false) String comentario) {

        PqrsdEntity pqrsd = pqrsdService.findById(id);
        if (pqrsd == null) throw new RuntimeException("PQRSD no encontrada");

        // TODO: Replace hardcoded ID with authenticated funcionario's ID
        Long idFuncionario = 2L;

        pqrsdService.actualizarEstado(pqrsd, nuevoEstado, idFuncionario, comentario);

        return "redirect:/funcionario/pqrsd/" + id + "/detalle";
    }
}

/*
 * --- Technical Summary ---
 * This controller handles the "funcionario" (employee) workflow for managing PQRSD cases. 
 * It allows employees to:
 * - View details, state history, responses, and messages of a PQRSD
 * - Register new responses with optional attachments
 * - Send chat messages with text or attachments
 * - Update the state of a PQRSD
 *
 * Authentication is not yet implemented; a hardcoded funcionario ID (2L) is used as a placeholder. 
 * Once authentication is added, this controller should integrate with the session to retrieve 
 * the actual logged-in funcionario.
 */
