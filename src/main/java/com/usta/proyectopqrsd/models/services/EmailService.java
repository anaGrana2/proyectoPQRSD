package com.usta.proyectopqrsd.models.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

/**
 * EmailService
 *
 * This service is responsible for sending different types of email notifications
 * to users of the PQRSD system (welcome, password recovery, responses, and messages).
 *
 * Purpose:
 * - Encapsulates email sending logic using Spring's {@link JavaMailSender}.
 * - Provides reusable methods for different notification scenarios.
 *
 * Notes:
 * - Uses plain text emails via {@link SimpleMailMessage}.
 * - Assumes SMTP settings are correctly configured in application properties.
 * - Emails are synchronous; consider async execution for better performance.
 */
@Service
public class EmailService {

    /**
     * Mail sender component provided by Spring.
     * This is automatically configured if proper mail properties are set.
     */
    @Autowired
    private JavaMailSender mailSender;

    /**
     * Sends a welcome email to a newly registered user.
     *
     * @param destinatario Recipient email address.
     * @param usuario      User's email (used as login username).
     * @param contrasena   Temporary password assigned to the user.
     * @param linkLogin    Login URL where the user can access the system.
     *
     * Notes:
     * - The message instructs the user to change their temporary password.
     */
    public void enviarCorreoBienvenida(String destinatario, String usuario, String contrasena, String linkLogin) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(destinatario);
        mensaje.setSubject("Bienvenido al Sistema PQRSD");
        mensaje.setText("Hola,\n\nTu cuenta ha sido creada exitosamente.\n\n"
                + "Usuario (correo): " + usuario + "\n"
                + "Contraseña temporal: " + contrasena + "\n\n"
                + "Puedes ingresar aquí: " + linkLogin + "\n\n"
                + "IMPORTANTE: Por favor cambia tu contraseña al ingresar.\n\n"
                + "¡Bienvenido al equipo!😊");

        mailSender.send(mensaje);
    }

    /**
     * Sends a password recovery email to a user who requested a reset.
     *
     * @param destinatario    Recipient email address.
     * @param usuario         User's email (login identifier).
     * @param nuevaContrasena Newly generated temporary password.
     * @param linkLogin       Login URL for accessing the system.
     *
     * Notes:
     * - Instructs the user to change their password after login.
     * - If the request was not initiated by the user, they should ignore the email.
     */
    public void enviarCorreoRecuperacion(String destinatario, String usuario, String nuevaContrasena, String linkLogin) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(destinatario);
        mensaje.setSubject("Recuperación de Contraseña - Sistema PQRSD");
        mensaje.setText("Hola,\n\nHemos recibido una solicitud para restablecer tu contraseña.\n\n"
                + "Usuario (correo): " + usuario + "\n"
                + "Nueva contraseña temporal: " + nuevaContrasena + "\n\n"
                + "Puedes ingresar aquí: " + linkLogin + "\n\n"
                + "IMPORTANTE: Cambia tu contraseña una vez ingreses al sistema.\n\n"
                + "Si no solicitaste este cambio, por favor ignora este correo.");

        mailSender.send(mensaje);
    }

    /**
     * Sends a notification email when a new response has been added
     * to the user's request (PQRSD).
     *
     * @param destinatario  Recipient email address (citizen's email).
     * @param nombreUsuario Name of the user receiving the notification.
     *                      If null or blank, defaults to "Ciudadano(a)".
     * @param radicado      Unique identifier (tracking number) of the request.
     * @param linkDetalle   URL where the user can see the request details.
     *
     * Notes:
     * - If recipient is null or blank, the email will not be sent.
     * - Uses {@link String#format} to dynamically generate the email text.
     */
    public void enviarNotificacionRespuesta(String destinatario, String nombreUsuario, String radicado, String linkDetalle) {
        if (destinatario == null || destinatario.isBlank()) return;

        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(destinatario);
        mensaje.setSubject("Nueva respuesta a tu solicitud (radicado " + radicado + ")");

        String nombre = (nombreUsuario == null || nombreUsuario.isBlank()) ? "Ciudadano(a)" : nombreUsuario;
        String texto = String.format(
            "Hola %s,%n%nSe ha registrado una nueva respuesta a tu solicitud con radicado %s.%n%n" +
            "Por favor ingresa al panel para ver el detalle: %s%n%n" +
            "Si no solicitaste esta notificación, puedes ignorar este correo.%n%nSaludos,%nEquipo NOVA PQRSD",
            nombre, radicado, linkDetalle
        );

        mensaje.setText(texto);

        mailSender.send(mensaje);
    }

    /**
     * Sends a notification email when a new follow-up message is added
     * to the user's request (PQRSD).
     *
     * @param destinatario  Recipient email address (citizen's email).
     * @param nombreUsuario Name of the user receiving the notification.
     *                      If null or blank, defaults to "Ciudadano(a)".
     * @param radicado      Unique identifier (tracking number) of the request.
     * @param linkDetalle   URL where the user can view the message.
     *
     * Notes:
     * - If recipient is null or blank, the email will not be sent.
     * - Provides a link to the system where the user can read the message.
     */
    public void enviarNotificacionMensaje(String destinatario, String nombreUsuario, String radicado, String linkDetalle) {
        if (destinatario == null || destinatario.isBlank()) return;

        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setTo(destinatario);
        mensaje.setSubject("Nuevo mensaje en tu solicitud (radicado " + radicado + ")");

        String nombre = (nombreUsuario == null || nombreUsuario.isBlank()) ? "Ciudadano(a)" : nombreUsuario;
        String texto = String.format(
            "Hola %s,%n%nHas recibido un nuevo mensaje de seguimiento en tu solicitud con radicado %s.%n%n" +
            "Por favor ingresa al sistema para leerlo: %s%n%n" +
            "Si no solicitaste esta notificación, puedes ignorar este correo.%n%nSaludos,%nEquipo NOVA PQRSD",
            nombre, radicado, linkDetalle
        );

        mensaje.setText(texto);
        mailSender.send(mensaje);
    }
}

/*
 * ===== Technical Summary =====
 * The EmailService class handles email notifications in the PQRSD system.
 * It provides reusable methods for:
 *  - Sending welcome emails upon account creation.
 *  - Sending password recovery emails with temporary credentials.
 *  - Sending notifications when new responses or follow-up messages are posted.
 *
 * Key Features:
 * - Uses Spring's JavaMailSender with SimpleMailMessage for plain text emails.
 * - Supports personalization with recipient name and request tracking number (radicado).
 * - Validates recipient address before sending to avoid errors.
 *
 * Limitations & Assumptions:
 * - Emails are synchronous, which may delay responses under heavy load.
 * - No support for rich-text (HTML) formatting; only plain text emails are sent.
 *
 * Use Case:
 * - Ensures users are notified of critical events related to their PQRSD requests,
 *   improving communication and system transparency.
 */
