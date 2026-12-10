
package com.example.annotations;

@Bug(
    id = 1001,
    description = "Erreur d'affichage",
    status = "FIXED"
)

@Bug(
    id = 1002,
    description = "Lenteur au démarrage",
    status = "OPEN"
)

public class BuggyClass {

    // Classe utilisée pour tester les annotations répétables
}
