
package com.example.annotations;

@Author(name = "Jean Dupont", date = "2024-05-20")
public class AnnotatedClass {

    public void afficherInfo() {
        System.out.println("Classe annotée par @Author");
    }

    @Log(message = "Initialisation", verbose = true)
    public void init() {
        System.out.println("Init...");
    }

    @Loggable(prefix = "TRAITEMENT")
    public void effectuerTraitement() {

        System.out.println("Traitement en cours...");

        // Simulation d'un petit traitement
        long resultat = 0;

        for (int i = 0; i < 1000000; i++) {
            resultat += i;
        }

        System.out.println("Résultat du traitement : " + resultat);
    }

    public static void main(String[] args) {

        AnnotatedClass objet = new AnnotatedClass();

        objet.afficherInfo();
        objet.init();
    }
}
