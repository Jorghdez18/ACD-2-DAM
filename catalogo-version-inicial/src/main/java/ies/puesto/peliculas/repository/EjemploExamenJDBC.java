package ies.puesto.peliculas.repository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class EjemploExamenJDBC {
    String jdbcUrl = "data/test.db"; //1º forma para examen --> mirar en los test a ver como me la da
    //String jdbcUrl = "jdbc:sqlite:data/test.db" 2º forma pa examen  --> mirar en los test a ver como me la da

    public EjemploExamenJDBC (String jdbcUrl){
        String url = jdbcUrl.replace("jdbc:sqlite:" , "");
        Path path = Path.of(url);
        try {
            if (Files.exists(path)){
                Files.createFile(path);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
