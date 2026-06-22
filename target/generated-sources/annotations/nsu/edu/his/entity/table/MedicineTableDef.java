package nsu.edu.his.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

// Auto generate by mybatis-flex, do not modify it.
public class MedicineTableDef extends TableDef {

    /**
     * @Classname Medicine
 @Description 药品实体类
     */
    public static final MedicineTableDef MEDICINE = new MedicineTableDef();

    public final QueryColumn ID = new QueryColumn(this, "id");

    public final QueryColumn CODE = new QueryColumn(this, "code");

    public final QueryColumn COST = new QueryColumn(this, "cost");

    public final QueryColumn NAME = new QueryColumn(this, "name");

    public final QueryColumn TYPE = new QueryColumn(this, "type");

    public final QueryColumn UNIT = new QueryColumn(this, "unit");

    public final QueryColumn DEPT_ID = new QueryColumn(this, "dept_id");

    public final QueryColumn DOSAGE = new QueryColumn(this, "dosage");

    public final QueryColumn STATUS = new QueryColumn(this, "status");

    public final QueryColumn SUBJECT = new QueryColumn(this, "subject");

    public final QueryColumn STANDARD = new QueryColumn(this, "standard");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{ID, CODE, COST, NAME, TYPE, UNIT, DEPT_ID, DOSAGE, SUBJECT, STANDARD};

    public MedicineTableDef() {
        super("", "medicine");
    }

}
