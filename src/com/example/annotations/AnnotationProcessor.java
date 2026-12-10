
package com.example.annotations;

import java.lang.reflect.Method;

public class AnnotationProcessor {

    // Lire l'annotation @Author d'une classe
    public static void processClass(Class<?> clazz) {

        System.out.println("Analyse de la classe : " + clazz.getName());

        if (clazz.isAnnotationPresent(Author.class)) {

            Author author = clazz.getAnnotation(Author.class);

            System.out.println("Auteur : " + author.name());
            System.out.println("Date : " + author.date());

        } else {

            System.out.println("Aucune annotation @Author trouvée.");
        }
    }

    // Rechercher les méthodes annotées avec @Log
    public static void processMethods(Class<?> clazz) {

        System.out.println("\n--- Méthodes annotées @Log ---");

        for (Method method : clazz.getDeclaredMethods()) {

            if (method.isAnnotationPresent(Log.class)) {

                Log log = method.getAnnotation(Log.class);

                System.out.println("Méthode : " + method.getName());
                System.out.println("Message : " + log.message());
                System.out.println("Verbose : " + log.verbose());
            }
        }
    }

    // Traiter les annotations répétables @Bug
    public static void processBugs(Class<?> clazz) {

        System.out.println("\n--- Bugs détectés ---");

        Bug[] bugs = clazz.getAnnotationsByType(Bug.class);

        if (bugs.length == 0) {

            System.out.println("Aucun bug trouvé.");
            return;
        }

        for (Bug bug : bugs) {

            System.out.println(
                "ID : " + bug.id()
                + " | Statut : " + bug.status()
                + " | " + bug.description()
            );
        }
    }

    public static void main(String[] args) {

        // Tester @Author
        processClass(AnnotatedClass.class);

        // Tester @Log
        processMethods(AnnotatedClass.class);

        // Tester les annotations répétables @Bug
        processBugs(BuggyClass.class);
    }
}
