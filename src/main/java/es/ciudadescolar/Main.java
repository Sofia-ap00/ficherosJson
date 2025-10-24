package es.ciudadescolar;

import java.io.File;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import es.ciudadescolar.instituto.Alumno;
import es.ciudadescolar.util.JsonManager;

public class Main {
        private static final Logger LOG = LoggerFactory.getLogger(JsonManager.class);

    public static void main(String[] args) {
        File ficheroJson = new File("alumnos.json");
        
        List<Alumno> alumnosJson = JsonManager.parsearJson(ficheroJson);

        if(alumnosJson.size()>0){

        }
        else{
            LOG.warn("No se han recuperado alumnos de fichero json");
        }
    }
}