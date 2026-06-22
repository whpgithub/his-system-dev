package nsu.edu.his.util;

import cn.hutool.core.date.DateUtil;
import cn.hutool.jwt.JWT;
import cn.hutool.jwt.JWTUtil;
import nsu.edu.his.entity.dto.DoctorDTO;

/**
 * @Classname TokenUtil
 * @Description token生成工具类
 */
public class TokenUtil {

    private static final byte[] key = "HisSystem".getBytes();
    //创建token
    public static String getToken(DoctorDTO doctorInfo) {
        return JWT.create()
                .setPayload("DoctorInfo",doctorInfo)
                .setIssuedAt(DateUtil.date()) //现在签发
                .setExpiresAt(DateUtil.offsetHour(DateUtil.date(),1)) //有效期一小时
                //.setExpiresAt(DateUtil.offsetMinute(DateUtil.date(),1))// 有效期一分钟，测试用
                .setKey(key) //设置JWT的密钥
                .sign(); //对JWT进行签名
    }

    //验证token
    public static boolean verify(String token) {
        return JWT.of(token).setKey(key).validate(0);
    }

    //解析token
    public static Object parseToken(String token) {
        JWT jwt = JWTUtil.parseToken(token);
        return jwt.getPayload("DoctorInfo");
    }
}
