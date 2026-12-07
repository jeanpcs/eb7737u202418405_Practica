package com.southerncoppercorp.platform.u202418405.monitoring.infrastructure.persistence.jpa.repositories;

import com.southerncoppercorp.platform.u202418405.monitoring.domain.model.aggregates.EquipmentRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * JPA repository for {@link EquipmentRecord}.
 *
 * @author Jean Pierre Condor Sandoval
 */
@Repository
public interface EquipmentRecordRepository extends JpaRepository<EquipmentRecord, Long> {
}