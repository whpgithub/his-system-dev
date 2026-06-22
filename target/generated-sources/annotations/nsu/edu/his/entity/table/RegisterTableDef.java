package nsu.edu.his.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

// Auto generate by mybatis-flex, do not modify it.
public class RegisterTableDef extends TableDef {

    /**
     * @Classname Register
 @Description 挂号级别表
     */
    public static final RegisterTableDef REGISTER = new RegisterTableDef();

    public final QueryColumn REG_ID = new QueryColumn(this, "reg_id");

    public final QueryColumn STATUS = new QueryColumn(this, "status");

    public final QueryColumn REG_COST = new QueryColumn(this, "reg_cost");

    public final QueryColumn SUBJECT = new QueryColumn(this, "subject");

    public final QueryColumn REG_LEVEL = new QueryColumn(this, "reg_level");

    public final QueryColumn REG_LIMIT = new QueryColumn(this, "reg_limit");

    public final QueryColumn REG_ORDER = new QueryColumn(this, "reg_order");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{REG_ID, REG_COST, SUBJECT, REG_LEVEL, REG_LIMIT, REG_ORDER};

    public RegisterTableDef() {
        super("", "register");
    }

}
