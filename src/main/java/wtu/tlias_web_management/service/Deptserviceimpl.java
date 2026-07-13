package wtu.tlias_web_management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wtu.tlias_web_management.mapper.DeptMapper;
import wtu.tlias_web_management.pojo.Dept;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class Deptserviceimpl implements Deptservice {

    @Autowired
    private DeptMapper deptMapper;

    @Override
    public List<Dept> findall() {
        return deptMapper.findall();
    }

    @Override
    public Dept findById(Integer id) {
        return deptMapper.findById(id);
    }

    @Override
    public void deleteDept(Integer id) {
        deptMapper.deleteDept(id);
    }

    @Override
    public void addDept(Dept dept) {
        LocalDateTime now = LocalDateTime.now();
        dept.setCreateTime(now);
        dept.setUpdateTime(now);
        deptMapper.addDept(dept);
    }

    public Dept getDeptById(Integer id) {
        return deptMapper.findById(id);
    }
}
