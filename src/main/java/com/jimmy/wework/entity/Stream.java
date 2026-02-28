package com.jimmy.wework.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author Jimmy
 * @date 2026/2/28 16:47
 * @description
 */
@Data
public class Stream implements Serializable {

    private String id;
    private Boolean finish;
    private String content;
    private List<MsgItem> msg_item;
    private Feedback feedback;

}
