package com.ruoyi.common.utils.redis;

import com.google.common.hash.BloomFilter;
import com.google.common.hash.Funnels;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

/**
 * 缓存穿透防护工具类
 * 使用布隆过滤器和缓存空值的方式防止缓存穿透
 *
 * @author ruoyi
 */
@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class CachePenetrationGuard {

    // 布隆过滤器，用于判断数据是否可能存在
    private static final BloomFilter<String> BLOOM_FILTER = BloomFilter.create(
            Funnels.stringFunnel(StandardCharsets.UTF_8),
            1000000, // 预计插入的元素数量
            0.01     // 期望的误判率
    );

    /**
     * 检查键是否可能存在
     * @param key 缓存键
     * @return 是否可能存在
     */
    public static boolean mightExist(String key) {
        return BLOOM_FILTER.mightContain(key);
    }

    /**
     * 将键添加到布隆过滤器
     * @param key 缓存键
     */
    public static void addKey(String key) {
        BLOOM_FILTER.put(key);
    }

    /**
     * 获取缓存，如果缓存不存在则从数据源获取，并处理缓存穿透
     * @param cacheNames 缓存组名称
     * @param key 缓存键
     * @param dataProvider 数据提供者，当缓存不存在时调用
     * @param <T> 数据类型
     * @return 数据
     */
    public static <T> T getWithGuard(String cacheNames, Object key, DataProvider<T> dataProvider) {
        String keyStr = key.toString();
        
        // 1. 检查布隆过滤器，如果不存在则直接返回null
        if (!mightExist(keyStr)) {
            log.debug("布隆过滤器判断键不存在: {}", keyStr);
            return null;
        }
        
        // 2. 从缓存获取数据
        T data = CacheUtils.get(cacheNames, key);
        if (data != null) {
            // 检查是否是空值
            if (isNullValue(data)) {
                return null;
            }
            return data;
        }
        
        // 3. 从数据源获取数据
        data = dataProvider.get();
        
        if (data != null) {
            // 4. 数据存在，存入缓存
            CacheUtils.put(cacheNames, key, data);
            // 添加到布隆过滤器
            addKey(keyStr);
        } else {
            // 5. 数据不存在，缓存空值，设置较短的过期时间
            CacheUtils.put(cacheNames, key, new CacheNullValue());
        }
        
        return data;
    }

    /**
     * 检查值是否为空值
     * @param value 要检查的值
     * @return 是否为空值
     */
    public static boolean isNullValue(Object value) {
        return value instanceof CacheNullValue;
    }

    /**
     * 缓存空值类
     */
    public static class CacheNullValue {
    }

    /**
     * 数据提供者接口
     * @param <T> 数据类型
     */
    @FunctionalInterface
    public interface DataProvider<T> {
        T get();
    }
}
