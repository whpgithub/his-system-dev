package nsu.edu.his.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import nsu.edu.his.entity.Register;
import nsu.edu.his.mapper.RegisterMapper;
import nsu.edu.his.service.RegisterService;
import org.springframework.stereotype.Service;

/**
 * @Classname RegisterServiceImpl
 * @Description 挂号级别管理Service层实现类
 */
@Service
public class RegisterServiceImpl extends ServiceImpl<RegisterMapper, Register> implements RegisterService {
}
