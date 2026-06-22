package nsu.edu.his.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import nsu.edu.his.entity.Medrecord;
import nsu.edu.his.mapper.MedrecordMapper;
import nsu.edu.his.service.MedrecordService;
import org.springframework.stereotype.Service;

/**
 * @Classname MedrecordServiceImpl
 * @Description medrecord service接口实现类
 */
@Service
public class MedrecordServiceImpl extends ServiceImpl<MedrecordMapper, Medrecord> implements MedrecordService {
}
