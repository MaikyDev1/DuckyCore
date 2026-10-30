package net.maikydev.duckycore.data.json.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface JsonConfiguration {
    boolean recursive() default false;
    boolean useOnlySpecifiedParameters() default false;
}
