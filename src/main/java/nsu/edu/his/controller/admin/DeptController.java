package nsu.edu.his.controller.admin;

import cn.hutool.json.JSONUtil;
import com.mybatisflex.core.query.QueryWrapper;
import nsu.edu.his.entity.Department;
import nsu.edu.his.entity.common.Result;
import nsu.edu.his.service.impl.DepartmentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import static nsu.edu.his.entity.table.DepartmentTableDef.DEPARTMENT;


/**
 * @Classname DeptController
 * @Description 科室管理业务
 */
@RestController
@RequestMapping("/depts")
public class DeptController {

    @Autowired
    DepartmentServiceImpl departmentService;

    //查询所有有效科室
    @GetMapping("/")
    @ResponseBody
    public String getDeptsList() {
        //查询所有有效科室
        QueryWrapper query = QueryWrapper.create()
                .where(DEPARTMENT.STATUS.eq(1));
        List<Department> list = departmentService.list(query);
        System.out.println(list);
        return JSONUtil.toJsonPrettyStr(Result.ok(list));
    }

    //逻辑删除科室
    @DeleteMapping("/{id}")
    @ResponseBody
    public String removeDeptById(@PathVariable int id) {
        boolean remove = departmentService.removeById(id);
        if (remove) {
            return JSONUtil.toJsonPrettyStr(Result.success());
        }else {
            return JSONUtil.toJsonPrettyStr(Result.fail("删除失败"));
        }
    }

    //添加科室
    @PutMapping("/add")
    @ResponseBody
    public String addDept(@RequestBody Department department) {
        boolean save = departmentService.save(department);
        if (save) {
            return JSONUtil.toJsonPrettyStr(Result.success());
        } else {
            return JSONUtil.toJsonPrettyStr(Result.fail("添加失败"));
        }
    }

    //修改科室信息
    @PutMapping("/update")
    @ResponseBody
    public String updateDept(@RequestBody Department department) {
        boolean update = departmentService.updateById(department);
        if (update) {
            return JSONUtil.toJsonPrettyStr(Result.success());
        } else {
            return JSONUtil.toJsonPrettyStr(Result.fail("修改失败"));
        }
    }
}
