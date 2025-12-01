package com.example.automotive.repository;

import com.example.automotive.dto.MakeCount;
import com.example.automotive.dto.YearCount;
import com.example.automotive.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    @Query("SELECT new com.example.automotive.dto.MakeCount(v.make, SUM(v.count)) FROM Vehicle v GROUP BY v.make ORDER BY SUM(v.count) DESC")
    List<MakeCount> sumCountGroupByMake();

    @Query("SELECT new com.example.automotive.dto.YearCount(v.yearModel, SUM(v.count)) FROM Vehicle v GROUP BY v.yearModel ORDER BY v.yearModel")
    List<YearCount> sumCountGroupByYearModel();
}
