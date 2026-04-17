package com.ruoyi.web.controller.biz;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.annotation.RepeatSubmit;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.pict.domain.Contact;
import com.ruoyi.pict.service.IContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/contact")
public class ContactController extends BaseController {
/**
 * @Version：1.0.0
 * @Description：联系方式管理控制器
 * @Author：1447035986@qq.com
 * @Date：2023-07-07 10:31
 */
    private final IContactService iContactService;

    /**
     * 查询联系方式列表
     */
    @SaCheckPermission("contact:list")
    @GetMapping("/querycontact")
    public TableDataInfo<Contact> queryContact(Contact co, PageQuery pageQuery){
        return iContactService.queryContact(co, pageQuery);
    }

    /**
     * 新增联系方式
     */
    @SaCheckPermission("contact:add")
    @Log(title = "联系方式管理", businessType = BusinessType.INSERT)
    @RepeatSubmit
    @PostMapping("/addContact")
    public R<Void> addContact(@RequestBody Contact contact){
        contact.setCoDate(DateUtils.getTime());
        return toAjax(iContactService.addContact(contact));
    }

    /**
     * 修改联系方式
     */
    @SaCheckPermission("contact:edit")
    @Log(title = "联系方式管理", businessType = BusinessType.UPDATE)
    @RepeatSubmit
    @PutMapping("/updatecontact")
    public R<Void> updateContact(@RequestBody Contact contact){
        return toAjax(iContactService.updateContact(contact));
    }

    /**
     * 批量删除联系方式
     *
     * @param ids 主键串
     */
    @SaCheckPermission("contact:delete")
    @Log(title = "联系方式管理", businessType = BusinessType.DELETE)
    @DeleteMapping ("/{ids}")
    public R<Void> deIdContact(@PathVariable Long[] ids){
        return toAjax(iContactService.deIdContact(Arrays.asList(ids), true));
    }

    /**
     * 获取联系方式详细信息
     *
     * @param id 主键
     */
    @SaCheckPermission("contact:query")
    @GetMapping("/selectcontactid/{id}")
    public R<Contact> selectContactId(@PathVariable long id){
        return R.ok(iContactService.selectContactId(id));
    }

}
