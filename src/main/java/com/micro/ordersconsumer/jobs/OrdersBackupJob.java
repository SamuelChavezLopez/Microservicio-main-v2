package com.micro.ordersconsumer.jobs;
import com.micro.ordersconsumer.model.Order;
import com.micro.ordersconsumer.repository.OrderRepository;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileWriter;
import java.time.LocalDateTime;
import java.util.List;
@Component
public class OrdersBackupJob implements Job {
    @Autowired
    private OrderRepository orderRepository;
    @Override
public void execute(JobExecutionContext context) {
    try {
        List<Order> orders = orderRepository.findAll();
        // Crear carpeta backups si no existe
        File backupFolder = new File("backups");
        if (!backupFolder.exists()) {
            backupFolder.mkdirs();
        }
        // Crear archivo con timestamp dentro de la carpeta backups
        String filename = "backups/orders_backup_" + LocalDateTime.now();
        filename = filename.replace(":", "-") + ".txt";
        FileWriter writer = new FileWriter(filename);
        for (Order order : orders) {
            writer.write(order.toString() + System.lineSeparator());
        }
        writer.close();
        System.out.println("Backup generado: " + filename);
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}