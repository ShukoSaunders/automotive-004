package com.example.automotive.controller;

import com.example.automotive.dto.MakeCount;
import com.example.automotive.dto.YearAverage;
import com.example.automotive.dto.YearCount;
import com.example.automotive.service.StatsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("automotive")
public class AutomotiveController {

    private final StatsService stats;
    public AutomotiveController(StatsService stats) { this.stats = stats; }

    @GetMapping("/getCountTrendPerCarMake")
    public ResponseEntity<List<MakeCount>> getCountTrendPerCarMake() {
        return ResponseEntity.ok(stats.getCountTrendPerCarMake());
    }

    @GetMapping("/getCountTrendPerYearModel")
    public ResponseEntity<List<YearCount>> getCountTrendPerYearModel() {
        return ResponseEntity.ok(stats.getCountTrendPerYearModel());
    }

    @GetMapping("/getAverageYearlyProductionRate")
    public ResponseEntity<List<YearAverage>> getAverageYearlyProductionRate() {
        return ResponseEntity.ok(stats.getAverageYearlyProductionRate());
    }
}
