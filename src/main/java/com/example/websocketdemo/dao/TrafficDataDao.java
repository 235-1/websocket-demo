package com.example.websocketdemo.dao;

import com.example.websocketdemo.model.TrafficData;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import org.springframework.jdbc.core.BeanPropertyRowMapper;

import java.util.List;

import javax.annotation.Resource;

@Repository
public class TrafficDataDao {

    @Resource
    private JdbcTemplate jdbcTemplate;

    public void insert(TrafficData data) {
        String sql = "INSERT INTO traffic_data(time, qps, response_time, region) VALUES (?, ?, ?, ?)";

        int rows = jdbcTemplate.update(sql,
                data.getTime(),
                data.getQps(),
                data.getResponseTime(),
                data.getRegion()
        );

        System.out.println("插入行数: " + rows); // ⭐关键
    }

    public List<TrafficData> findAll() {
        String sql = "SELECT * FROM traffic_data ORDER BY id DESC";

        return jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(TrafficData.class));
    }
}