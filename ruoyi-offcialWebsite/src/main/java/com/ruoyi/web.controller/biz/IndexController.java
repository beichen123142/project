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

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * @Version：1.0.0
 * @Description：首页控制器
 * @Author：1447035986@qq.com
 * @Date：2023-07-12 17:26
 */
@RequestMapping
@RequiredArgsConstructor
@Controller
@Slf4j
public class IndexController {

    private static final Map<String, String> COLUMN_KEY_MAP = new LinkedHashMap<>();

    static {
        COLUMN_KEY_MAP.put("企业文化", "wenhua");
        COLUMN_KEY_MAP.put("公司信息", "gsxx");
        COLUMN_KEY_MAP.put("服务范围", "fwfw");
        COLUMN_KEY_MAP.put("服务宗旨", "fwzz");
        COLUMN_KEY_MAP.put("工作原则", "gzyz");
        COLUMN_KEY_MAP.put("自身优势", "zsys");
        COLUMN_KEY_MAP.put("备案号", "bah");
        COLUMN_KEY_MAP.put("公司地址", "gsdz");
        COLUMN_KEY_MAP.put("联系方式", "lxfs");
        COLUMN_KEY_MAP.put("邮编", "yb");
        COLUMN_KEY_MAP.put("招标信息1", "zbxx1");
        COLUMN_KEY_MAP.put("招标信息2", "zbxx2");
        COLUMN_KEY_MAP.put("招标信息3", "zbxx3");
        COLUMN_KEY_MAP.put("招标信息4", "zbxx4");
        COLUMN_KEY_MAP.put("经典案例1", "jdal1");
        COLUMN_KEY_MAP.put("经典案例2", "jdal2");
        COLUMN_KEY_MAP.put("经典案例3", "jdal3");
        COLUMN_KEY_MAP.put("新闻中心1", "xwzx1");
        COLUMN_KEY_MAP.put("新闻中心2", "xwzx2");
        COLUMN_KEY_MAP.put("新闻中心3", "xwzx3");
    }

    private final IndexImpl index;
    private final IRotationService iRotationService;

    @SaIgnore
    @GetMapping(value = {"/", "/home/index"})
    public String test(ModelMap mmap) {
        News news = new News();
        PageQuery query = new PageQuery();
        TableDataInfo<News> tab = index.selectColumn(news, query);
        List<News> rows = tab.getRows();

        for (News news1 : rows) {
            String column = news1.getNewsColumn();
            if (COLUMN_KEY_MAP.containsKey(column)) {
                mmap.put(COLUMN_KEY_MAP.get(column), news1);
            }
        }

        List<SysOss> rotations = iRotationService.queryName();
        mmap.addAttribute("images", rotations);
        log.info("首页");
        return "home/index";
    }
}
