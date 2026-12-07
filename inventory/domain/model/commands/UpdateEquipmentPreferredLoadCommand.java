package com.southerncoppercorp.platform.u202418405.inventory.domain.model.commands;

/**
 * Command to update the preferred load of an equipment.
 *
 * @param serialNumber  equipment serial number
 * @param preferredLoad new preferred load
 * @author Jean Pierre Condor Sandoval
 */
public record UpdateEquipmentPreferredLoadCommand(String serialNumber, Double preferredLoad) {
}