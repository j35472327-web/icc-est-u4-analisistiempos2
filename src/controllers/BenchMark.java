package controllers;
import java.util.concurrent.Callable;
import models.Results;
public class BenchMark {

    public static Results medirTiempos(Callable <Void> funcion){
        try {
            //Calcular tiempo
            long inicio = System.nanoTime();
            //  Ejecutar funcion
            funcion.call();
            //Calcular tiempo final
            long fin = System.nanoTime();
            //Calcular tiempo ejecucion
            double duracion = (fin - inicio) / 1_000_000_000.0;
            Results results = new Results(duracion);
            return results;
        } catch (Exception e) {
            throw new RuntimeException("Error en la funcion");
            //System.out.println("Error en la funcion");
            //return null
        }
    }
}
