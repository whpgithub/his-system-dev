package nsu.edu.his.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

// Auto generate by mybatis-flex, do not modify it.
public class MedrecordTableDef extends TableDef {

    /**
     * @Classname Medrecord
 @Description 问诊信息实体类
     */
    public static final MedrecordTableDef MEDRECORD = new MedrecordTableDef();

    public final QueryColumn ID = new QueryColumn(this, "id");

    public final QueryColumn TIME = new QueryColumn(this, "time");

    public final QueryColumn DOC_ID = new QueryColumn(this, "doc_id");

    public final QueryColumn CUR_ILL = new QueryColumn(this, "cur_ill");

    public final QueryColumn ALLERGY = new QueryColumn(this, "allergy");

    public final QueryColumn ICD_CODE = new QueryColumn(this, "ICD_code");

    public final QueryColumn PAST_ILL = new QueryColumn(this, "past_ill");

    public final QueryColumn PHY_EXAM = new QueryColumn(this, "phy_exam");

    public final QueryColumn RESULTS = new QueryColumn(this, "results");

    public final QueryColumn SUGGEST = new QueryColumn(this, "suggest");

    public final QueryColumn CUR_TREAT = new QueryColumn(this, "cur_treatment");

    public final QueryColumn RECORD_ID = new QueryColumn(this, "record_id");

    public final QueryColumn ATTENTION = new QueryColumn(this, "attention");

    public final QueryColumn COMPLAINT = new QueryColumn(this, "complaint");

    public final QueryColumn REGISTER_ID = new QueryColumn(this, "register_id");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{ID, TIME, DOC_ID, CUR_ILL, ALLERGY, ICD_CODE, PAST_ILL, PHY_EXAM, RESULTS, SUGGEST, CUR_TREAT, RECORD_ID, ATTENTION, COMPLAINT, REGISTER_ID};

    public MedrecordTableDef() {
        super("", "medrecord");
    }

}
