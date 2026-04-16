package com.ruoyi.system.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @Version：1.0.0
 * @Description：
 * @Author：1447035986@qq.com
 * @Date：2023-07-17 09:39
 */
public class StringOssUtil {
    //获取字符所有出现的位置
    public static int getIndexOf(String data,String str,int num){
        Pattern pattern = Pattern.compile(str);
        Matcher findMatcher = pattern.matcher(data);
        //标记遍历字符串的位置
        int indexNum=0;
        while(findMatcher.find()) {
            indexNum++;
            if(indexNum==num){
                break;
            }
        }
        return findMatcher.start();
    }

}
