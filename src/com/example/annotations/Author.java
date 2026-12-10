
package com.example.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// L'annotation sera disponible pendant l'exécution
@Retention(RetentionPolicy.RUNTIME)

// L'annotation peut être appliquée aux classes et interfaces
@Target(ElementType.TYPE)
public @interface Author {

    String name() default "Anonyme";

    String date() default "2023-01-01";
}
