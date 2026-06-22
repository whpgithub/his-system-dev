package nsu.edu.his.controller.outdoctor;

import cn.hutool.json.JSONUtil;
import nsu.edu.his.entity.Ill;
import nsu.edu.his.entity.common.Result;
import nsu.edu.his.service.impl.IllServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Classname IllController
 * @Description 诊断结果业务
 */
@RestController
@RequestMapping("/ill")
public class IllController {

    @Autowired
    IllServiceImpl illService;

    //查询所有有效的诊断结果
    @GetMapping("/")
    public String getIllList() {
        List<Ill> list = illService.list();
        return JSONUtil.toJsonPrettyStr(Result.ok(list));
    }
}
