package nsu.edu.his.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import nsu.edu.his.entity.Ill;
import nsu.edu.his.mapper.IllMapper;
import nsu.edu.his.service.IllService;
import org.springframework.stereotype.Service;

/**
 * @Classname IllServiceImpl
 * @Description 诊断结果service实现类
 */
@Service
public class IllServiceImpl extends ServiceImpl<IllMapper, Ill> implements IllService {
}
