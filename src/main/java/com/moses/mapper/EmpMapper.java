package com.moses.mapper;

import com.moses.pojo.Emp;

import java.util.List;
import java.util.Map;

public interface EmpMapper {
    // 1. 根据编号查询
    Emp findById(Integer empno);

    // 2. 查询所有
    List<Emp> findAll();

    // 3. 新增
    int insert(Emp emp);

    // 4. 修改
    int update(Emp emp);

    // 5. 删除
    int delete(Integer empno);

    // 动态条件查询
    List<Emp> findByCondition(Map<String, Object> params);
    // 动态更新
    int dynamicUpdate(Emp emp);
    // 批量插⼊
    int batchInsert(List<Emp> list);
    // IN查询
    List<Emp> findByDeptnos(List<Integer> deptnos);
}
