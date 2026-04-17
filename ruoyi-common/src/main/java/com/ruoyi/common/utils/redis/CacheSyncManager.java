package com.ruoyi.common.utils.redis;

import com.ruoyi.common.utils.spring.SpringUtils;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RTopic;
import org.redisson.api.RedissonClient;

/**
 * 缓存同步管理器
 * 使用Redis的发布/订阅机制实现分布式环境下的缓存同步
 *
 * @author ruoyi
 */
@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class CacheSyncManager {

    private static final RedissonClient REDISSON_CLIENT = SpringUtils.getBean(RedissonClient.class);
    private static final String CACHE_SYNC_TOPIC = "cache:sync:topic";

    /**
     * 发布缓存清除消息
     * @param cacheNames 缓存组名称
     * @param key 缓存键
     */
    public static void publishCacheEvict(String cacheNames, Object key) {
        try {
            CacheSyncMessage message = new CacheSyncMessage(cacheNames, key, CacheSyncMessage.Type.EVICT);
            RTopic topic = REDISSON_CLIENT.getTopic(CACHE_SYNC_TOPIC);
            topic.publish(message);
            log.debug("发布缓存清除消息: {} - {}", cacheNames, key);
        } catch (Exception e) {
            log.error("发布缓存清除消息失败", e);
        }
    }

    /**
     * 发布缓存清空消息
     * @param cacheNames 缓存组名称
     */
    public static void publishCacheClear(String cacheNames) {
        try {
            CacheSyncMessage message = new CacheSyncMessage(cacheNames, null, CacheSyncMessage.Type.CLEAR);
            RTopic topic = REDISSON_CLIENT.getTopic(CACHE_SYNC_TOPIC);
            topic.publish(message);
            log.debug("发布缓存清空消息: {}", cacheNames);
        } catch (Exception e) {
            log.error("发布缓存清空消息失败", e);
        }
    }

    /**
     * 缓存同步消息类
     */
    public static class CacheSyncMessage {
        private String cacheNames;
        private Object key;
        private Type type;

        public CacheSyncMessage(String cacheNames, Object key, Type type) {
            this.cacheNames = cacheNames;
            this.key = key;
            this.type = type;
        }

        public String getCacheNames() {
            return cacheNames;
        }

        public Object getKey() {
            return key;
        }

        public Type getType() {
            return type;
        }

        public enum Type {
            EVICT,  // 清除单个缓存
            CLEAR   // 清空整个缓存组
        }
    }
}
