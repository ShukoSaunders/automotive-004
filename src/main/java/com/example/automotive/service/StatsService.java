package com.example.automotive.service;

import com.example.automotive.dto.MakeCount;
import com.example.automotive.dto.YearAverage;
import com.example.automotive.dto.YearCount;
import com.example.automotive.model.Vehicle;
import com.example.automotive.repository.VehicleRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class StatsService {

    private final VehicleRepository repo;
    public StatsService(VehicleRepository repo) { this.repo = repo; }

    @Cacheable("countTrendPerCarMake")
    public List<MakeCount> getCountTrendPerCarMake() { return repo.sumCountGroupByMake(); }

    @Cacheable("countTrendPerYearModel")
    public List<YearCount> getCountTrendPerYearModel() { return repo.sumCountGroupByYearModel(); }

    @Cacheable("averageYearlyProductionRate")
    public List<YearAverage> getAverageYearlyProductionRate() {
        List<Vehicle> all = repo.findAll();
        Map<Integer, Map<String, Long>> grouped = new HashMap<>();
        for (Vehicle v : all) {
            grouped.computeIfAbsent(v.getYearModel(), k -> new HashMap<>())
                    .merge(v.getMake(), v.getCount(), Long::sum);
        }
        List<YearAverage> averages = new ArrayList<>();
        for (var entry : grouped.entrySet()) {
            int year = entry.getKey();
            var perMake = entry.getValue();
            long total = perMake.values().stream().mapToLong(Long::longValue).sum();
            double avg = total / (double) perMake.size();
            averages.add(new YearAverage(year, avg));
        }
        averages.sort(Comparator.comparing(YearAverage::year));
        return averages;
    }
}
