package es.ciudadescolar.util;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import es.ciudadescolar.instituto.Alumno;

public class JsonManager {
    private static final Logger LOG = LoggerFactory.getLogger(JsonManager.class);
    
    private static ObjectMapper mapper = new ObjectMapper();

    public static List<Alumno> parsearJson (File ficheroJson){

        List<Alumno> listaAlumnos= new ArrayList<>();

        if(!ficheroJson.exists()){
            LOG.warn("El fichero Json no existe: " + ficheroJson.getAbsolutePath());
        }
        if(!ficheroJson.canRead()){
            LOG.warn("El fichero Json no es legible: " + ficheroJson.getAbsolutePath());
        }

        JsonNode nodoRaiz = null;
        JsonNode nodoAlumnos = null;

        try {
            nodoRaiz = mapper.readTree(ficheroJson);
            
            if(nodoRaiz.isObject()){
                LOG.info("centro: " +nodoRaiz.get("centro").asText());
                LOG.info("Codigo: " + nodoRaiz.get("codigo").asInt());
                LOG.info("Codigo: " + nodoRaiz.get("curso").asText());
    
                nodoAlumnos = nodoRaiz.get("alumnos");
                if (nodoAlumnos.isArray()){
                    Alumno alumno = null;

                    for (JsonNode al : nodoAlumnos) {
                        alumno = new Alumno();
                        alumno.setExpediente(al.get("espediente").asText());
                        alumno.setEdad(Integer.valueOf(al.get("edad").asInt()));
                        alumno.setNombre(al.get("nombre").asText());

                        listaAlumnos.add(alumno);
                    }
                }
            }
        } catch (IOException e) {
            LOG.error("Error durante el parseo");
        }

        return listaAlumnos;
    }

    public static void crearJsonAlumnos(List<Alumno> alumnos, File ficheroSalidaJson){
        //opcion 1: creacion dinamica del fichero json
        ArrayNode arrayAlumnos = mapper.createArrayNode();

        ObjectNode nodoAlumno = null;

        if(alumnos != null && alumnos.isEmpty()){
            for (Alumno alumno : alumnos) {
                nodoAlumno = mapper.createObjectNode();

                nodoAlumno.put("nombre", alumno.getNombre());
                nodoAlumno.put("expediente", alumno.getExpediente());
                nodoAlumno.put("edad", alumno.getEdad().intValue());

                arrayAlumnos.add(nodoAlumno);

            }
            try {
                mapper.writerWithDefaultPrettyPrinter().writeValue(ficheroSalidaJson, arrayAlumnos);
            } catch (StreamWriteException e) {
                LOG.error("Error durante la escritura de json: " + e.getMessage());
            } catch (DatabindException e) {
                LOG.error("Error durante la escritura de json: " + e.getMessage());

            } catch (IOException e) {
                LOG.error("Error durante la escritura de json: " + e.getMessage());

            }
        }

        //Opcion 2: serializacion de jackson
        mapper.writerWithDefaultPrettyPrinter().writeValue(ficheroSalidaJson, alumnos);
    }
}
