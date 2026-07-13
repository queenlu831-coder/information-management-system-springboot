package wtu.tlias_web_management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import wtu.tlias_web_management.pojo.Dept;
import wtu.tlias_web_management.pojo.Result;
import wtu.tlias_web_management.service.Deptservice;

import java.util.List;

@RestController
public class DeptController {

    @Autowired
    private Deptservice deptservice;

    @GetMapping("/depts")
    public Result list() {
        System.out.println("查询全部部门数据");
        List<Dept> deptList = deptservice.findall();
        return Result.success(deptList);
    }

    @GetMapping("/depts/{id}")
    public Result getById(@PathVariable Integer id) {
        Dept dept = deptservice.findById(id);
        return Result.success(dept);
    }

    @DeleteMapping("/depts")
    public Result deleteDept(@RequestParam Integer id) {
        // 这里可以调用服务层的方法来删除部门
        deptservice.deleteDept(id);
        return Result.success("删除成功");
    }

    @PostMapping("/depts")
    public Result addDept(@RequestBody Dept dept) {
        // 这里可以调用服务层的方法来添加部门
        deptservice.addDept(dept);
        return Result.success("添加成功");
    }

}
