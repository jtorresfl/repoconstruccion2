package pe.edu.uni.demospringproductor;

import org.springframework.web.bind.annotation.RestController;

import tools.jackson.databind.ObjectMapper;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class ControllerPost {
    @Autowired 
    JmsTemplate jmsTemplate;
/*
    @PostMapping("/enviar")
    public Map<String, Object> postMethodName(@RequestBody Map<String, Object> entity) {
        ObjectMapper om = new ObjectMapper();
        String json = om.writeValueAsString(entity);
        jmsTemplate.convertAndSend("cola.demo", json);
        System.out.println(">>> Mensaje enviado correctamente a MQ");
        return entity;
    }

    @PostMapping("/enviar-curso")
    public Map<String, Object> enviarCurso(@RequestBody Map<String, Object> entity) {
        ObjectMapper om = new ObjectMapper();
        String json = om.writeValueAsString(entity);
        jmsTemplate.convertAndSend("demojtf", json);
        System.out.println(">>> Curso enviado a demojtf: " + json);
        return entity;
    }*/
    @PostMapping("/enviar-incidencias")
public Map<String, Object> enviarIncidencias(@RequestBody Map<String, Object> entity) {
    ObjectMapper om = new ObjectMapper();
    String json = om.writeValueAsString(entity);
    jmsTemplate.convertAndSend("demo.incidentes", json);
    System.out.println(">>> Incidencias enviadas a demo.incidentes: " + json);
    return entity;
}
}

/*
{
  "reportante": "Billy",
  "fecha": "2026-12-25",
  "items": [
    { "descripcion": "Error al iniciar sesión", "severidad": "ALTA", "modulo": "Autenticación" },
    { "descripcion": "Botón no responde", "severidad": "MEDIA", "modulo": "Reportes" },
    { "descripcion": "Texto cortado en móvil", "severidad": "BAJA", "modulo": "Interfaz" }
  ]
}*/