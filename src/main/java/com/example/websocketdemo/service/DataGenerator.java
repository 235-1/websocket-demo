package com.example.websocketdemo.service;

import com.example.websocketdemo.model.TrafficData;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class DataGenerator {

    private static final Random random = new Random();

    // 生成一条模拟数据
    public static TrafficData generate() {
        TrafficData data = new TrafficData();

        // 当前时间
        String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
        data.setTime(time);

        // 随机生成 QPS（模拟系统压力）
        int qps = 50 + random.nextInt(150);
        data.setQps(qps);

//        // 响应时间（毫秒）
//        int responseTime = 100 + random.nextInt(400);
//        data.setResponseTime(responseTime);
        //  Double
        data.setResponseTime(50 + Math.random() * 100);

        // 随机地区
        String[] regions = {"北京", "上海", "广州", "深圳"};
        String region = regions[random.nextInt(regions.length)];
        data.setRegion(region);

        return data;
    }
}