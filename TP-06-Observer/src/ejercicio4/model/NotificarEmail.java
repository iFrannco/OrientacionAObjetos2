package ejercicio4.model;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class NotificarEmail implements Suscriptor {
    private final String USERNAME = "372a3b3cd6da45";
    private final String PASSWORD = "0454bf60332399";
    private final String HOST = "sandbox.smtp.mailtrap.io";
    private String from;

    public NotificarEmail(String from) {
        this.from = from;
    }


    private void enviarMail(String emailTo) {
        // configure SMTP details
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", HOST);
        props.put("mail.smtp.port", "587");

        // create the mail Session object
        Session session = Session.getInstance(props,
                new Authenticator() {
                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(USERNAME, PASSWORD);
                    }
                });

        try {
            // create a MimeMessage object
            Message message = new MimeMessage(session);
            // set From email field
            message.setFrom(new InternetAddress(this.from));
            // set To email field
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(emailTo));
            // set email subject field
            message.setSubject("Incripcion exitosa.");
            // set the content of the email message
            message.setText("Usted se ha inscripto correctamente al concurso");

            // send the email message
            Transport.send(message);

            System.out.println("Email Message Sent Successfully!");

        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Participante participante) {
        enviarMail(participante.getEmail());
    }

}

