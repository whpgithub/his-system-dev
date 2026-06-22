package nsu.edu.his.entity.dto;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import lombok.Data;

/**
 * @Classname DoctorDTO
 * @Description 用户管理-医生信息列表DTO
 */
@Data
public class DoctorDTO {
    @Id
    @Column("doc_id")
    private Integer docId;
    private String name;
    @Column("user_type")
    private String userType;
    private String title;
    @Column("dept_id")
    private Integer deptId;
    @Column("reg_id")
    private Integer regId;
    //以下是其他实体中的对象
    private String deptName;
    private String deptType;
    private String deptFunc;
    private String regName;
}
