package nsu.edu.his.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

// Auto generate by mybatis-flex, do not modify it.
public class NodrugTableDef extends TableDef {

    /**
     * @Classname Nodrug
 @Description 医技列表实体类
     */
    public static final NodrugTableDef NODRUG = new NodrugTableDef();

    public final QueryColumn ID = new QueryColumn(this, "id");

    public final QueryColumn CODE = new QueryColumn(this, "code");

    public final QueryColumn NAME = new QueryColumn(this, "name");

    public final QueryColumn PRICE = new QueryColumn(this, "price");

    public final QueryColumn DEPT_ID = new QueryColumn(this, "dept_id");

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
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{ID, CODE, NAME, PRICE, DEPT_ID, SUBJECT, STANDARD};

    public NodrugTableDef() {
        super("", "nondrug");
    }

}
