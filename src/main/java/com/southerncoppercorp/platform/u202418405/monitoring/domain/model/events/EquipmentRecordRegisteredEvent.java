package com.southerncoppercorp.platform.u202418405.monitoring.domain.model.events;

/**
 * Integration event emitted after an equipment record is registered.
 *
 * @param equipmentSerialNumber serial number of the equipment
 * @param targetLoad            registered target load
 * @author Jean Pierre Condor Sandoval
 */
public record EquipmentRecordRegisteredEvent(String equipmentSerialNumber, Double targetLoad) {
}