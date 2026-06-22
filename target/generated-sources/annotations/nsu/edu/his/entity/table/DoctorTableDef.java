package nsu.edu.his.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

// Auto generate by mybatis-flex, do not modify it.
public class DoctorTableDef extends TableDef {

    /**
     * @Classname Doctor
 @Description 医生人员实体类
     */
    public static final DoctorTableDef DOCTOR = new DoctorTableDef();

    public final QueryColumn NAME = new QueryColumn(this, "name");

    public final QueryColumn DOC_ID = new QueryColumn(this, "doc_id");

    public final QueryColumn REG_ID = new QueryColumn(this, "reg_id");

    public final QueryColumn TITLE = new QueryColumn(this, "title");

    public final QueryColumn DEPT_ID = new QueryColumn(this, "dept_id");

    public final QueryColumn STATUS = new QueryColumn(this, "status");

    public final QueryColumn PASSWORD = new QueryColumn(this, "password");

    public final QueryColumn SCHEDULE = new QueryColumn(this, "schedule");

    public final QueryColumn USER_TYPE = new QueryColumn(this, "user_type");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{NAME, DOC_ID, REG_ID, TITLE, DEPT_ID, PASSWORD, SCHEDULE, USER_TYPE};

    public DoctorTableDef() {
        super("", "doctor");
    }

}
