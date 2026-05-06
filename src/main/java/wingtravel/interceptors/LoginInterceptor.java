package wingtravel.interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import wingtravel.utils.JwtUtil;
import wingtravel.utils.ThreadLocalUtil;

import java.util.Map;

@Component
public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        try{
            //通过响应头获取token
            String token = request.getHeader("Authorization");
            if (token!=null){
                //将token存储到ThreadLocal里面
                Map<String,Object> claims = JwtUtil.parseToken(token);
                ThreadLocalUtil.set(claims);
                return true;
            }
            else throw new Exception();
        }catch (Exception e){
            response.setStatus(401);
            //不放行
            return false;
        }
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        //移除ThreadLocal里面的数据
        ThreadLocalUtil.remove();
    }
}
