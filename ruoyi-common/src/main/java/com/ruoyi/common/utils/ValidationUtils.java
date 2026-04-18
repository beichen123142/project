package com.ruoyi.common.utils;

import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import java.util.Set;

/**
 * 参数校验工具类
 *
 * @author Lion Li
 */
public class ValidationUtils {

    private static final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    /**
     * 校验参数
     *
     * @param object 待校验对象
     * @param <T>    对象类型
     * @return 校验结果
     */
    public static <T> String validate(T object) {
        Set<ConstraintViolation<T>> violations = validator.validate(object);
        if (!violations.isEmpty()) {
            return violations.iterator().next().getMessage();
        }
        return null;
    }

    /**
     * 校验参数并抛出异常
     *
     * @param object 待校验对象
     * @param <T>    对象类型
     * @throws IllegalArgumentException 校验失败时抛出异常
     */
    public static <T> void validateAndThrow(T object) throws IllegalArgumentException {
        String message = validate(object);
        if (message != null) {
            throw new IllegalArgumentException(message);
        }
    }

}
