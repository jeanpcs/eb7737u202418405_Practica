package com.southerncoppercorp.platform.u202418405.inventory.infrastructure.persistence.jpa.repositories;

import com.southerncoppercorp.platform.u202418405.inventory.domain.model.aggregates.Equipment;
import com.southerncoppercorp.platform.u202418405.inventory.domain.model.valueobjects.SerialNumber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * JPA repository for {@link Equipment}.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Repository
public interface EquipmentRepository extends JpaRepository<Equipment, Long> {
    Optional<Equipment> findBySerialNumber(SerialNumber serialNumber);

    boolean existsBySerialNumber(SerialNumber serialNumber);
}