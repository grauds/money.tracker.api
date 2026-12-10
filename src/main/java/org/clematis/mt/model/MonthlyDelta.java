package org.clematis.mt.model;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entity representing monthly financial delta (income minus expenses).
 */
@Entity
@Table(name = "MONTHLY_DELTA")
@NoArgsConstructor
@SuppressFBWarnings
public class MonthlyDelta implements Serializable {

    @EmbeddedId
    private MonthlyDeltaKey key = new MonthlyDeltaKey();

    @Setter
    @Getter
    private double delta;

    public MonthlyDelta(MonthlyDeltaKey key, double delta) {
        this.key = key != null ? key : new MonthlyDeltaKey();
        this.delta = delta;
    }

    @JsonIgnore
    public MonthlyDeltaKey getKey() {
        return key;
    }

    public int getMois() {
        return key.getMois();
    }

    @JsonProperty("year")
    public int getAn() {
        return key.getAn();
    }

    public String getCode() {
        return key.getCode();
    }

    @JsonProperty("month")
    public void setMois(int mois) {
        ensureKey().setMois(mois);
    }

    @JsonProperty("year")
    public void setAn(int an) {
        ensureKey().setAn(an);
    }

    public void setCode(String code) {
        ensureKey().setCode(code);
    }

    private MonthlyDeltaKey ensureKey() {
        if (this.key == null) {
            this.key = new MonthlyDeltaKey();
        }
        return this.key;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MonthlyDelta that = (MonthlyDelta) o;
        return Double.compare(that.delta, delta) == 0 && Objects.equals(key, that.key);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, delta);
    }
}
