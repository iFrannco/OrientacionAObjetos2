package ejercicio2.model;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Aspect
public class Registracion {

    @After("execution(@Log * *(..))")
    public void registrarDespues(JoinPoint joinPoint) {
        String nombreMetodo = joinPoint.getSignature().getName();
        Object[] parametros = joinPoint.getArgs();

        StringBuilder mensaje = new StringBuilder();
        mensaje.append("\"").append(nombreMetodo).append("\"").append(", ");

        if (parametros.length == 0) {
            mensaje.append("\"sin parametros\"");
        } else {
            StringBuilder valores = new StringBuilder();
            for (int i = 0; i < parametros.length; i++) {
                valores.append(parametros[i]);
                if (i < parametros.length - 1) {
                    valores.append("|");
                }
            }
            mensaje.append("\"").append(valores).append("\"");
        }

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss"));
        mensaje.append(", ").append("\"").append(timestamp).append("\"");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("/home/franco/log_aspect.txt", true))) {
            writer.write(mensaje.toString());
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

