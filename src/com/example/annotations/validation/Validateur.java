
package com.example.annotations.validation;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class Validateur {

    public List<String> valider(Object obj) {

        // Liste qui contient les erreurs
        List<String> erreurs = new ArrayList<>();

        // Récupérer la classe de l'objet
        Class<?> clazz = obj.getClass();

        // Parcourir tous les attributs
        for (Field field : clazz.getDeclaredFields()) {

            Object value = null;

            try {

                // Autoriser l'accès aux attributs privés
                field.setAccessible(true);

                // Récupérer la valeur de l'attribut
                value = field.get(obj);

            } catch (IllegalAccessException e) {

                erreurs.add(
                    "Accès refusé au champ " + field.getName()
                );

                continue;
            }

            // Vérification de @NotNull
            if (field.isAnnotationPresent(NotNull.class)) {

                if (value == null) {

                    NotNull notNull =
                            field.getAnnotation(NotNull.class);

                    erreurs.add(notNull.message());
                }
            }

            // Vérification de @Length
            if (field.isAnnotationPresent(Length.class)
                    && value instanceof String) {

                Length length = field.getAnnotation(Length.class);

                String strValue = (String) value;

                if (strValue.length() < length.min()
                        || strValue.length() > length.max()) {

                    erreurs.add(
                        length.message()
                        + " (champ: " + field.getName() + ")"
                    );
                }
            }
        }

        return erreurs;
    }
}
