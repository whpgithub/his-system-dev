package nsu.edu.his.config;

import com.mybatisflex.core.FlexGlobalConfig;
import com.mybatisflex.spring.boot.MyBatisFlexCustomizer;
import lombok.extern.slf4j.Slf4j;
import com.mybatisflex.core.audit.AuditManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

/**
 * className: MybatisFlexConfig
 * description: MybatisFlexConfig配置类
 */
@Configuration
@Slf4j
public class MybatisFlexConfig implements MyBatisFlexCustomizer {

    private static final Logger logger = LoggerFactory.getLogger("mybatis-flex-sql");

    @Override
    public void customize(FlexGlobalConfig flexGlobalConfig) {
        //开启审计功能
        AuditManager.setAuditEnable(true);
        //设置sql审计收集器
        AuditManager.setMessageCollector(auditMessage ->
                logger.info("{},{}ms",auditMessage.getFullSql(),auditMessage.getElapsedTime())
        );
        //设置数据库正常时的值
        flexGlobalConfig.setNormalValueOfLogicDelete(1);
        //设置数据已被删除时的值
        flexGlobalConfig.setDeletedValueOfLogicDelete(0);
    }
}
