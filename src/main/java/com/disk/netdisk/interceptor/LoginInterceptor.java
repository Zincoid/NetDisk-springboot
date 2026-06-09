package com.disk.netdisk.interceptor;

import com.alibaba.fastjson.JSONObject;
import com.disk.netdisk.pojo.result.Result;
import com.disk.netdisk.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
@Component
public class LoginInterceptor implements HandlerInterceptor {
    public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) throws Exception {
        String url = req.getRequestURL().toString();
        log.info("URL: {}",url);

        if(url.contains("/user/login")){
            log.info("登录操作,放行.");
            return true;
        }

        if(url.contains("/user/register")){
            log.info("注册操作,放行.");
            return true;
        }

        String jwt = req.getHeader("token");
        if(!StringUtils.hasLength(jwt)){
            log.info("Token为空,未登录.");
            Result error = Result.fail().addMsg("NOT_LOGIN");
            String notLogin = JSONObject.toJSONString(error);
            res.getWriter().write(notLogin);
            return false;
        }

        try {
            JwtUtil.parseJWT(jwt);
        } catch (Exception e) {
            e.printStackTrace();
            log.info("解析令牌失败.");
            Result error = Result.fail().addMsg("NOT_LOGIN");
            String notLogin = JSONObject.toJSONString(error);
            res.getWriter().write(notLogin);
            return false;
        }

        log.info("令牌: {}",jwt);
        log.info("令牌合法,放行.");
        return true;
    }
}