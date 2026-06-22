package nsu.edu.his.config;

import nsu.edu.his.interceptor.AuthInterceptor;
import nsu.edu.his.interceptor.CORSInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * @Classname WebConfig
 * @Description Web配置类
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {
    //拦截器
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new CORSInterceptor()).addPathPatterns("/**"); //跨域拦截器，必须在最上边
        registry.addInterceptor(new AuthInterceptor()); //token拦截器，测试时可以注释掉
    }
}
