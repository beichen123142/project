package com.ruoyi.system.runner;

import com.ruoyi.common.constant.CacheNames;
import com.ruoyi.common.utils.redis.CacheUtils;
import com.ruoyi.system.domain.entity.SysUser;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.system.service.ISysDeptService;
import com.ruoyi.system.service.ISysRoleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 缓存预热Runner
 * 在应用启动时加载热点数据到缓存中
 *
 * @author ruoyi
 */
@Slf4j
@RequiredArgsConstructor
@Component
public class CacheWarmupRunner implements ApplicationRunner {

    private final ISysUserService userService;
    private final ISysDeptService deptService;
    private final ISysRoleService roleService;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        log.info("开始缓存预热...");
        
        // 预热用户数据
        warmupUserCache();
        
        // 预热部门数据
        warmupDeptCache();
        
        // 预热角色数据
        warmupRoleCache();
        
        log.info("缓存预热完成");
    }

    /**
     * 预热用户数据
     */
    private void warmupUserCache() {
        try {
            // 查询活跃用户（例如最近登录的用户）
            List<SysUser> activeUsers = userService.selectUserList(new SysUser());
            for (SysUser user : activeUsers) {
                CacheUtils.put(CacheNames.SYS_USER, user.getUserId(), user);
                CacheUtils.put(CacheNames.SYS_USER, user.getUserName(), user);
                if (user.getPhonenumber() != null) {
                    CacheUtils.put(CacheNames.SYS_USER, user.getPhonenumber(), user);
                }
            }
            log.info("用户数据缓存预热完成，共加载 {} 个用户", activeUsers.size());
        } catch (Exception e) {
            log.error("用户数据缓存预热失败", e);
        }
    }

    /**
     * 预热部门数据
     */
    private void warmupDeptCache() {
        try {
            // 查询所有部门
            List<com.ruoyi.common.core.domain.entity.SysDept> depts = deptService.selectDeptList(new com.ruoyi.common.core.domain.entity.SysDept());
            for (com.ruoyi.common.core.domain.entity.SysDept dept : depts) {
                CacheUtils.put(CacheNames.SYS_DEPT, dept.getDeptId(), dept);
            }
            log.info("部门数据缓存预热完成，共加载 {} 个部门", depts.size());
        } catch (Exception e) {
            log.error("部门数据缓存预热失败", e);
        }
    }

    /**
     * 预热角色数据
     */
    private void warmupRoleCache() {
        try {
            // 查询所有角色
            List<com.ruoyi.common.core.domain.entity.SysRole> roles = roleService.selectRoleList(new com.ruoyi.common.core.domain.entity.SysRole());
            for (com.ruoyi.common.core.domain.entity.SysRole role : roles) {
                CacheUtils.put(CacheNames.SYS_ROLE, role.getRoleId(), role);
            }
            log.info("角色数据缓存预热完成，共加载 {} 个角色", roles.size());
        } catch (Exception e) {
            log.error("角色数据缓存预热失败", e);
        }
    }
}
