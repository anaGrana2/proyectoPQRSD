package com.usta.proyectopqrsd.models.services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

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

}

