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
public final class VerdictEvidenceLoopingAgentVariant {
    @JsonProperty("count")
    private Integer count;

    @JsonProperty("fingerprint")
    private String fingerprint;

    @JsonProperty("rule")
    private String rule = "looping_agent";

    @JsonProperty("threshold")
    private Integer threshold;

    @JsonProperty("window_end")
    private OffsetDateTime windowEnd;

    @JsonProperty("window_start")
    private OffsetDateTime windowStart;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VerdictEvidenceLoopingAgentVariant() {}

    private VerdictEvidenceLoopingAgentVariant(Builder builder) {
        this.count = builder.count;
        this.fingerprint = builder.fingerprint;
        this.rule = builder.rule;
        this.threshold = builder.threshold;
        this.windowEnd = builder.windowEnd;
        this.windowStart = builder.windowStart;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VerdictEvidenceLoopingAgentVariant}.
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
        builder.count = count;
        builder.fingerprint = fingerprint;
        builder.rule = rule;
        builder.threshold = threshold;
        builder.windowEnd = windowEnd;
        builder.windowStart = windowStart;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * How many times it ran inside the window.
     *
     * @return the value, never null
     */
    public Integer count() {
        return Utils.required(count, "count");
    }

    /**
     * <code>sql_fingerprint_hash</code> of the repeated query.
     *
     * @return the value, never null
     */
    public String fingerprint() {
        return Utils.required(fingerprint, "fingerprint");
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
     * The <code>loop_per_minute</code> threshold in force.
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
        VerdictEvidenceLoopingAgentVariant that = (VerdictEvidenceLoopingAgentVariant) o;
        return Objects.equals(count, that.count)
                && Objects.equals(fingerprint, that.fingerprint)
                && Objects.equals(rule, that.rule)
                && Objects.equals(threshold, that.threshold)
                && Objects.equals(windowEnd, that.windowEnd)
                && Objects.equals(windowStart, that.windowStart)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                count, fingerprint, rule, threshold, windowEnd, windowStart, additionalProperties);
    }

    @Override
    public String toString() {
        return "VerdictEvidenceLoopingAgentVariant{"
                + "count="
                + count
                + ", fingerprint="
                + fingerprint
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

    /** Builds {@link VerdictEvidenceLoopingAgentVariant}. */
    public static final class Builder {
        private Integer count;
        private String fingerprint;
        private String rule = "looping_agent";
        private Integer threshold;
        private OffsetDateTime windowEnd;
        private OffsetDateTime windowStart;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * How many times it ran inside the window.
         *
         * @param count the value
         * @return this builder
         */
        public Builder count(Integer count) {
            this.count = count;
            return this;
        }

        /**
         * <code>sql_fingerprint_hash</code> of the repeated query.
         *
         * @param fingerprint the value
         * @return this builder
         */
        public Builder fingerprint(String fingerprint) {
            this.fingerprint = fingerprint;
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
         * The <code>loop_per_minute</code> threshold in force.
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
         * The {@code VerdictEvidenceLoopingAgentVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VerdictEvidenceLoopingAgentVariant build() {
            Utils.checkRequired(count, "count");
            Utils.checkRequired(fingerprint, "fingerprint");
            Utils.checkRequired(rule, "rule");
            Utils.checkRequired(threshold, "threshold");
            Utils.checkRequired(windowEnd, "window_end");
            Utils.checkRequired(windowStart, "window_start");
            return new VerdictEvidenceLoopingAgentVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code VerdictEvidenceLoopingAgentVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VerdictEvidenceLoopingAgentVariant fromJson(String json) {
        return Utils.parse(json, VerdictEvidenceLoopingAgentVariant.class);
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
