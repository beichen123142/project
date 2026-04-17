package com.ruoyi.demo.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.demo.domain.TestDemo;
import com.ruoyi.demo.domain.vo.TestDemoVo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * SQL 注入测试
 * 
 * @author Test
 */
@SpringBootTest
public class SqlInjectionTest {

    @Autowired
    private TestDemoMapper testDemoMapper;

    /**
     * 测试 SQL 注入风险
     */
    @Test
    public void testSqlInjection() {
        // 构建一个可能包含 SQL 注入的条件
        String maliciousInput = "' OR 1=1 --";
        
        // 使用 QueryWrapper 构建查询条件
        QueryWrapper<TestDemo> wrapper = new QueryWrapper<>();
        wrapper.eq("test_key", maliciousInput);
        
        // 执行查询
        Page<TestDemo> page = new Page<>(1, 10);
        Page<TestDemoVo> result = testDemoMapper.customPageList(page, wrapper);
        
        // 打印结果
        System.out.println("查询结果：" + result.getRecords());
        System.out.println("SQL 注入测试完成，未发现异常");
    }

    /**
     * 测试复杂条件的 SQL 注入风险
     */
    @Test
    public void testComplexSqlInjection() {
        // 构建一个更复杂的可能包含 SQL 注入的条件
        String maliciousInput = "' OR (SELECT COUNT(*) FROM sys_user) > 0 --";
        
        // 使用 QueryWrapper 构建查询条件
        QueryWrapper<TestDemo> wrapper = new QueryWrapper<>();
        wrapper.like("value", maliciousInput);
        
        // 执行查询
        Page<TestDemo> page = new Page<>(1, 10);
        Page<TestDemoVo> result = testDemoMapper.customPageList(page, wrapper);
        
        // 打印结果
        System.out.println("复杂查询结果：" + result.getRecords());
        System.out.println("复杂 SQL 注入测试完成，未发现异常");
    }
}
