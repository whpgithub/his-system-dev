package nsu.edu.his.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import lombok.Data;

/**
 * @Classname Ill
 * @Description 诊断病实体类
 */
@Data
@Table("ill")
public class Ill {
    @Id
    @Column("ill_id")
    private String illId;
    @Column("ill_name")
    private String illName;
    @Column("ICD_code")
    private String icdCode;
    @Column("ill_type")
    private String illType;
    @Column(isLogicDelete = true)
    private Integer status;
}
