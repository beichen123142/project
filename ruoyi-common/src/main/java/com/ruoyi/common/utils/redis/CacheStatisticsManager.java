package com.ruoyi.common.utils.redis;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 缓存统计管理器
 * 用于监控和统计缓存的使用情况，包括命中率、访问次数等
 *
 * @author ruoyi
 */
@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class CacheStatisticsManager {

    private static final ConcurrentMap<String, CacheStatistics> STATISTICS_MAP = new ConcurrentHashMap<>();

    /**
     * 记录缓存访问
     * @param cacheNames 缓存组名称
     * @param hit 是否命中
     */
    public static void recordAccess(String cacheNames, boolean hit) {
        CacheStatistics statistics = STATISTICS_MAP.computeIfAbsent(cacheNames, k -> new CacheStatistics());
        statistics.access.incrementAndGet();
        if (hit) {
            statistics.hit.incrementAndGet();
        }
    }

    /**
     * 获取缓存统计信息
     * @param cacheNames 缓存组名称
     * @return 缓存统计信息
     */
    public static CacheStatistics getStatistics(String cacheNames) {
        return STATISTICS_MAP.get(cacheNames);
    }

    /**
     * 重置缓存统计信息
     * @param cacheNames 缓存组名称
     */
    public static void resetStatistics(String cacheNames) {
        STATISTICS_MAP.remove(cacheNames);
        log.info("重置缓存统计信息: {}", cacheNames);
    }

    /**
     * 重置所有缓存统计信息
     */
    public static void resetAllStatistics() {
        STATISTICS_MAP.clear();
        log.info("重置所有缓存统计信息");
    }

    /**
     * 打印缓存统计信息
     */
    public static void printStatistics() {
        log.info("=== 缓存统计信息 ===");
        STATISTICS_MAP.forEach((cacheNames, statistics) -> {
            double hitRate = statistics.access.get() > 0 ? 
                (double) statistics.hit.get() / statistics.access.get() * 100 : 0;
            log.info("缓存组: {}, 访问次数: {}, 命中次数: {}, 命中率: {:.2f}%",
                cacheNames, statistics.access.get(), statistics.hit.get(), hitRate);
        });
        log.info("==================");
    }

    /**
     * 缓存统计信息类
     */
    public static class CacheStatistics {
        private final AtomicLong access = new AtomicLong(0); // 访问次数
        private final AtomicLong hit = new AtomicLong(0);     // 命中次数

        public long getAccess() {
            return access.get();
        }

        public long getHit() {
            return hit.get();
        }

        public double getHitRate() {
            return access.get() > 0 ? (double) hit.get() / access.get() * 100 : 0;
        }
    }
}
