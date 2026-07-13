package wtu.tlias_web_management.service;

import org.springframework.stereotype.Service;
import wtu.tlias_web_management.pojo.Dept;

import java.util.List;

public interface Deptservice {
    List<Dept> findall();

    Dept findById(Integer id);

    void deleteDept(Integer id);

    void addDept(Dept dept);

    Dept getDeptById(Integer id);
}
