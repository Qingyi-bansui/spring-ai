package com.jimmy.wework.dto.response;

import com.jimmy.wework.entity.Stream;
import com.jimmy.wework.entity.Text;
import lombok.Data;

import java.io.Serializable;

/**
 * @author Jimmy
 * @date 2026/2/28 16:53
 * @description
 */
@Data
public class StreamRespVo implements Serializable {

    private String msgtype;
    private Stream stream;

}
