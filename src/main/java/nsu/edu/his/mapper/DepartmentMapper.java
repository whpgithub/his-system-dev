package nsu.edu.his.mapper;

import com.mybatisflex.core.BaseMapper;
import nsu.edu.his.entity.Department;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Classname DepartmentMapper
 * @Description 科室部门管理Mapper
 */
@Mapper
public interface DepartmentMapper extends BaseMapper<Department> { }
