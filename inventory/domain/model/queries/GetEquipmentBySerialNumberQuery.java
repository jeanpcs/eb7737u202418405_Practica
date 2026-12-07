package com.southerncoppercorp.platform.u202418405.inventory.domain.model.queries;

/**
 * Query to obtain an equipment by serial number.
 *
 * @param serialNumber equipment serial number
 * @author Jean Pierre Condor Sandoval
 */
public record GetEquipmentBySerialNumberQuery(String serialNumber) {
}