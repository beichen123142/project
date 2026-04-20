package com.ruoyi.web.controller.biz;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.pict.domain.Contact;
import com.ruoyi.pict.service.IContactService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotEmpty;
import java.util.Arrays;

@Validated
@RequiredArgsConstructor
@RestController
@RequestMapping("/contact")
public class ContactController extends BaseController {

    private final IContactService iContactService;

    @GetMapping("/querycontact")
    public TableDataInfo<Contact> queryContact(Contact co, PageQuery pageQuery){
        return iContactService.queryContact(co, pageQuery);
    }

    @PostMapping("/addContact")
    public R<Void> addContact(@RequestBody Contact contact){
        return toAjax(iContactService.addContact(contact));
    }

    @PostMapping("/updatecontact")
    public R<Void> updateContact(@RequestBody Contact contact){
        return toAjax(iContactService.updateContact(contact));
    }

    @SaCheckPermission("contact:delete")
    @Log(title = "联系方式管理", businessType = BusinessType.DELETE)
    @DeleteMapping ("/{ids}")
    public R<Void> deIdContact(@NotEmpty(message = "主键不能为空") @PathVariable Long[] ids){
        return toAjax(iContactService.deIdContact(Arrays.asList(ids), true));
    }

    @GetMapping("/selectcontactid/{id}")
    public R<Contact> selectContactId(@PathVariable long id){
        return R.ok(iContactService.selectContactId(id));
    }

}
