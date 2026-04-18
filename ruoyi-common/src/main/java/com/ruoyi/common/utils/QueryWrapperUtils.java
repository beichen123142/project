package com.ruoyi.common.utils;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import cn.hutool.core.util.ObjectUtil;

import java.util.Map;

/**
 * 查询条件构建工具类
 *
 * @author Lion Li
 */
public class QueryWrapperUtils {

    /**
     * 构建基础查询条件
     *
     * @param <T>   实体类型
     * @param entity 实体对象
     * @param tableAlias 表别名
     * @return QueryWrapper
     */
    public static <T> QueryWrapper<T> buildBaseQueryWrapper(T entity, String tableAlias) {
        QueryWrapper<T> wrapper = Wrappers.query();
        Map<String, Object> params = getParams(entity);

        // 处理时间范围查询
        if (params != null && params.get("beginTime") != null && params.get("endTime") != null) {
            wrapper.between(tableAlias + ".create_time", params.get("beginTime"), params.get("endTime"));
        }

        return wrapper;
    }

    /**
     * 获取实体中的参数Map
     *
     * @param <T>   实体类型
     * @param entity 实体对象
     * @return 参数Map
     */
    private static <T> Map<String, Object> getParams(T entity) {
        try {
            // 尝试通过反射获取params字段
            java.lang.reflect.Field field = entity.getClass().getDeclaredField("params");
            field.setAccessible(true);
            return (Map<String, Object>) field.get(entity);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 构建模糊查询条件
     *
     * @param <T>   实体类型
     * @param wrapper QueryWrapper
     * @param tableAlias 表别名
     * @param fieldName 字段名
     * @param value 值
     * @return QueryWrapper
     */
    public static <T> QueryWrapper<T> buildLikeCondition(QueryWrapper<T> wrapper, String tableAlias, String fieldName, String value) {
        if (StringUtils.isNotBlank(value)) {
            wrapper.like(tableAlias + "." + fieldName, value);
        }
        return wrapper;
    }

    /**
     * 构建等于查询条件
     *
     * @param <T>   实体类型
     * @param wrapper QueryWrapper
     * @param tableAlias 表别名
     * @param fieldName 字段名
     * @param value 值
     * @return QueryWrapper
     */
    public static <T> QueryWrapper<T> buildEqCondition(QueryWrapper<T> wrapper, String tableAlias, String fieldName, Object value) {
        if (ObjectUtil.isNotNull(value)) {
            wrapper.eq(tableAlias + "." + fieldName, value);
        }
        return wrapper;
    }

}
