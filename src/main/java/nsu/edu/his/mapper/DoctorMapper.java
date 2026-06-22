package nsu.edu.his.mapper;

import com.mybatisflex.core.BaseMapper;
import nsu.edu.his.entity.Doctor;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Classname DoctorMapper
 * @Description 医护人员Mapper
 */
@Mapper
public interface DoctorMapper extends BaseMapper<Doctor> {

}
