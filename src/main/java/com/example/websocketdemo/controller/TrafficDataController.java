package com.example.websocketdemo.controller;

import com.example.websocketdemo.dao.TrafficDataDao;
import com.example.websocketdemo.model.TrafficData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/traffic")
@CrossOrigin
public class TrafficDataController {

    @Autowired
    private TrafficDataDao trafficDataDao;

    /**
     * 获取所有数据
     */
    @GetMapping("/list")
    public List<TrafficData> list() {
        return trafficDataDao.findAll();
    }
}