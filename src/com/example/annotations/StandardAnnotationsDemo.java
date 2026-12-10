
package com.example.annotations;

public class StandardAnnotationsDemo {

    // Annotation @Deprecated : indique que cette méthode est obsolète
    @Deprecated
    public void ancienneMethode() {
        System.out.println("Méthode obsolète");
    }

    // Annotation @Override : indique que nous redéfinissons une méthode héritée
    @Override
    public String toString() {
        return "StandardAnnotationsDemo";
    }

    public static void main(String[] args) {

        // Création d'un objet
        StandardAnnotationsDemo demo = new StandardAnnotationsDemo();

        // Appel de la méthode obsolète
        demo.ancienneMethode();

        // Affichage de l'objet : appelle automatiquement toString()
        System.out.println(demo);
    }
}
