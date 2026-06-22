package nsu.edu.his.controller.authorization;

import cn.hutool.json.JSONUtil;
import com.mybatisflex.core.query.QueryWrapper;
import nsu.edu.his.entity.Doctor;
import nsu.edu.his.entity.common.Result;
import nsu.edu.his.entity.dto.DoctorDTO;
import nsu.edu.his.entity.dto.LoginDTO;
import nsu.edu.his.interceptor.SkipAuth;
import nsu.edu.his.service.impl.DoctorServiceImpl;
import nsu.edu.his.util.TokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import static nsu.edu.his.entity.table.DoctorTableDef.DOCTOR;

/**
 * @Classname AuthController
 * @Description 用户登录业务
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    DoctorServiceImpl doctorService;

    @PostMapping("/")
    @ResponseBody
    @SkipAuth //不受拦截器限制
    //登录接口
    public String login(@RequestBody LoginDTO login) {
        QueryWrapper queryWrapper = QueryWrapper.create()
                .where(DOCTOR.DOC_ID.eq(login.getId()))
                .and(DOCTOR.PASSWORD.eq(login.getPassword()));
        try {
            Doctor doctor = doctorService.getOne(queryWrapper);
            if(doctor != null) {
                DoctorDTO doctorInfo = doctorService.selectDoctorById(doctor.getDocId());
                String token = TokenUtil.getToken(doctorInfo);
                return JSONUtil.toJsonPrettyStr(Result.ok(token));
            } else {
                return JSONUtil.toJsonPrettyStr(Result.fail("账号或密码错误"));
            }
        } catch (Exception e) {
            return JSONUtil.toJsonPrettyStr(Result.error(e.getMessage()));
        }
    }

    //解析token
    @PutMapping("/")
    @ResponseBody
    @SkipAuth
    public String parse(@RequestBody String token) {
        Result<Object> ok = Result.ok(TokenUtil.parseToken(token));
        return JSONUtil.toJsonPrettyStr(ok);
    }
}
