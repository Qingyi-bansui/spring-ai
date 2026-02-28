package com.jimmy.wework.dto.request;

import com.jimmy.wework.entity.Text;
import lombok.Data;

/**
 * @author Jimmy
 * @date 2026/2/28 15:20
 * @description
 */
@Data
public class WeWorkMessageDto {

    /**
     * 消息ID
     */
    private String msgId;

    /**
     * 机器人ID
     */
    private String aibotId;

    /**
     * 会话ID（群聊/单聊ID）
     */
    private String chatId;

    /**
     * 会话类型（group=群聊，single=单聊）
     */
    private String chatType;

    /**
     * 发送者信息
     */
    private FromDTO from;

    /**
     * 被动回复消息的URL
     */
    private String responseUrl;

    /**
     * 消息类型（text=文本，image=图片等）
     */
    private String msgType;

    /**
     * 文本消息内容（msgtype=text 时有效）
     */
    private Text text;

    /**
     * 引用的消息内容
     */
    private QuoteDTO quote;

    // ==================== 内部嵌套 DTO ====================

    /**
     * 发送者信息 DTO
     */
    @Data
    public static class FromDTO {
        /**
         * 发送者企业微信账号ID
         */
        private String userId;
    }

    /**
     * 引用消息 DTO
     */
    @Data
    public static class QuoteDTO {
        /**
         * 引用消息类型
         */
        private String msgType;

        /**
         * 引用的文本消息内容
         */
        private Text text;
    }
}
