package nsu.edu.his.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

// Auto generate by mybatis-flex, do not modify it.
public class IllTableDef extends TableDef {

    /**
     * @Classname Ill
 @Description 诊断病实体类
     */
    public static final IllTableDef ILL = new IllTableDef();

    public final QueryColumn ILL_ID = new QueryColumn(this, "ill_id");

    public final QueryColumn STATUS = new QueryColumn(this, "status");

    public final QueryColumn ICD_CODE = new QueryColumn(this, "ICD_code");

    public final QueryColumn ILL_NAME = new QueryColumn(this, "ill_name");

    public final QueryColumn ILL_TYPE = new QueryColumn(this, "ill_type");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{ILL_ID, ICD_CODE, ILL_NAME, ILL_TYPE};

    public IllTableDef() {
        super("", "ill");
    }

}
