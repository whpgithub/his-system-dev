package nsu.edu.his.mapper;

import com.mybatisflex.core.BaseMapper;
import nsu.edu.his.entity.Medicine;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Classname MedicineMapper
 * @Description 药品Mapper
 */
@Mapper
public interface MedicineMapper extends BaseMapper<Medicine> {
}
