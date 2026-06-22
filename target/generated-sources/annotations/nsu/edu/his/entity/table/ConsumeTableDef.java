package nsu.edu.his.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

// Auto generate by mybatis-flex, do not modify it.
public class ConsumeTableDef extends TableDef {

    /**
     * @Classname Consume
 @Description 医技、药房订单实体类
     */
    public static final ConsumeTableDef CONSUME = new ConsumeTableDef();

    public final QueryColumn ID = new QueryColumn(this, "id");

    public final QueryColumn AIM = new QueryColumn(this, "aim");

    public final QueryColumn BODY = new QueryColumn(this, "body");

    public final QueryColumn TIME = new QueryColumn(this, "time");

    public final QueryColumn TYPE = new QueryColumn(this, "type");

    public final QueryColumn PRICE = new QueryColumn(this, "price");

    public final QueryColumn DEPT_ID = new QueryColumn(this, "dept_id");

    public final QueryColumn NUMBER = new QueryColumn(this, "number");

    public final QueryColumn USEAGE = new QueryColumn(this, "useage");

    public final QueryColumn EXECUTE = new QueryColumn(this, "execute");

    public final QueryColumn PAYMENT = new QueryColumn(this, "payment");

    public final QueryColumn RESULTS = new QueryColumn(this, "results");

    public final QueryColumn SUBJECT = new QueryColumn(this, "subject");

    public final QueryColumn TAKE_MED = new QueryColumn(this, "take_med");

    public final QueryColumn COST_NAME = new QueryColumn(this, "cost_name");

    public final QueryColumn RECORD_ID = new QueryColumn(this, "record_id");

    public final QueryColumn FREQUENCY = new QueryColumn(this, "frequency");

    public final QueryColumn CONSUMPTION = new QueryColumn(this, "consumption");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{ID, AIM, BODY, TIME, TYPE, PRICE, DEPT_ID, NUMBER, USEAGE, EXECUTE, PAYMENT, RESULTS, SUBJECT, TAKE_MED, COST_NAME, RECORD_ID, FREQUENCY, CONSUMPTION};

    public ConsumeTableDef() {
        super("", "consume");
    }

}
