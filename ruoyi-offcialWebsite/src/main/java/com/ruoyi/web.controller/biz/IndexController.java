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

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RequestMapping
@RequiredArgsConstructor
@Controller
@Slf4j
public class IndexController {

    private final IndexImpl index;
    private final IRotationService iRotationService;

    private static final Map<String, String> COLUMN_KEY_MAPPING = new HashMap<>();

    static {
        COLUMN_KEY_MAPPING.put("企业文化", "wenhua");
        COLUMN_KEY_MAPPING.put("公司信息", "gsxx");
        COLUMN_KEY_MAPPING.put("服务范围", "fwfw");
        COLUMN_KEY_MAPPING.put("服务宗旨", "fwzz");
        COLUMN_KEY_MAPPING.put("工作原则", "gzyz");
        COLUMN_KEY_MAPPING.put("自身优势", "zsys");
        COLUMN_KEY_MAPPING.put("备案号", "bah");
        COLUMN_KEY_MAPPING.put("公司地址", "gsdz");
        COLUMN_KEY_MAPPING.put("联系方式", "lxfs");
        COLUMN_KEY_MAPPING.put("邮编", "yb");
        COLUMN_KEY_MAPPING.put("招标信息1", "zbxx1");
        COLUMN_KEY_MAPPING.put("招标信息2", "zbxx2");
        COLUMN_KEY_MAPPING.put("招标信息3", "zbxx3");
        COLUMN_KEY_MAPPING.put("招标信息4", "zbxx4");
        COLUMN_KEY_MAPPING.put("经典案例1", "jdal1");
        COLUMN_KEY_MAPPING.put("经典案例2", "jdal2");
        COLUMN_KEY_MAPPING.put("经典案例3", "jdal3");
        COLUMN_KEY_MAPPING.put("新闻中心1", "xwzx1");
        COLUMN_KEY_MAPPING.put("新闻中心2", "xwzx2");
        COLUMN_KEY_MAPPING.put("新闻中心3", "xwzx3");
    }

    @SaIgnore
    @GetMapping(value = {"/", "/home/index"})
    public String index(ModelMap mmap) {
        News news = new News();
        PageQuery query = new PageQuery();
        TableDataInfo<News> tab = index.selectColumn(news, query);
        List<News> rows = tab.getRows();

        for (News newsItem : rows) {
            String columnName = newsItem.getNewsColumn();
            if (COLUMN_KEY_MAPPING.containsKey(columnName)) {
                mmap.put(COLUMN_KEY_MAPPING.get(columnName), newsItem);
            }
        }

        List<SysOss> images = iRotationService.queryName().stream()
                .map(rotation -> new SysOss(rotation.getFileName()))
                .collect(Collectors.toList());

        mmap.addAttribute("images", images);
        log.info("首页");
        return "home/index";
    }
}
