package nsu.edu.his.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import nsu.edu.his.entity.Department;
import nsu.edu.his.mapper.DepartmentMapper;
import nsu.edu.his.service.DepartmentService;
import org.springframework.stereotype.Service;

/**
 * @Classname DepartmentServiceImpl
 * @Description 科室管理service层实现类
 */
@Service
public class DepartmentServiceImpl extends ServiceImpl<DepartmentMapper, Department> implements DepartmentService {
}
