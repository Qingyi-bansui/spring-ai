package com.jimmy.wework.controller;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jimmy.wework.dto.request.WeWorkMessageDto;
import com.jimmy.wework.dto.response.StreamRespVo;
import com.jimmy.wework.dto.response.TextRespVo;
import com.jimmy.wework.dto.response.encrypt.EncryptVo;
import com.jimmy.wework.entity.Stream;
import com.jimmy.wework.entity.Text;
import com.jimmy.wework.util.WXBizJsonMsgCrypt;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

/**
 * @author Jimmy
 * @date 2026/2/27 16:55
 * @description
 */
@RestController
public class WeWorkRobotController {

    @Value("${wework.token:2oKC2MLME9dGNYjqSn}")
    private String token;

    @Value("${wework.encodingAesKey:3wjFQBhYN1zGkKoXNCXKmWzsin77jLhgK5kNPYhTKPo}")
    private String encodingAesKey;

    /**
     * 处理企业微信URL验证请求
     */
    @GetMapping(path = "/")
    public String verifyUrl(@RequestParam(name = "echostr") String echostr) {
        return echostr;
    }

    @PostMapping(path = "/")
    public String reveiveMsg(
            @RequestParam("msg_signature") String msgSignature,
            @RequestParam("timestamp") String timestamp,
            @RequestParam("nonce") String nonce,
            @RequestBody String payload
    ) {
        String result = "";
        try {
            System.out.println(payload);
            WXBizJsonMsgCrypt cryptUtil = new WXBizJsonMsgCrypt(token, encodingAesKey, "");
            // 2. 验证签名并解密echostr
            String plainText = cryptUtil.DecryptMsg(msgSignature, timestamp, nonce, payload);
            System.out.println("企微机器人回调获取消息:" + plainText);
            // 3. 1秒内返回明文（无引号、无BOM、无换行）

            WeWorkMessageDto weWorkMessageDto = JSONObject.parseObject(plainText, WeWorkMessageDto.class);
            String chatId = weWorkMessageDto.getChatId();
            String responseUrl = weWorkMessageDto.getResponseUrl();
            if (chatId == null) {
                // 私聊
                String msgType = weWorkMessageDto.getMsgType();
                StreamRespVo streamRespVo = new StreamRespVo();
                switch (msgType){
                    case "text":
                        // 纯文本消息
                        streamRespVo.setMsgtype("stream");
                        Stream stream = new Stream();
                        stream.setId(weWorkMessageDto.getMsgId());
                        stream.setFinish(Boolean.TRUE);
                        stream.setContent("暂时没有关联ai，智能默认回复消息!");
                        streamRespVo.setStream(stream);
                        break;
                    case "image":
                        // 图片消息
                        break;
                    case "voice":
                        // 语音消息
                        break;
                    case "file":
                        // 文件消息
                        break;
                    case "video":
                        // 视频消息
                        break;
                    default:
                        // 其他消息
                        break;
                }
                System.out.println("企微机器人回复消息:" + JSONObject.toJSONString(streamRespVo));
                result = cryptUtil.EncryptMsg(JSONObject.toJSONString(streamRespVo), timestamp, nonce);
                System.out.println("企微机器人回调返回加密消息:" + result);
            } else {
                // 群聊
            }

//            okhttp3.RequestBody body = okhttp3.RequestBody.create(result, MediaType.parse("application/json"));
//            Request build = new Request.Builder().url(responseUrl).post(body).build();
//            OkHttpClient client = new OkHttpClient();
//            Response execute = client.newCall(build).execute();
//            System.out.println("企微机器人回调返回结果:" + Objects.requireNonNull(execute.body()).string());
            return result;
        } catch (Exception e) {
            // 验证失败时返回空或错误信息（企业微信会判定验证失败）
            e.printStackTrace();
            return "";
        }
    }
}
