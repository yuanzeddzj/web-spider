package com.spider.demo.task.runner;

import com.spider.demo.util.TimeStampUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import java.util.Date;

/**
 * 定时任务
 *
 * @author zengsx
 */
@Configuration
@EnableScheduling
@Slf4j
public class ScheduleTask {
    /**
     * 定时任务执行次数
     */
    private Integer count = 1;

//    fixedDelay和fixedRate，单位是毫秒
//    fixedRate就是每多次分钟一次，不论你业务执行花费了多少时间。我都是1分钟执行1次，
//    而fixedDelay是当任务执行完毕后1分钟在执行。所以根据实际业务不同，我们会选择不同的方式。

    /**
     * 执行完一次等待一分钟
     */
    @Scheduled(fixedDelay = 1000 * 10)
    public void taskRunner() {
        log.info("开始执行第:" + (count++) + "次   " + TimeStampUtil.date2String(new Date()));
        // 扫描任务
        taskScanner();
        log.info("结束执行第:" + (count++) + "次   " + TimeStampUtil.date2String(new Date()));
    }

    /**
     * 先扫描 没完成的实例，优先单次执行的实例
     * 其次是定时任务的实例
     * 扫描定时任务模型，开始定时任务
     */
    public void taskScanner() {

    }


//    @Scheduled(cron = "")
//    public void taskRunner(){
//
//    }


//    cron表达式
//    @Scheduled(cron="seconds minutes hours day month week")
//    @Scheduled(cron="seconds minutes hours day month week year")


//            * 第一位，表示秒，取值0-59
//            * 第二位，表示分，取值0-59
//            * 第三位，表示小时，取值0-23
//            * 第四位，日期天/日，取值1-31
//            * 第五位，日期月份，取值1-12
//            * 第六位，星期，取值1-7，星期一，星期二...，注：不是第1周，第二周的意思
//              另外：1表示星期天，2表示星期一。
//            * 第7为，年份，可以留空，取值1970-2099

//            (*)星号：可以理解为每的意思，每秒，每分，每天，每月，每年...
//            (?)问号：问号只能出现在日期和星期这两个位置，表示这个位置的值不确定，每天3点执行，所以第六位星期的位置，我们是不需要关注的，就是不确定的值。同时：日期和星期是两个相互排斥的元素，通过问号来表明不指定值。比如，1月10日，比如是星期1，如果在星期的位置是另指定星期二，就前后冲突矛盾了。
//            (-)减号：表达一个范围，如在小时字段中使用“10-12”，则表示从10到12点，即10,11,12
//            (,)逗号：表达一个列表值，如在星期字段中使用“1,2,4”，则表示星期一，星期二，星期四
//            (/)斜杠：如：x/y，x是开始值，y是步长，比如在第一位（秒） 0/15就是，从0秒开始，每15秒，最后就是0，15，30，45，60    另：*/y，等同于0/y

//    0 0 3 * * ?     每天3点执行
//    0 5 3 * * ?     每天3点5分执行
//    0 5 3 ? * *     每天3点5分执行，与上面作用相同
//    0 5/10 3 * * ?  每天3点的 5分，15分，25分，35分，45分，55分这几个时间点执行
//    0 10 3 ? * 1    每周星期天，3点10分 执行，注：1表示星期天
//    0 10 3 ? * 1#3  每个月的第三个星期，星期天 执行，#号只能出现在星期的位置

//    L：该字符只在日期和星期字段中使用，代表“Last”的意思，但它在两个字段中意思不同。L在日期字段中，表示这个月份的最后一天，如一月的31号，非闰年二月的28号；如果L用在星期中，则表示星期六，等同于7。但是，如果L出现在星期字段里，而且在前面有一个数值X，则表示“这个月的最后X天”，例如，6L表示该月的最后星期五；
//    W：该字符只能出现在日期字段里，是对前导日期的修饰，表示离该日期最近的工作日。例如15W表示离该月15号最近的工作日，如果该月15号是星期六，则匹配14号星期五；如果15日是星期日，则匹配16号星期一；如果15号是星期二，那结果就是15号星期二。但必须注意关联的匹配日期不能够跨月，如你指定1W，如果1号是星期六，结果匹配的是3号星期一，而非上个月最后的那天。W字符串只能指定单一日期，而不能指定日期范围；
//    LW组合：在日期字段可以组合使用LW，它的意思是当月的最后一个工作日；
//    井号(#)：该字符只能在星期字段中使用，表示当月某个工作日。如6#3表示当月的第三个星期五(6表示星期五，#3表示当前的第三个)，而4#5表示当月的第五个星期三，假设当月没有第五个星期三，忽略不触发；
//    C：该字符只在日期和星期字段中使用，代表“Calendar”的意思。它的意思是计划所关联的日期，如果日期没有被关联，则相当于日历中所有日期。例如5C在日期字段中就相当于日历5日以后的第一天。1C在星期字段中相当于星期日后的第一天。

//    Cron表达式对特殊字符的大小写不敏感，对代表星期的缩写英文大小写也不敏感。
}
