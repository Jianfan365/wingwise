package wingtravel.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import wingtravel.annotation.Status;

public class StatusValidation implements ConstraintValidator<Status,Integer> {
    @Override
    public boolean isValid(Integer i, ConstraintValidatorContext constraintValidatorContext) {
        //提供校验规则
        if (i ==1 || i ==0 || i ==2){
            return true;
        }
        else return false;
    }
}
