package com.ruoyi.pict.service;

import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.pict.domain.Business;
import com.ruoyi.pict.domain.Contact;

import java.util.Collection;
import java.util.List;

public interface IContactService {
/**
 * @Version：1.0.0
 * @Description：
 * @Author：1447035986@qq.com
 * @Date：2023-07-07 10:41
 */
    //查询所有数据并分页
    TableDataInfo<Contact> queryContact(Contact co, PageQuery pageQuery);
    //查询所有数据并
    List<Contact> selectContact();
    //新增数据
    int addContact(Contact contact);
    //修改数据
    int updateContact(Contact contact);
    //批量删除
    Boolean deIdContact(Collection<Long> ids, Boolean isValid);
    //查询需要修改的数据
    Contact selectContactId(long id);
}
