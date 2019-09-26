package com.zj.example.kotlin.javamixture.正则;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * java方式的正则表达式
 *
 * Created by zhengjiong
 * date: 2017/10/3 11:10
 */
public class JavaMatcher {

    public static void main(String... args) {
        String source = " Hello, This my phone number: 028-84516732";
        String pattern = "(\\d{3}-\\d{8})";
        Matcher matcher = Pattern.compile(pattern).matcher(source);

        while (matcher.find()) {
            System.out.println(matcher.group());
        }
    }
}
