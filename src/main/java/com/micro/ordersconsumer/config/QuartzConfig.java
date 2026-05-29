package com.micro.ordersconsumer.config;
import com.micro.ordersconsumer.jobs.OrdersBackupJob;
import org.quartz.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class QuartzConfig {
    @Bean
    public JobDetail backupJobDetail() {
        return JobBuilder.newJob(OrdersBackupJob.class)
                .withIdentity("ordersBackupJob")
                .storeDurably()
                .build();
    }
    @Bean
    public Trigger backupJobTrigger() {
        return TriggerBuilder.newTrigger()
                .forJob(backupJobDetail())
                .withIdentity("ordersBackupTrigger")
                .withSchedule(CronScheduleBuilder.cronSchedule("0 */5 * * * ?"))
                .build();
    }
}