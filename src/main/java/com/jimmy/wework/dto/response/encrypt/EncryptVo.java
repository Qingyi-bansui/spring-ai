package com.jimmy.wework.dto.response.encrypt;

import lombok.Data;

import java.io.Serializable;

/**
 * @author Jimmy
 * @date 2026/2/28 15:51
 * @description
 */
@Data
public class EncryptVo implements Serializable {

    /**
     * 加密数据
     */
    private String encrypt;

    /**
     * 消息签名
     */
    private String msgsignature;

    /**
     * 时间戳,要求为秒级别的
     */
    private String timestamp;

    /**
     * 随机数，需要用回调url中的nonce
     */
    private String nonce;

}
