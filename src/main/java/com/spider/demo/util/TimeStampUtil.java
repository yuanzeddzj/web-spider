package com.spider.demo.util;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * <pre>
 * classname TimeStampUtil
 * description
 * </pre>
 *
 * @author zengshangxing
 * @date 2020/5/6  16:49
 **/
public class TimeStampUtil {

    /**
     * String(yyyy-MM-dd HH:mm:ss) 转 Date
     *
     * @param time String(yyyy-MM-dd HH:mm:ss)
     * @return Date
     * @throws ParseException 异常
     */
    public static Date string2Date(String time) throws ParseException {

        Date date = new Date();
        // 注意format的格式要与日期String的格式相匹配
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            date = dateFormat.parse(time);
            System.out.println(date.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }

        return date;
    }

    /**
     * Date转为String(yyyy-MM-dd HH:mm:ss)
     *
     * @param time Date
     * @return String(yyyy-MM-dd HH:mm:ss)
     */
    public static String date2String(Date time) {
        String dateStr = "";
        Date date = new Date();
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH/mm/ss");
        try {
            dateStr = dateFormat.format(time);
            System.out.println(dateStr);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dateStr;
    }

    /**
     * String(yyyy-MM-dd HH:mm:ss)转10位时间戳
     *
     * @param time String(yyyy-MM-dd HH:mm:ss)
     * @return 10位时间戳
     */
    public static Integer string2Timestamp(String time) {

        int times = 0;
        try {
            times = (int) ((Timestamp.valueOf(time).getTime()) / 1000);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (times == 0) {
            System.out.println("String转10位时间戳失败");
        }
        return times;

    }

    /**
     * 10位int型的时间戳转换为String(yyyy-MM-dd HH:mm:ss)
     *
     * @param time 10位int型的时间戳
     * @return String(yyyy-MM-dd HH:mm:ss)
     */
    public static String timestamp2String(Integer time) {
        //int转long时，先进行转型再进行计算，否则会是计算结束后在转型
        long temp = (long) time * 1000;
        Timestamp ts = new Timestamp(temp);
        String tsStr = "";
        DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            tsStr = dateFormat.format(ts);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tsStr;
    }

    /**
     * 10位时间戳转Date
     *
     * @param time 10位时间戳
     * @return Date
     */
    public static Date timestamp2Date(Integer time) {
        long temp = (long) time * 1000;
        Timestamp ts = new Timestamp(temp);
        Date date = new Date();
        try {
            date = ts;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return date;
    }

    /**
     * Date类型转换为10位时间戳
     *
     * @param time Date
     * @return 10位时间戳
     */
    public static Integer date2Timestamp(Date time) {
        Timestamp ts = new Timestamp(time.getTime());
        return (int) ((ts.getTime()) / 1000);
    }


    /**
     * 当前 时间10位时间戳
     *
     * @return 10位时间戳
     */
    public static Integer getNow() {
        Timestamp ts = new Timestamp(System.currentTimeMillis());
        return (int) ((ts.getTime()) / 1000);
    }

    public static void main(String[] args) {
        System.out.println(string2Timestamp("2011-05-09 11:49:45"));
        System.out.println(date2Timestamp(timestamp2Date(string2Timestamp("2011-05-09 11:49:45"))));
    }
}