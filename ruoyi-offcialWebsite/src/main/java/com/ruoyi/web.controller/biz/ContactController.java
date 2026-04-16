package com.ruoyi.web.controller.biz;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.pict.domain.Contact;
import com.ruoyi.pict.service.IContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

@RequiredArgsConstructor
@RestController
@RequestMapping("/contact")
public class ContactController {
/**
 * @Version：1.0.0
 * @Description：
 * @Author：1447035986@qq.com
 * @Date：2023-07-07 10:31
 */
    //查询所有数据
    private final IContactService iContactService;
    @GetMapping("/querycontact")
    public TableDataInfo<Contact> queryContact(Contact co, PageQuery pageQuery){
        TableDataInfo<Contact> contacts = iContactService.queryContact(co,pageQuery);
        return contacts;
    }
    //新增数据
    @PostMapping("/addContact")
    public R<Void> addContact(@RequestBody Contact contact){
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String format = dateFormat.format(new Date());
//        Contact contact = new Contact(coKey,coValue,format);
        int i = iContactService.addContact(contact);
        return R.ok();

    }
    //修改数据
    @PostMapping("/updatecontact")
    public R<Void> updateContact(@RequestParam long id,@RequestParam String coKey,@RequestParam String coValus){
        Contact contact = new Contact();
        contact.setId(id);
        contact.setCoKey(coKey);
        contact.setCoValue(coValus);
        return R.ok();
    }
    //批量删除
    @SaCheckPermission("contact:delete")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
    @DeleteMapping ("/{ids}")
    public R<Void> deIdContact(@PathVariable Long[] ids){
        Boolean aBoolean = iContactService.deIdContact(Arrays.asList(ids), true);
        return R.ok();
    }
    //查询需要修改的数据
    @GetMapping("/selectcontactid/{id}")
    public R<Contact> selectContactId(@PathVariable long id){
        Contact contact = iContactService.selectContactId(id);
        return R.ok(contact);
    }

}
