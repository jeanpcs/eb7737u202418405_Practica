package com.southerncoppercorp.platform.u202418405.inventory.interfaces.rest.resources;

/**
 * Equipment response (no audit attributes).
 *
 * @param id            identifier
 * @param serialNumber  serial number
 * @param siteId        site identifier
 * @param preferredLoad preferred load in tons
 * @author Jean Pierre Condor Sandoval
 */
public record EquipmentResource(Long id, String serialNumber, Long siteId, Double preferredLoad) {
}