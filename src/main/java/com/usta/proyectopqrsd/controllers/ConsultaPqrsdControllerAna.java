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

/**
 * Controller that handles the citizen-facing PQRSD (Petitions, Complaints, Claims, 
 * Suggestions, and Denunciations) consultation and detail view.
 * 
 * Provides endpoints to:
 * - Display the search form for PQRSDs.
 * - Search for a PQRSD by "radicado" (case number) and optional citizen ID.
 * - Display details including history, responses, and chat messages.
 * - Send chat messages (text or with attachments) linked to a PQRSD.
 */
@Controller
@RequiredArgsConstructor
public class ConsultaPqrsdControllerAna {

    // Services required to handle business logic related to PQRSDs
    private final PqrsdService pqrsdService;
    private final PqrsdHistorialEstadoService historialEstadoService;
    private final RespuestaService respuestaService;
    private final PqrsdMensajeService mensajeService;

    /**
     * Displays the initial PQRSD consultation form for citizens.
     *
     * @return the Thymeleaf view name for the consultation form.
     */
    @GetMapping("/consultarPqrsd")
    public String mostrarFormulario() {
        return "ciudadanoPqrsd/consultaPqrsd";
    }

    /**
     * Handles PQRSD consultation based on provided "radicado" (case number),
     * optional citizen identification, and anonymity flag.
     *
     * @param radicado unique case number provided by the citizen.
     * @param identificacion optional citizen ID (null if anonymous).
     * @param anonimo boolean flag indicating if the citizen is anonymous.
     * @param redirectAttributes used to pass error/warning messages in case of redirect.
     * @param model the model object used to send data to the view.
     * @return the detail view if found, otherwise redirects back to the search form with an error message.
     */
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

            // Load historical states of the PQRSD
            model.addAttribute("historial", historialEstadoService.obtenerHistorialPorPqrsd(pqrsd.getIdPqrsd()));

            // Load responses linked to the PQRSD
            model.addAttribute("respuestas", respuestaService.obtenerRespuestasPorPqrsd(pqrsd.getIdPqrsd()));

            // Load chat messages linked to the PQRSD
            model.addAttribute("mensajes", mensajeService.obtenerMensajesPorPqrsd(pqrsd.getIdPqrsd()));

            // Add associated public official, if exists
            if (pqrsd.getFuncionario() != null) {
                model.addAttribute("funcionario", pqrsd.getFuncionario());
            }

            // Provide PQRSD type names for display
            model.addAttribute("tiposPqrsd", TipoPqrsd.getDisplayNames());
            return "ciudadanoPqrsd/verInformacionPqrsd";

        } catch (RuntimeException e) {
            // Redirect with error if consultation fails
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/consultarPqrsd";
        }
    }

    /**
     * Handles sending a new message (text or with attachment) in the chat associated with a PQRSD.
     *
     * @param id the PQRSD ID the message belongs to.
     * @param contenido optional text content of the message.
     * @param funcionarioId optional ID of the associated public official.
     * @param archivo optional attachment file for the message.
     * @param redirectAttributes used to pass success/error messages across redirects.
     * @return redirect to the detail view of the PQRSD after sending the message.
     */
    @PostMapping("/pqrsd/{id}/mensaje")
    public String enviarMensaje(
            @PathVariable Long id,
            @RequestParam(required = false) String contenido,
            @RequestParam(required = false) Long funcionarioId,
            @RequestParam(required = false) MultipartFile archivo,
            RedirectAttributes redirectAttributes) {

        try {
            // Validation: at least a text or file must be provided
            if ((archivo == null || archivo.isEmpty()) && (contenido == null || contenido.trim().isEmpty())) {
                redirectAttributes.addFlashAttribute("warning", "El mensaje está vacío");
                return "redirect:/pqrsd/" + id + "/detalle";
            }

            // Handle file-based message
            if (archivo != null && !archivo.isEmpty()) {
                mensajeService.crearMensajeAdjunto(id, funcionarioId, archivo, contenido);
            } 
            // Handle text-only message
            else {
                mensajeService.crearMensajeTexto(id, funcionarioId, contenido.trim());
            }

            return "redirect:/pqrsd/" + id + "/detalle";
        } catch (Exception e) {
            // Handle unexpected errors during message creation
            redirectAttributes.addFlashAttribute("error", "Error al enviar mensaje: " + e.getMessage());
            return "redirect:/pqrsd/" + id + "/detalle";
        }
    }

    /**
     * Displays the detailed information for a given PQRSD.
     *
     * @param id the unique ID of the PQRSD.
     * @param model the model object to populate the view with PQRSD details.
     * @return the Thymeleaf view showing full PQRSD information, including history, responses, and messages.
     * @throws RuntimeException if no PQRSD is found with the given ID.
     */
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

        // Add associated public official if available
        if (pqrsd.getFuncionario() != null) {
            model.addAttribute("funcionario", pqrsd.getFuncionario());
        }

        return "ciudadanoPqrsd/verInformacionPqrsd";
    }
}

/**
 * Summary:
 * The ConsultaPqrsdController is a Spring MVC controller that enables citizens
 * to search for and view PQRSD cases by their unique identifiers. It manages 
 * displaying case details, including historical states, responses, and 
 * associated chat messages. It also provides functionality for citizens (or 
 * officials) to send new chat messages with optional attachments. The controller 
 * integrates with multiple services (PqrsdService, HistorialEstadoService, 
 * RespuestaService, MensajeService) to fetch and manage data. 
 */
