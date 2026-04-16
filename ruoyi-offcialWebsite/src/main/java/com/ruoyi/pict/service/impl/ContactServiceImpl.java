package com.ruoyi.pict.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.pict.domain.Business;
import com.ruoyi.pict.domain.Contact;
import com.ruoyi.pict.mapper.ContactMapper;
import com.ruoyi.pict.service.IContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ContactServiceImpl implements IContactService {
    private final ContactMapper contactMapper;
    //查询所有数据
    @Override
    public TableDataInfo<Contact> queryContact(Contact co, PageQuery pageQuery) {
        LambdaQueryWrapper<Contact> lqw = buildQueryWrapper(co);
        Page<Contact> contactPage = contactMapper.selectVoPage(pageQuery.build(), lqw);
        return TableDataInfo.build(contactPage);
    }

    @Override
    public List<Contact> selectContact() {
        List<Contact> contacts = contactMapper.selectList();
        return contacts;
    }

    private LambdaQueryWrapper<Contact> buildQueryWrapper(Contact co) {
        Map<String, Object> params = co.getParams();
        LambdaQueryWrapper<Contact> lqw = Wrappers.lambdaQuery();
        lqw.like(StringUtils.isNotBlank(co.getCoKey()), Contact::getCoKey, co.getCoKey());
        lqw.eq(StringUtils.isNotBlank(co.getCoDate()), Contact::getCoDate, co.getCoDate());
        return lqw;
    }
    //新增数据
    @Override
    public int addContact(Contact contact) {
        int insert = contactMapper.insert(contact);
        return insert;
    }
    //修改数据
    @Override
    public int updateContact(Contact contact) {
        int i = contactMapper.updateById(contact);
        return i;
    }
    //批量删除
    @Override
    public Boolean deIdContact(Collection<Long> ids, Boolean isValid) {
        if(isValid){
            //TODO 做一些业务上的校验,判断是否需要校验
        }
        return contactMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public Contact selectContactId(long id) {
        LambdaQueryWrapper<Contact> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Contact::getId, id);
        Contact contact = contactMapper.selectOne(wrapper);
        return contact;
    }
/**
 * @Version：1.0.0
 * @Description：
 * @Author：1447035986@qq.com
 * @Date：2023-07-07 10:41
 */
}
