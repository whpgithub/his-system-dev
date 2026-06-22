package nsu.edu.his.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import nsu.edu.his.entity.Medicine;
import nsu.edu.his.mapper.MedicineMapper;
import nsu.edu.his.service.MedicineService;
import org.springframework.stereotype.Service;

/**
 * @Classname MedicineServiceImpl
 * @Description 药品管理service层实现类
 */
@Service
public class MedicineServiceImpl extends ServiceImpl<MedicineMapper, Medicine> implements MedicineService {
}
