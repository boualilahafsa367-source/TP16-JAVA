
package com.example.annotations.validation;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface NotNull {

    String message() default "Ce champ ne peut pas être nul";
}
