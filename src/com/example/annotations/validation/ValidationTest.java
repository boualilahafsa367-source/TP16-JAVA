
package com.example.annotations.validation;

import java.util.List;

public class ValidationTest {

    public static void main(String[] args) {

        Validateur validateur = new Validateur();

        // Cas 1 : utilisateur valide
        Utilisateur u1 = new Utilisateur(
            "Alice",
            "alice@example.com",
            "password123"
        );

        List<String> erreurs1 = validateur.valider(u1);

        System.out.println(
            "Utilisateur 1 valide : " + erreurs1.isEmpty()
        );

        System.out.println("Erreurs u1 : " + erreurs1);


        // Cas 2 : nom trop court
        Utilisateur u2 = new Utilisateur(
            "Al",
            "al@example.com",
            "password123"
        );

        List<String> erreurs2 = validateur.valider(u2);

        System.out.println("\nErreurs pour u2 : " + erreurs2);


        // Cas 3 : email nul
        Utilisateur u3 = new Utilisateur(
            "Bob",
            null,
            "password123"
        );

        List<String> erreurs3 = validateur.valider(u3);

        System.out.println("Erreurs pour u3 : " + erreurs3);
    }
}

