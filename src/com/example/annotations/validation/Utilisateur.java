
package com.example.annotations.validation;

public class Utilisateur {

    @NotNull
    @Length(min = 3, max = 50)
    private String nom;

    @NotNull
    private String email;

    @Length(min = 8)
    private String motDePasse;

    // Constructeur
    public Utilisateur(String nom, String email, String motDePasse) {
        this.nom = nom;
        this.email = email;
        this.motDePasse = motDePasse;
    }

    // Getter et Setter du nom
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    // Getter et Setter de l'email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Getter et Setter du mot de passe
    public String getMotDePasse() {
        return motDePasse;
    }

    public void setMotDePasse(String motDePasse) {
        this.motDePasse = motDePasse;
    }
}
