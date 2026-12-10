package org.clematis.mt.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.Setter;

/**
 * Entity representing a unit of measurement type.
 */
@Entity
@Table(name = "UNITTYPE")
@Getter
@Setter
public class UnitType extends VersionedEntity {

    @Column(name = "SHORTNAME")
    private String shortName;

    @Column(name = "RECALCATTR")
    private Integer recalcAttr;

}
