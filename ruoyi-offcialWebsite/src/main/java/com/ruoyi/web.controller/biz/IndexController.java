package com.ruoyi.web.controller.biz;

import cn.dev33.satoken.annotation.SaIgnore;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.pict.domain.News;
import com.ruoyi.pict.service.IRotationService;
import com.ruoyi.pict.service.impl.IndexImpl;
import com.ruoyi.system.domain.SysOss;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

/**
 * @Version：1.0.0
 * @Description：
 * @Author：1447035986@qq.com
 * @Date：2023-07-12 17:26
 */
@RequestMapping
@RequiredArgsConstructor
@Controller
@Slf4j
public class IndexController {
    private final IndexImpl index;
    private final IRotationService iRotationService;
    @SaIgnore
    @GetMapping(value = {"/","/home/index"})
    public String test(ModelMap mmap) {
        List<SysOss> images = new ArrayList<>();
        News news = new News();
        PageQuery query = new PageQuery();
        TableDataInfo<News> tab = index.selectColumn(news, query);
        List<News> rows = tab.getRows();
        for (int i = 0; i <= 1; i++) {
            for (News news1 : rows) {
                if (news1.getNewsColumn().equals("企业文化")) {
                    mmap.put("wenhua", news1);
                } else if (news1.getNewsColumn().equals("公司信息")) {
                    mmap.put("gsxx", news1);
                }else if (news1.getNewsColumn().equals("服务范围")) {
                    mmap.put("fwfw", news1);
                }else if (news1.getNewsColumn().equals("服务宗旨")) {
                    mmap.put("fwzz", news1);
                }else if (news1.getNewsColumn().equals("工作原则")) {
                    mmap.put("gzyz", news1);
                }else if (news1.getNewsColumn().equals("自身优势")) {
                    mmap.put("zsys", news1);
                }else if (news1.getNewsColumn().equals("备案号")) {
                    mmap.put("bah", news1);
                }else if (news1.getNewsColumn().equals("公司地址")) {
                    mmap.put("gsdz", news1);
                }else if (news1.getNewsColumn().equals("联系方式")) {
                    mmap.put("lxfs", news1);
                }else if (news1.getNewsColumn().equals("邮编")) {
                    mmap.put("yb", news1);
                }else if (news1.getNewsColumn().equals("招标信息1")) {
                    mmap.put("zbxx1", news1);
                }else if (news1.getNewsColumn().equals("招标信息2")) {
                    mmap.put("zbxx2", news1);
                }else if (news1.getNewsColumn().equals("招标信息3")) {
                    mmap.put("zbxx3", news1);
                }else if (news1.getNewsColumn().equals("招标信息4")) {
                    mmap.put("zbxx4", news1);
                }else if (news1.getNewsColumn().equals("经典案例1")) {
                    mmap.put("jdal1", news1);
                }else if (news1.getNewsColumn().equals("经典案例2")) {
                    mmap.put("jdal2", news1);
                }else if (news1.getNewsColumn().equals("经典案例3")) {
                    mmap.put("jdal3", news1);
                }else if (news1.getNewsColumn().equals("新闻中心1")) {
                    mmap.put("xwzx1", news1);
                }else if (news1.getNewsColumn().equals("新闻中心2")) {
                    mmap.put("xwzx2", news1);
                }else if (news1.getNewsColumn().equals("新闻中心3")) {
                    mmap.put("xwzx3", news1);
                }

            }
        }
        List<SysOss> rotations = iRotationService.queryName();
        for (int i=0;i<rotations.size();i++){
            images.add(new SysOss(rotations.get(i).getFileName()));
        }
        mmap.addAttribute("images", images);
        log.info("首页");
        return "home/index";
    }
}
