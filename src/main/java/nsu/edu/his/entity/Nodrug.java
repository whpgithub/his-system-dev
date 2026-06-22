package nsu.edu.his.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import lombok.Data;

/**
 * @Classname Nodrug
 * @Description 医技列表实体类
 */
@Data
@Table("nondrug")
public class Nodrug {
    @Id(keyType = KeyType.Auto)
    private Integer id;
    private String code;
    private String name;
    private Float price;
    private String standard;
    @Column("dept_id")
    private Integer deptId;
    private String subject;
    @Column(isLogicDelete = true)
    private Integer status;
}
