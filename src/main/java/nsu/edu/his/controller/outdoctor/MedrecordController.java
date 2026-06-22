package nsu.edu.his.controller.outdoctor;

import cn.hutool.json.JSONUtil;
import com.mybatisflex.core.query.QueryWrapper;
import nsu.edu.his.entity.Medrecord;
import nsu.edu.his.entity.common.Result;
import nsu.edu.his.service.impl.MedrecordServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import static nsu.edu.his.entity.table.MedrecordTableDef.MEDRECORD;

/**
 * @Classname MedrecordController
 * @Description 门诊医生病历首页业务
 */
@RestController
@RequestMapping("/outdoctors")
public class MedrecordController {

    @Autowired
    MedrecordServiceImpl medrecordService;

    //查询指定病人的问诊信息，查询结果允许为null
    @GetMapping("/{recordId}")
    @ResponseBody
    public String searchMedRecordByRecordId(@PathVariable Integer recordId) {
        QueryWrapper wrapper = QueryWrapper.create()
                .where(MEDRECORD.RECORD_ID.eq(recordId));
        Medrecord one = medrecordService.getOne(wrapper);
        return JSONUtil.toJsonPrettyStr(Result.ok(one));
    }

    //添加或更新指定病人的病历信息
    @PostMapping("/")
    @ResponseBody
    public String saveOrUpdateMedrecord(@RequestBody Medrecord info) {
        try {
            boolean b = medrecordService.saveOrUpdate(info);
            if (b) {
                return JSONUtil.toJsonPrettyStr(Result.success());
            } else {
                return JSONUtil.toJsonPrettyStr(Result.fail("操作失败"));
            }
        } catch(Exception e) {
            return JSONUtil.toJsonPrettyStr(Result.error(e.getMessage()));
        }
    }
}
