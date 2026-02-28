package com.jimmy.wework.dto.response;

import com.jimmy.wework.entity.Text;
import lombok.Data;

import java.io.Serializable;

/**
 * @author Jimmy
 * @date 2026/2/28 15:44
 * @description
 */
@Data
public class TextRespVo implements Serializable {

    private String msgtype;
    private Text text;

}
