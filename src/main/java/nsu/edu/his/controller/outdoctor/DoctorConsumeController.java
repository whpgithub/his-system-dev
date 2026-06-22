package nsu.edu.his.controller.outdoctor;

import cn.hutool.core.date.DateUtil;
import cn.hutool.json.JSONUtil;
import nsu.edu.his.entity.Consume;
import nsu.edu.his.entity.common.Result;
import nsu.edu.his.service.impl.ConsumeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @Classname DoctorConsumeController
 * @Description 门诊医生发送请求订单业务
 */
@RestController
@RequestMapping("/outdoctors/consume")
public class DoctorConsumeController {

    @Autowired
    private ConsumeServiceImpl consumeService;

    //同时用于药房和医技
    //门诊医生创建consume订单
    @PutMapping("/")
    @ResponseBody
    public String doctorChoose(@RequestBody Consume consume) {
        //形参非常依赖record_id，是核心筛选项，必填
        //固定创建时间
        consume.setTime(DateUtil.date());
        //按顺序：退费标记、支付标记、执行标记
        consume.setTakeMed(0);
        consume.setPayment(0);
        consume.setExecute(0);
        try{
            boolean b = consumeService.saveOrUpdate(consume);
            if (b) {
                return JSONUtil.toJsonPrettyStr(Result.success());
            } else {
                return JSONUtil.toJsonPrettyStr(Result.fail("更新失败"));
            }
        } catch(Exception e) {
            return JSONUtil.toJsonPrettyStr(Result.error(e.getMessage()));
        }
    }
}
