package com.ruoyi.common.utils.redis;

import lombok.extern.slf4j.Slf4j;
import org.redisson.api.listener.MessageListener;
import org.springframework.stereotype.Component;

/**
 * 缓存同步监听器
 * 监听Redis的发布/订阅消息，用于分布式环境下的缓存同步
 *
 * @author ruoyi
 */
@Slf4j
@Component
public class CacheSyncListener implements MessageListener<CacheSyncManager.CacheSyncMessage> {

    @Override
    public void onMessage(CharSequence channel, CacheSyncManager.CacheSyncMessage message) {
        try {
            log.debug("接收到缓存同步消息: {} - {} - {}", message.getCacheNames(), message.getKey(), message.getType());
            
            switch (message.getType()) {
                case EVICT:
                    // 清除单个缓存，不发布同步消息，避免循环
                    CacheUtils.evict(message.getCacheNames(), message.getKey(), false);
                    log.debug("执行缓存清除操作: {} - {}", message.getCacheNames(), message.getKey());
                    break;
                case CLEAR:
                    // 清空整个缓存组，不发布同步消息，避免循环
                    CacheUtils.clear(message.getCacheNames(), false);
                    log.debug("执行缓存清空操作: {}", message.getCacheNames());
                    break;
                default:
                    log.warn("未知的缓存同步消息类型: {}", message.getType());
                    break;
            }
        } catch (Exception e) {
            log.error("处理缓存同步消息失败", e);
        }
    }
}
