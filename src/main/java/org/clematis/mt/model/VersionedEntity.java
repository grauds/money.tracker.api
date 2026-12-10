package org.clematis.mt.model;

import jakarta.persistence.MappedSuperclass;

import lombok.Getter;
import lombok.Setter;

/**
 * Base class for entities with identifier and version
 *
 */
@Getter
@Setter
@MappedSuperclass
public class VersionedEntity extends NamedEntity {

    private Integer objversion;
}
