package com.jimmy.wework.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * @author Jimmy
 * @date 2026/2/28 15:46
 * @description
 */
@Data
public class Text implements Serializable {
    /**
     * 文本内容（包含@机器人的内容）
     */
    private String content;
}
