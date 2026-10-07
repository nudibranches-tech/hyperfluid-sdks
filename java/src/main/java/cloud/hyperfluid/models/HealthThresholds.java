// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * What "too small", "too many deletes" and "too much history" currently mean for this catalog.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HealthThresholds {
    @JsonProperty("from_schedule")
    private Boolean fromSchedule;

    @JsonProperty("small_file_threshold_bytes")
    private Long smallFileThresholdBytes;

    @JsonProperty("snapshot_retention_days")
    private Double snapshotRetentionDays;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HealthThresholds() {}

    private HealthThresholds(Builder builder) {
        this.fromSchedule = builder.fromSchedule;
        this.smallFileThresholdBytes = builder.smallFileThresholdBytes;
        this.snapshotRetentionDays = builder.snapshotRetentionDays;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HealthThresholds}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.fromSchedule = fromSchedule;
        builder.smallFileThresholdBytes = smallFileThresholdBytes;
        builder.snapshotRetentionDays = snapshotRetentionDays;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * True when these came from the catalog's own maintenance schedule rather than from the
     * defaults.
     *
     * @return the value, never null
     */
    public Boolean fromSchedule() {
        return Utils.required(fromSchedule, "from_schedule");
    }

    /**
     * Derived from the schedule's <code>compact_files.file_size_threshold</code>, or the platform
     * default when no schedule exists.
     *
     * @return the value, never null
     */
    public Long smallFileThresholdBytes() {
        return Utils.required(smallFileThresholdBytes, "small_file_threshold_bytes");
    }

    /**
     * Derived from <code>expire_snapshots.retention_threshold</code>, in days.
     *
     * @return the value, never null
     */
    public Double snapshotRetentionDays() {
        return Utils.required(snapshotRetentionDays, "snapshot_retention_days");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        HealthThresholds that = (HealthThresholds) o;
        return Objects.equals(fromSchedule, that.fromSchedule)
                && Objects.equals(smallFileThresholdBytes, that.smallFileThresholdBytes)
                && Objects.equals(snapshotRetentionDays, that.snapshotRetentionDays)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                fromSchedule, smallFileThresholdBytes, snapshotRetentionDays, additionalProperties);
    }

    @Override
    public String toString() {
        return "HealthThresholds{"
                + "fromSchedule="
                + fromSchedule
                + ", smallFileThresholdBytes="
                + smallFileThresholdBytes
                + ", snapshotRetentionDays="
                + snapshotRetentionDays
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HealthThresholds}. */
    public static final class Builder {
        private Boolean fromSchedule;
        private Long smallFileThresholdBytes;
        private Double snapshotRetentionDays;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * True when these came from the catalog's own maintenance schedule rather than from the
         * defaults.
         *
         * @param fromSchedule the value
         * @return this builder
         */
        public Builder fromSchedule(Boolean fromSchedule) {
            this.fromSchedule = fromSchedule;
            return this;
        }

        /**
         * Derived from the schedule's <code>compact_files.file_size_threshold</code>, or the
         * platform default when no schedule exists.
         *
         * @param smallFileThresholdBytes the value
         * @return this builder
         */
        public Builder smallFileThresholdBytes(Long smallFileThresholdBytes) {
            this.smallFileThresholdBytes = smallFileThresholdBytes;
            return this;
        }

        /**
         * Derived from <code>expire_snapshots.retention_threshold</code>, in days.
         *
         * @param snapshotRetentionDays the value
         * @return this builder
         */
        public Builder snapshotRetentionDays(Double snapshotRetentionDays) {
            this.snapshotRetentionDays = snapshotRetentionDays;
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code HealthThresholds}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HealthThresholds build() {
            Utils.checkRequired(fromSchedule, "from_schedule");
            Utils.checkRequired(smallFileThresholdBytes, "small_file_threshold_bytes");
            Utils.checkRequired(snapshotRetentionDays, "snapshot_retention_days");
            return new HealthThresholds(this);
        }
    }

    /**
     * Parse {@code json} as {@code HealthThresholds}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HealthThresholds fromJson(String json) {
        return Utils.parse(json, HealthThresholds.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
