package com.ruoyi.common.utils.redis;

import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.common.utils.redis.CacheStatisticsManager;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.redisson.api.RMap;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;

import java.util.Set;

/**
 * 缓存操作工具类 {@link }
 *
 * @author Michelle.Chung
 * @date 2022/8/13
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@SuppressWarnings(value = {"unchecked"})
public class CacheUtils {

    private static final CacheManager CACHE_MANAGER = SpringUtils.getBean(CacheManager.class);

    /**
     * 获取缓存组内所有的KEY
     *
     * @param cacheNames 缓存组名称
     */
    public static Set<Object> keys(String cacheNames) {
        RMap<Object, Object> rmap = (RMap<Object, Object>) CACHE_MANAGER.getCache(cacheNames).getNativeCache();
        return rmap.keySet();
    }

    /**
     * 获取缓存值
     *
     * @param cacheNames 缓存组名称
     * @param key        缓存key
     */
    public static <T> T get(String cacheNames, Object key) {
        Cache.ValueWrapper wrapper = CACHE_MANAGER.getCache(cacheNames).get(key);
        boolean hit = wrapper != null;
        // 记录缓存访问
        CacheStatisticsManager.recordAccess(cacheNames, hit);
        return wrapper != null ? (T) wrapper.get() : null;
    }

    /**
     * 保存缓存值
     *
     * @param cacheNames 缓存组名称
     * @param key        缓存key
     * @param value      缓存值
     */
    public static void put(String cacheNames, Object key, Object value) {
        CACHE_MANAGER.getCache(cacheNames).put(key, value);
    }

    /**
     * 删除缓存值
     *
     * @param cacheNames 缓存组名称
     * @param key        缓存key
     */
    public static void evict(String cacheNames, Object key) {
        evict(cacheNames, key, true);
    }

    /**
     * 删除缓存值
     *
     * @param cacheNames 缓存组名称
     * @param key        缓存key
     * @param publish    是否发布同步消息
     */
    public static void evict(String cacheNames, Object key, boolean publish) {
        CACHE_MANAGER.getCache(cacheNames).evict(key);
        // 发布缓存同步消息
        if (publish) {
            CacheSyncManager.publishCacheEvict(cacheNames, key);
        }
    }

    /**
     * 清空缓存值
     *
     * @param cacheNames 缓存组名称
     */
    public static void clear(String cacheNames) {
        clear(cacheNames, true);
    }

    /**
     * 清空缓存值
     *
     * @param cacheNames 缓存组名称
     * @param publish    是否发布同步消息
     */
    public static void clear(String cacheNames, boolean publish) {
        CACHE_MANAGER.getCache(cacheNames).clear();
        // 发布缓存同步消息
        if (publish) {
            CacheSyncManager.publishCacheClear(cacheNames);
        }
    }

    /**
     * 获取所有缓存组名称
     *
     * @return 缓存组名称列表
     */
    public static java.util.Collection<String> getCacheNames() {
        return CACHE_MANAGER.getCacheNames();
    }

}
