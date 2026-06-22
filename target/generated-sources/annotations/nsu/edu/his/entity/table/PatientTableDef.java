package nsu.edu.his.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

// Auto generate by mybatis-flex, do not modify it.
public class PatientTableDef extends TableDef {

    /**
     * @Classname Patient
 @Description 挂号实体类
     */
    public static final PatientTableDef PATIENT = new PatientTableDef();

    public final QueryColumn ID = new QueryColumn(this, "id");

    public final QueryColumn AGE = new QueryColumn(this, "age");

    public final QueryColumn COST = new QueryColumn(this, "cost");

    public final QueryColumn NAME = new QueryColumn(this, "name");

    public final QueryColumn NOON = new QueryColumn(this, "noon");

    public final QueryColumn DOC_ID = new QueryColumn(this, "doc_id");

    public final QueryColumn STATE = new QueryColumn(this, "state");

    public final QueryColumn DEPT_ID = new QueryColumn(this, "dept_id");

    public final QueryColumn GENDER = new QueryColumn(this, "gender");

    public final QueryColumn ADDRESS = new QueryColumn(this, "address");

    public final QueryColumn SUBJECT = new QueryColumn(this, "subject");

    public final QueryColumn BIRTHDAY = new QueryColumn(this, "birthday");

    public final QueryColumn RECORD_ID = new QueryColumn(this, "record_id");

    public final QueryColumn REG_LEVEL = new QueryColumn(this, "reg_level");

    public final QueryColumn PATIENT_ID = new QueryColumn(this, "patient_id");

    public final QueryColumn PRECISE_TIME = new QueryColumn(this, "precise_time");

    public final QueryColumn SET_CATEGORY = new QueryColumn(this, "set_category");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{ID, AGE, COST, NAME, NOON, DOC_ID, STATE, DEPT_ID, GENDER, ADDRESS, SUBJECT, BIRTHDAY, RECORD_ID, REG_LEVEL, PATIENT_ID, PRECISE_TIME, SET_CATEGORY};

    public PatientTableDef() {
        super("", "patient");
    }

}
