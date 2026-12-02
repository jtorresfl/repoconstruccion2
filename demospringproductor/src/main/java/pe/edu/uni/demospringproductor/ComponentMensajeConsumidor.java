package pe.edu.uni.demospringproductor;

import java.util.List;
import java.util.Map;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Component
public class ComponentMensajeConsumidor {

    private final ObjectMapper objectMapper;

    public ComponentMensajeConsumidor(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
/*
    @JmsListener(destination = "cola.demo")
    public void recibirMensaje(String mensaje) {
        System.out.println("Mensaje recibido: " + mensaje);
        Map<String, Object> map = objectMapper.readValue(mensaje, new TypeReference<>() {});
        System.out.println("Recibido: " + map);
    }

    @JmsListener(destination = "demojtf")
    public void recibirCurso(String mensaje) {
        System.out.println("Mensaje recibido: " + mensaje);
        Map<String, Object> curso = objectMapper.readValue(mensaje, new TypeReference<>() {});
        System.out.println("Curso recibido: " + curso);
        System.out.println("ID: " + curso.get("id") + ", Nombre: " + curso.get("nombre")
                + ", Créditos: " + curso.get("creditos") + ", Horas: " + curso.get("horas"));
    }*/

                
    @JmsListener(destination = "demo.incidentes")
public void recibirIncidencias(String mensaje) {
    Map<String, Object> datos = objectMapper.readValue(mensaje, new TypeReference<>() {});
    System.out.println("Reportante: " + datos.get("reportante"));
    System.out.println("Fecha: " + datos.get("fecha"));
    List<Map<String, Object>> items = (List<Map<String, Object>>) datos.get("items");
    for (Map<String, Object> item : items) {
        System.out.println("  - " + item.get("descripcion")
                + " | " + item.get("severidad")
                + " | " + item.get("modulo"));
    }
}
}
