package com.ruoyi.web.controller.monitor;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.utils.redis.CacheStatisticsManager;
import com.ruoyi.common.utils.redis.CacheUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * 缓存监控控制器
 * 用于查看和管理缓存的使用情况
 *
 * @author ruoyi
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/monitor/cache")
public class CacheController extends BaseController {

    /**
     * 获取缓存统计信息
     */
    @PreAuthorize("@ss.hasPermi('monitor:cache:list')")
    @GetMapping("/statistics")
    public R<Map<String, CacheStatisticsManager.CacheStatistics>> getCacheStatistics() {
        // 打印缓存统计信息到日志
        CacheStatisticsManager.printStatistics();
        
        // 构建返回数据
        Map<String, CacheStatisticsManager.CacheStatistics> statisticsMap = new java.util.HashMap<>();
        for (String cacheName : CacheUtils.getCacheNames()) {
            CacheStatisticsManager.CacheStatistics statistics = CacheStatisticsManager.getStatistics(cacheName);
            if (statistics != null) {
                statisticsMap.put(cacheName, statistics);
            }
        }
        
        return R.ok(statisticsMap);
    }

    /**
     * 重置缓存统计信息
     */
    @PreAuthorize("@ss.hasPermi('monitor:cache:reset')")
    @GetMapping("/reset")
    public R<Void> resetCacheStatistics() {
        CacheStatisticsManager.resetAllStatistics();
        return R.ok();
    }

    /**
     * 清空指定缓存组
     */
    @PreAuthorize("@ss.hasPermi('monitor:cache:clear')")
    @GetMapping("/clear")
    public R<Void> clearCache(String cacheNames) {
        CacheUtils.clear(cacheNames);
        return R.ok();
    }
}
