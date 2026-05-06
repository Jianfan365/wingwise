package wingtravel.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import wingtravel.interceptors.LoginInterceptor;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private LoginInterceptor loginInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //登录接口和注册接口不拦截
       registry.addInterceptor(loginInterceptor).excludePathPatterns("/ai/chat-stream","/ai/chat","/user/login","/user/register","/user/findPassword","/files/download/**","/api/ai/chat-stream","/api/ai/chat");
    }
}
