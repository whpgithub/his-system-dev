package nsu.edu.his.mapper;

import com.mybatisflex.core.BaseMapper;
import nsu.edu.his.entity.Consume;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Classname ConsumeMapper
 * @Description 医技、药房订单表mapper
 */
@Mapper
public interface ConsumeMapper extends BaseMapper<Consume> {
}