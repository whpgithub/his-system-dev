package nsu.edu.his.mapper;

import com.mybatisflex.core.BaseMapper;
import nsu.edu.his.entity.Patient;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Classname PatientMapper
 * @Description 患者列表Mapper
 */
@Mapper
public interface PatientMapper extends BaseMapper<Patient> {
}
