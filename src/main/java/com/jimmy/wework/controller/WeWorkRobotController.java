package com.jimmy.wework.controller;

import com.jimmy.wework.util.WXBizJsonMsgCrypt;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/**
 * @author Jimmy
 * @date 2026/2/27 16:55
 * @description
 */
@RestController
public class WeWorkRobotController {

    @Value("${wework.token}")
    private String token;

    @Value("${wework.encodingAesKey}")
    private String encodingAesKey;

    @Value("${wework.corpId}")
    private String corpId;

    /**
     * 处理企业微信URL验证请求
     */
    @GetMapping("/")
    public String verifyUrl(
            @RequestParam("msg_signature") String msgSignature,
            @RequestParam("timestamp") String timestamp,
            @RequestParam("nonce") String nonce,
            @RequestParam("echostr") String echostr
    ) {
        try {
            WXBizJsonMsgCrypt cryptUtil = new WXBizJsonMsgCrypt(token, encodingAesKey, "");
            // 2. 验证签名并解密echostr
            String plainText = cryptUtil.VerifyURL(msgSignature, timestamp, nonce, echostr);
            // 3. 1秒内返回明文（无引号、无BOM、无换行）
            return plainText;
        } catch (Exception e) {
            // 验证失败时返回空或错误信息（企业微信会判定验证失败）
            e.printStackTrace();
            return "";
        }
    }
}
