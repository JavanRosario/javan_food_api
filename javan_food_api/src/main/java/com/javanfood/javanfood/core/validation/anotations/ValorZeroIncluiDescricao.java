package com.javanfood.javanfood.core.validation.anotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.javanfood.javanfood.core.validation.validators.ValorZeroIncluiDescricaoValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target({ ElementType.TYPE_USE })
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = { ValorZeroIncluiDescricaoValidator.class })


public @interface ValorZeroIncluiDescricao {

	String message() default "descrição obrigatória inválida";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};

	String valorField();

	String descricaoField();

	String descricaoObrigatoria();

}
