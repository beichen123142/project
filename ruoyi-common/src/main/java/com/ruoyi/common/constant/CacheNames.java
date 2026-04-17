package com.ruoyi.common.constant;

/**
 * 缓存组名称常量
 * <p>
 * key 格式为 cacheNames#ttl#maxIdleTime#maxSize
 * <p>
 * ttl 过期时间 如果设置为0则不过期 默认为0
 * maxIdleTime 最大空闲时间 根据LRU算法清理空闲数据 如果设置为0则不检测 默认为0
 * maxSize 组最大长度 根据LRU算法清理溢出数据 如果设置为0则无限长 默认为0
 * <p>
 * 例子: test#60s、test#0#60s、test#0#1m#1000、test#1h#0#500
 *
 * @author Lion Li
 */
public interface CacheNames {

    /**
     * 演示案例
     */
    String DEMO_CACHE = "demo:cache#60s#10m#20";

    /**
     * 系统配置
     */
    String SYS_CONFIG = "sys_config#1h#1h#1000";

    /**
     * 数据字典
     */
    String SYS_DICT = "sys_dict#1h#1h#1000";

    /**
     * 用户账户
     */
    String SYS_USER_NAME = "sys_user_name#30d#30d#5000";

    /**
     * 用户信息
     */
    String SYS_USER = "sys_user#30d#30d#5000";

    /**
     * 角色信息
     */
    String SYS_ROLE = "sys_role#30d#30d#1000";

    /**
     * 部门
     */
    String SYS_DEPT = "sys_dept#30d#30d#1000";

    /**
     * OSS内容
     */
    String SYS_OSS = "sys_oss#7d#7d#10000";

    /**
     * OSS配置
     */
    String SYS_OSS_CONFIG = "sys_oss_config#1h#1h#100";

    /**
     * 在线用户
     */
    String ONLINE_TOKEN = "online_tokens#30m#15m#10000";

}
