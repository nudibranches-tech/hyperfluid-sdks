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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class VerdictEvidenceCatalogueSweepVariant {
    @JsonProperty("baseline")
    private Double baseline;

    @JsonProperty("distinct_tables")
    private Integer distinctTables;

    @JsonProperty("rule")
    private String rule = "catalogue_sweep";

    @JsonProperty("threshold")
    private Integer threshold;

    @JsonProperty("window_end")
    private OffsetDateTime windowEnd;

    @JsonProperty("window_start")
    private OffsetDateTime windowStart;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VerdictEvidenceCatalogueSweepVariant() {}

    private VerdictEvidenceCatalogueSweepVariant(Builder builder) {
        this.baseline = builder.baseline;
        this.distinctTables = builder.distinctTables;
        this.rule = builder.rule;
        this.threshold = builder.threshold;
        this.windowEnd = builder.windowEnd;
        this.windowStart = builder.windowStart;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VerdictEvidenceCatalogueSweepVariant}.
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
        builder.baseline = baseline;
        builder.distinctTables = distinctTables;
        builder.rule = rule;
        builder.threshold = threshold;
        builder.windowEnd = windowEnd;
        builder.windowStart = windowStart;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Mean distinct tables per ten-minute window over the previous seven days (0 when the account
     * has no history).
     *
     * @return the value, never null
     */
    public Double baseline() {
        return Utils.required(baseline, "baseline");
    }

    /**
     * Distinct tables touched inside the window.
     *
     * @return the value, never null
     */
    public Integer distinctTables() {
        return Utils.required(distinctTables, "distinct_tables");
    }

    /**
     * The {@code rule} property.
     *
     * @return the value, never null
     */
    public String rule() {
        return Utils.required(rule, "rule");
    }

    /**
     * <code>max(sweep_floor, ceil(sweep_factor × baseline))</code>.
     *
     * @return the value, never null
     */
    public Integer threshold() {
        return Utils.required(threshold, "threshold");
    }

    /**
     * The {@code window_end} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime windowEnd() {
        return Utils.required(windowEnd, "window_end");
    }

    /**
     * The {@code window_start} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime windowStart() {
        return Utils.required(windowStart, "window_start");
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
        VerdictEvidenceCatalogueSweepVariant that = (VerdictEvidenceCatalogueSweepVariant) o;
        return Objects.equals(baseline, that.baseline)
                && Objects.equals(distinctTables, that.distinctTables)
                && Objects.equals(rule, that.rule)
                && Objects.equals(threshold, that.threshold)
                && Objects.equals(windowEnd, that.windowEnd)
                && Objects.equals(windowStart, that.windowStart)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                baseline,
                distinctTables,
                rule,
                threshold,
                windowEnd,
                windowStart,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "VerdictEvidenceCatalogueSweepVariant{"
                + "baseline="
                + baseline
                + ", distinctTables="
                + distinctTables
                + ", rule="
                + rule
                + ", threshold="
                + threshold
                + ", windowEnd="
                + windowEnd
                + ", windowStart="
                + windowStart
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VerdictEvidenceCatalogueSweepVariant}. */
    public static final class Builder {
        private Double baseline;
        private Integer distinctTables;
        private String rule = "catalogue_sweep";
        private Integer threshold;
        private OffsetDateTime windowEnd;
        private OffsetDateTime windowStart;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Mean distinct tables per ten-minute window over the previous seven days (0 when the
         * account has no history).
         *
         * @param baseline the value
         * @return this builder
         */
        public Builder baseline(Double baseline) {
            this.baseline = baseline;
            return this;
        }

        /**
         * Distinct tables touched inside the window.
         *
         * @param distinctTables the value
         * @return this builder
         */
        public Builder distinctTables(Integer distinctTables) {
            this.distinctTables = distinctTables;
            return this;
        }

        /**
         * The {@code rule} property.
         *
         * @param rule the value
         * @return this builder
         */
        public Builder rule(String rule) {
            this.rule = rule;
            return this;
        }

        /**
         * <code>max(sweep_floor, ceil(sweep_factor × baseline))</code>.
         *
         * @param threshold the value
         * @return this builder
         */
        public Builder threshold(Integer threshold) {
            this.threshold = threshold;
            return this;
        }

        /**
         * The {@code window_end} property.
         *
         * @param windowEnd the value
         * @return this builder
         */
        public Builder windowEnd(OffsetDateTime windowEnd) {
            this.windowEnd = windowEnd;
            return this;
        }

        /**
         * The {@code window_start} property.
         *
         * @param windowStart the value
         * @return this builder
         */
        public Builder windowStart(OffsetDateTime windowStart) {
            this.windowStart = windowStart;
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
         * The {@code VerdictEvidenceCatalogueSweepVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VerdictEvidenceCatalogueSweepVariant build() {
            Utils.checkRequired(baseline, "baseline");
            Utils.checkRequired(distinctTables, "distinct_tables");
            Utils.checkRequired(rule, "rule");
            Utils.checkRequired(threshold, "threshold");
            Utils.checkRequired(windowEnd, "window_end");
            Utils.checkRequired(windowStart, "window_start");
            return new VerdictEvidenceCatalogueSweepVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code VerdictEvidenceCatalogueSweepVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VerdictEvidenceCatalogueSweepVariant fromJson(String json) {
        return Utils.parse(json, VerdictEvidenceCatalogueSweepVariant.class);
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
