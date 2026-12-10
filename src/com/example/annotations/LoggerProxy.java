
package com.example.annotations;

import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoggerProxy {

    public void invoke(Object objet, String nomMethode)
            throws Exception {

        // Récupérer la classe de l'objet
        Class<?> clazz = objet.getClass();

        // Rechercher la méthode par son nom
        Method method = clazz.getDeclaredMethod(nomMethode);

        // Vérifier la présence de @Loggable
        if (method.isAnnotationPresent(Loggable.class)) {

            Loggable log = method.getAnnotation(Loggable.class);

            // Récupérer l'heure d'appel
            LocalDateTime heure = LocalDateTime.now();

            DateTimeFormatter format =
                    DateTimeFormatter.ofPattern("HH:mm:ss");

            // Mesurer le temps d'exécution
            long debut = System.currentTimeMillis();

            System.out.println(
                "[" + log.prefix() + "] Heure d'appel : "
                + heure.format(format)
            );

            // Appeler la méthode
            method.invoke(objet);

            long fin = System.currentTimeMillis();

            // Calculer la durée
            long duree = fin - debut;

            System.out.println(
                "[" + log.prefix() + "] Durée d'exécution : "
                + duree + " ms"
            );

        } else {

            System.out.println(
                "La méthode ne possède pas l'annotation @Loggable."
            );
        }
    }

    public static void main(String[] args) {

        try {

            AnnotatedClass objet = new AnnotatedClass();

            LoggerProxy proxy = new LoggerProxy();

            proxy.invoke(objet, "effectuerTraitement");

        } catch (Exception e) {

            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
