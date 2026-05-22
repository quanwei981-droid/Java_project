package com.sky.task;

import com.sky.websocket.WebSocketServer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * WebSocket定时任务
 * 注意：此类已废弃，WebSocket消息应在业务逻辑中主动触发
 * 例如：订单创建时推送来单提醒，用户催单时推送催单提醒
 */
@Component
@Deprecated
public class WebSocketTask {
    @Autowired
    private WebSocketServer webSocketServer;

    /**
     * 已废弃：不再使用定时推送，改为在业务发生时主动推送
     * 如果需要测试WebSocket连接，可以暂时取消注释
     */
    // @Scheduled(cron = "0/5 * * * * ?")
    public void sendMessageToClient() {
        // webSocketServer.sendToAllClient("这是来自服务端的消息：" + DateTimeFormatter.ofPattern("HH:mm:ss").format(LocalDateTime.now()));
    }
}
