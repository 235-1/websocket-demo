package com.example.websocketdemo.service;

import com.example.websocketdemo.dao.TrafficDataDao;
import com.example.websocketdemo.model.TrafficData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Component
public class TrafficDataService {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private TrafficDataDao trafficDataDao;

    private final ScheduledExecutorService executor =
            Executors.newSingleThreadScheduledExecutor();

    @PostConstruct
    public void start() {
        scheduleNext();
    }

    private void scheduleNext() {
        // 随机延迟：500ms ~ 5000ms
        long delay = 500 + (long) (Math.random() * 4500);

        executor.schedule(this::generateData, delay, TimeUnit.MILLISECONDS);
    }

    private void generateData() {

        TrafficData data = DataGenerator.generate();

        // 写入数据库
        trafficDataDao.insert(data);

        // 推送前端
        messagingTemplate.convertAndSend("/topic/traffic", data);

        System.out.println("已写入+推送：" + data.getTime());

        // 继续安排下一次
        scheduleNext();
    }
}