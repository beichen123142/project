package com.ruoyi.web.controller.biz;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.ruoyi.common.core.domain.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.pict.domain.*;
import com.ruoyi.pict.service.*;
import com.ruoyi.pict.service.impl.IndexImpl;
import com.ruoyi.system.domain.SysOss;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.*;


@RequestMapping("/home")
@RequiredArgsConstructor
@Controller
@Slf4j
public class HomeController {

    private final IndexImpl index;
    private final IAnnouncementService iAnnouncementService;

    private final INewsService iNewsService;
    private final IRotationService iRotationService;
    private final IBusinessService iBusinessService;

    private final IContactService iContactService;
//    @GetMapping("/index")
//    public String test(ModelMap mmap) {
//        List<SysOss> images = new ArrayList<>();
//        News news = new News();
//        PageQuery query = new PageQuery();
//        TableDataInfo<News> tab = index.selectColumn(news, query);
//        List<News> rows = tab.getRows();
//        for (int i = 0; i <= 1; i++) {
//            for (News news1 : rows) {
//                if (news1.getNewsColumn().equals("企业文化")) {
//                    mmap.put("wenhua", news1);
//                } else if (news1.getNewsColumn().equals("公司信息")) {
//                    mmap.put("gsxx", news1);
//                }else if (news1.getNewsColumn().equals("服务范围")) {
//                    mmap.put("fwfw", news1);
//                }else if (news1.getNewsColumn().equals("服务宗旨")) {
//                    mmap.put("fwzz", news1);
//                }else if (news1.getNewsColumn().equals("工作原则")) {
//                    mmap.put("gzyz", news1);
//                }else if (news1.getNewsColumn().equals("自身优势")) {
//                    mmap.put("zsys", news1);
//                }else if (news1.getNewsColumn().equals("备案号")) {
//                    mmap.put("bah", news1);
//                }else if (news1.getNewsColumn().equals("公司地址")) {
//                    mmap.put("gsdz", news1);
//                }else if (news1.getNewsColumn().equals("联系方式")) {
//                    mmap.put("lxfs", news1);
//                }else if (news1.getNewsColumn().equals("邮编")) {
//                    mmap.put("yb", news1);
//                }else if (news1.getNewsColumn().equals("招标信息1")) {
//                    mmap.put("zbxx1", news1);
//                }else if (news1.getNewsColumn().equals("招标信息2")) {
//                    mmap.put("zbxx2", news1);
//                }else if (news1.getNewsColumn().equals("招标信息3")) {
//                    mmap.put("zbxx3", news1);
//                }else if (news1.getNewsColumn().equals("招标信息4")) {
//                    mmap.put("zbxx4", news1);
//                }else if (news1.getNewsColumn().equals("经典案例1")) {
//                    mmap.put("jdal1", news1);
//                }else if (news1.getNewsColumn().equals("经典案例2")) {
//                    mmap.put("jdal2", news1);
//                }else if (news1.getNewsColumn().equals("经典案例3")) {
//                    mmap.put("jdal3", news1);
//                }else if (news1.getNewsColumn().equals("新闻中心1")) {
//                    mmap.put("xwzx1", news1);
//                }else if (news1.getNewsColumn().equals("新闻中心2")) {
//                    mmap.put("xwzx2", news1);
//                }else if (news1.getNewsColumn().equals("新闻中心3")) {
//                    mmap.put("xwzx3", news1);
//                }
//
//            }
//        }
//        List<SysOss> rotations = iRotationService.queryName();
//        for (int i=0;i<rotations.size();i++){
//            images.add(new SysOss(rotations.get(i).getFileName()));
//        }
////        images.add(new SysOss("image/2023/04/27/562f73ff985d444ba1e71d0c9a6eb95b.jpg"));
////        images.add(new SysOss("image/2023/04/27/f4f922fe36d2431f8f758c2220306036.jpg"));
////        images.add(new SysOss("image/2023/03/24/4fcb0efcae454a6495f98ed4bc317b53.png"));
////        images.add(new SysOss("image/2023/04/27/a654cc4fef6247d39d9e738f32bde4a4.jpg"));
//        mmap.addAttribute("images", images);
//        log.info("首页");
//        return "home/index";
//    }


    @GetMapping("/about")
    public String about(ModelMap mmap){
        News news = new News();
        PageQuery query = new PageQuery();
        TableDataInfo<News> tab = index.selectColumn(news, query);
        List<News> rows = tab.getRows();
        for (News news1 : rows) {
            if (news1.getNewsColumn().equals("关于我们")) {
                mmap.put("guanyuwm", news1);
                break;
            }
        }
        List<Contact> contact = iContactService.selectContact();
        mmap.addAttribute("contact",contact);

        log.info("about关于我们");
        return "home/about";
    }

    @GetMapping("/change")
    public String change(ModelMap mmap,@RequestParam(required = false) String title,
                             @RequestParam(defaultValue = "1") int pageNum,
                             @RequestParam(defaultValue = "5") int pageSize){
        Announcement announcement = new Announcement();
        announcement.setAnnouncementType("1");
        PageQuery query = new PageQuery(pageSize,pageNum);
        TableDataInfo<Announcement> tab;
        if(StringUtils.isNotBlank(title)){
            announcement.setAnnouncementTitle(title);
        }
        tab = index.selectColumn1(announcement, pageNum, pageSize);
        List<Announcement> rows = tab.getRows();
        int total = (int) tab.getTotal(); // 总记录数
        int pages = (total + pageSize - 1) / pageSize; // 总页数
        mmap.addAttribute("path","/home/change?pageIndex=");
        mmap.put("page", query);
        mmap.put("total", total);
        mmap.put("pages", pages); // 存储总页数

        mmap.put("biang" , rows);
        log.info("change变更公告");
        return "home/change";
    }

    @GetMapping("/company")
    public String company(ModelMap mmap,
                          @RequestParam(defaultValue = "1") int pageNum,
                          @RequestParam(defaultValue = "5") int pageSize){
        News news = new News();
        news.setNewsColumn("公司新闻");
        PageQuery query = new PageQuery(pageSize,pageNum);
        TableDataInfo<News> tab;
        tab = index.selectColumn(news, pageNum, pageSize);
        List<News> rows = tab.getRows();
        int total = (int) tab.getTotal(); // 总记录数
        int pages = (total + pageSize - 1) / pageSize; // 总页数
        mmap.addAttribute("path","/home/company?pageIndex=");
        mmap.put("page", query);
        mmap.put("total", total);
        mmap.put("pages", pages); // 存储总页数
        mmap.put("gongsxw",rows);
        log.info("company公司新闻");
        return "home/company";
    }


    @GetMapping("/contact")
    public String contact(ModelMap mmap){
        log.info("contact联系我们");
        return "home/contact";
    }


    @GetMapping("/dynamic")
    public String dynamic(ModelMap mmap,
                             @RequestParam(defaultValue = "1") int pageNum,
                             @RequestParam(defaultValue = "5") int pageSize){
        News news = new News();
        news.setNewsColumn("行业动态");
        PageQuery query = new PageQuery(pageSize,pageNum);
        TableDataInfo<News> tab;
        tab = index.selectColumn(news, pageNum, pageSize);
        List<News> rows = tab.getRows();
        int total = (int) tab.getTotal(); // 总记录数
        int pages = (total + pageSize - 1) / pageSize; // 总页数
        mmap.addAttribute("path","/home/dynamic?pageIndex=");
        mmap.put("page", query);
        mmap.put("total", total);
        mmap.put("pages", pages); // 存储总页数
        mmap.put("hangydt",rows);
        log.info("dynamic行业动态");
        return "home/dynamic";
    }
//
//    @GetMapping("/gallery")
//    public String gallery(ModelMap mmap){
//        log.info("gallery业务内容");
//        return "home/gallery";
//    }


    @GetMapping("/winbidding")
    public String winbidding(ModelMap mmap,@RequestParam(required = false) String title,
                             @RequestParam(defaultValue = "1") int pageNum,
                             @RequestParam(defaultValue = "5") int pageSize){
        Announcement announcement = new Announcement();
        announcement.setAnnouncementType("2");
        PageQuery query = new PageQuery(pageSize,pageNum);
        TableDataInfo<Announcement> tab;
        if(StringUtils.isNotBlank(title)){
            announcement.setAnnouncementTitle(title);
        }
        tab = index.selectColumn1(announcement, pageNum, pageSize);
        List<Announcement> rows = tab.getRows();
        int total = (int) tab.getTotal(); // 总记录数
        int pages = (total + pageSize - 1) / pageSize; // 总页数
        mmap.addAttribute("path","/home/winbidding?pageIndex=");
        mmap.put("page", query);
        mmap.put("total", total);
        mmap.put("pages", pages); // 存储总页数
        mmap.put("zhongb" , rows);
        log.info("winbidding中标公告");
        return "home/winbidding";
    }


    @GetMapping("/services")
    public String services(ModelMap mmap,@RequestParam(required = false) String title,
                             @RequestParam(defaultValue = "1") int pageNum,
                             @RequestParam(defaultValue = "5") int pageSize){
        Announcement announcement = new Announcement();
        announcement.setAnnouncementType("0");
        PageQuery query = new PageQuery(pageSize,pageNum);
        TableDataInfo<Announcement> tab;
        if(StringUtils.isNotBlank(title)){
            announcement.setAnnouncementTitle(title);
        }
        tab = index.selectColumn1(announcement, pageNum, pageSize);
        List<Announcement> rows = tab.getRows();
        int total = (int) tab.getTotal(); // 总记录数
        int pages = (total + pageSize - 1) / pageSize; // 总页数
        mmap.addAttribute("path","/home/services?pageIndex=");
        mmap.put("page", query);
        mmap.put("total", total);
        mmap.put("pages", pages); // 存储总页数
        mmap.put("zhaob" , rows);
        log.info("services招标公告");
        return "home/services";
    }

    @GetMapping("/general/{id}")
    public String general(ModelMap mmap, @PathVariable int id ){
        Announcement announcement = iAnnouncementService.queryById(id);
        int yourValue = Integer.parseInt(announcement.getAnnouncementType());
        mmap.addAttribute("tongyym", announcement);
        mmap.addAttribute("yourValue", yourValue);
        log.info("general通用页面");
        return "home/general";
    }

    @GetMapping("/generall/{id}")
    public String generall(ModelMap mmap, @PathVariable int id ){
        News news = iNewsService.queryById(id);
        String yourValue1 = news.getNewsColumn();
        mmap.addAttribute("tongyym1",news);
        mmap.addAttribute("yourValue1", yourValue1);
        log.info("generall通用页面1");
        return "home/generall";
    }

    @GetMapping("/gallery")
    public String queryBusinessThy(ModelMap map){
        List<Business> businesses = iBusinessService.selectBusiness();
        map.addAttribute("business",businesses);

        return "home/gallery";
    }

}
