package com.Upload.insurance_claim.repository;

import com.Upload.insurance_claim.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle,Long> {

}
