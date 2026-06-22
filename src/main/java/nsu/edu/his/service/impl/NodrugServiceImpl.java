package nsu.edu.his.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import nsu.edu.his.entity.Nodrug;
import nsu.edu.his.mapper.NodrugMapper;
import nsu.edu.his.service.NodrugService;
import org.springframework.stereotype.Service;

/**
 * @Classname NodrugServiceImpl
 * @Description 医技列表service实现类
 */
@Service
public class NodrugServiceImpl extends ServiceImpl<NodrugMapper, Nodrug> implements NodrugService {
}
