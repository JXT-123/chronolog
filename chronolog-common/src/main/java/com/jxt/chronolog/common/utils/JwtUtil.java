package com.jxt.chronolog.common.utils;


import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.interfaces.DecodedJWT;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * @description: JWT 工具类: 生成、解析和验证JWT令牌
 * @author: JXT
 * @date: 2025-09-11 21:58
 * @version: 1.0
 */

public class JwtUtil {

    // 密钥, 至少256位(32个字符)
    private static final String SECRET = "JxtMallJwtSecretKey0000000000000";

    // 使用HMAC256算法
    private static final Algorithm ALGORITHM = Algorithm.HMAC256(SECRET);

    // token 有效期: 15min (60 * 60 * 15 *1000)
    private static final long EXPIRE_TIME_MS = 54000000;

    // refresh token有效期: 7d (60 * 60 * 1000 * 24 * 7)
    private static final long REFRESH_EXPIRE_TIME_MS = 604800000;


    /**
     * 生成JWT令牌
     * @param subject 用户名或者ID
     * @return JWT令牌字符串
     */
    public static String generateToken(String subject){

        return JWT.create()
                .withSubject(subject) // 用户标识：ID或用户名等
                .withIssuedAt(new Date()) // 签发时间
                .withExpiresAt(new Date(System.currentTimeMillis()+EXPIRE_TIME_MS)) // 过期时间
                .sign(ALGORITHM);// 签名
    }

    /**
     * 验证解析 token
     * @param token 令牌
     * @return 用户ID
     * */
    public static String verifyToken(String token) throws JWTDecodeException {
        // 自动验证过期时间和签名
        DecodedJWT jwt = JWT.require(ALGORITHM).build().verify(token);
        // 返回用户ID
        return jwt.getSubject();
    }


    /**
     * 生成Refresh Token
     * @param subject 用户名或者ID
     * @param jti JWT ID
     * @return JWT令牌字符串
     */
    public static String generateRefreshToken(String subject,String jti){

        return JWT.create()
                .withSubject(subject)
                .withJWTId(jti)
                .withIssuedAt(new Date()) // 签发时间
                .withExpiresAt(new Date(System.currentTimeMillis()+REFRESH_EXPIRE_TIME_MS)) // 过期时间
                .sign(ALGORITHM);// 签名

    }

    public static Map<String,String> verifyRefreshToken(String token){

        // 自动验证过期时间和签名
        DecodedJWT jwt = JWT.require(ALGORITHM).build().verify(token);

        Map<String,String> map = new HashMap<>();
        map.put("jti",jwt.getId());
        map.put("subject",jwt.getSubject());

        return map;
    }


}
