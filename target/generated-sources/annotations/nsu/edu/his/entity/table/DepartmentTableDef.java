package nsu.edu.his.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

// Auto generate by mybatis-flex, do not modify it.
public class DepartmentTableDef extends TableDef {

    /**
     * @Classname Department
 @Description 科室实体类
     */
    public static final DepartmentTableDef DEPARTMENT = new DepartmentTableDef();

    public final QueryColumn DEPT_ID = new QueryColumn(this, "dept_id");

    public final QueryColumn STATUS = new QueryColumn(this, "status");

    public final QueryColumn DEPT_FUNC = new QueryColumn(this, "dept_func");

    public final QueryColumn DEPT_NAME = new QueryColumn(this, "dept_name");

    public final QueryColumn DEPT_TYPE = new QueryColumn(this, "dept_type");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{DEPT_ID, DEPT_FUNC, DEPT_NAME, DEPT_TYPE};

    public DepartmentTableDef() {
        super("", "dept");
    }

}
