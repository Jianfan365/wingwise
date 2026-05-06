package wingtravel.annotation;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import wingtravel.validation.StatusValidation;

import java.lang.annotation.*;

@Documented //元注解
@Target({ElementType.FIELD})
@Constraint(validatedBy = {StatusValidation.class})//指定提供校验规则的类
@Retention(RetentionPolicy.RUNTIME)
public @interface Status {
    //提供校验失败后的提示信息
    String message() default "status参数的值只能是[0,1]";
    //指定分组
    Class<?>[] groups() default {};
    //负载   获取status注解的附加信息
    Class<? extends Payload>[] payload() default {};
}
