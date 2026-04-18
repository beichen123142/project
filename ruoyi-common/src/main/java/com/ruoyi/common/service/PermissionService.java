package com.ruoyi.common.service;

import com.ruoyi.common.core.domain.entity.SysDept;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.helper.LoginHelper;

/**
 * 权限服务类
 *
 * @author Lion Li
 */
public abstract class PermissionService {

    /**
     * 校验用户是否允许操作
     *
     * @param user 用户信息
     */
    public static void checkUserAllowed(SysUser user) {
        if (user != null && user.getUserId() != null && user.isAdmin()) {
            throw new ServiceException("不允许操作超级管理员用户");
        }
    }

    /**
     * 校验用户是否有数据权限
     *
     * @param userId 用户id
     * @param userService 用户服务
     */
    public static <T> void checkUserDataScope(Long userId, T userService) {
        if (!LoginHelper.isAdmin()) {
            try {
                // 反射调用selectUserList方法
                SysUser user = new SysUser();
                user.setUserId(userId);
                java.lang.reflect.Method method = userService.getClass().getMethod("selectUserList", SysUser.class);
                java.util.List<?> users = (java.util.List<?>) method.invoke(userService, user);
                if (users == null || users.isEmpty()) {
                    throw new ServiceException("没有权限访问用户数据！");
                }
            } catch (Exception e) {
                throw new ServiceException("没有权限访问用户数据！");
            }
        }
    }

    /**
     * 校验角色是否允许操作
     *
     * @param role 角色信息
     */
    public static void checkRoleAllowed(SysRole role) {
        if (role != null && role.getRoleId() != null && role.isAdmin()) {
            throw new ServiceException("不允许操作超级管理员角色");
        }
    }

    /**
     * 校验角色是否有数据权限
     *
     * @param roleId 角色id
     * @param roleService 角色服务
     */
    public static <T> void checkRoleDataScope(Long roleId, T roleService) {
        if (!LoginHelper.isAdmin()) {
            try {
                // 反射调用selectRoleList方法
                SysRole role = new SysRole();
                role.setRoleId(roleId);
                java.lang.reflect.Method method = roleService.getClass().getMethod("selectRoleList", SysRole.class);
                java.util.List<?> roles = (java.util.List<?>) method.invoke(roleService, role);
                if (roles == null || roles.isEmpty()) {
                    throw new ServiceException("没有权限访问角色数据！");
                }
            } catch (Exception e) {
                throw new ServiceException("没有权限访问角色数据！");
            }
        }
    }

    /**
     * 校验部门是否有数据权限
     *
     * @param deptId 部门id
     * @param deptService 部门服务
     */
    public static <T> void checkDeptDataScope(Long deptId, T deptService) {
        if (!LoginHelper.isAdmin()) {
            try {
                // 反射调用selectDeptList方法
                SysDept dept = new SysDept();
                dept.setDeptId(deptId);
                java.lang.reflect.Method method = deptService.getClass().getMethod("selectDeptList", SysDept.class);
                java.util.List<?> depts = (java.util.List<?>) method.invoke(deptService, dept);
                if (depts == null || depts.isEmpty()) {
                    throw new ServiceException("没有权限访问部门数据！");
                }
            } catch (Exception e) {
                throw new ServiceException("没有权限访问部门数据！");
            }
        }
    }

}
