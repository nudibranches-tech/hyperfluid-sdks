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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FixableCounts {
    @JsonProperty("critical")
    private Integer critical;

    @JsonProperty("high")
    private Integer high;

    @JsonProperty("total")
    private Integer total;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FixableCounts() {}

    private FixableCounts(Builder builder) {
        this.critical = builder.critical;
        this.high = builder.high;
        this.total = builder.total;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FixableCounts}.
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
        builder.critical = critical;
        builder.high = high;
        builder.total = total;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code critical} property.
     *
     * @return the value, never null
     */
    public Integer critical() {
        return Utils.required(critical, "critical");
    }

    /**
     * The {@code high} property.
     *
     * @return the value, never null
     */
    public Integer high() {
        return Utils.required(high, "high");
    }

    /**
     * The {@code total} property.
     *
     * @return the value, never null
     */
    public Integer total() {
        return Utils.required(total, "total");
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
        FixableCounts that = (FixableCounts) o;
        return Objects.equals(critical, that.critical)
                && Objects.equals(high, that.high)
                && Objects.equals(total, that.total)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(critical, high, total, additionalProperties);
    }

    @Override
    public String toString() {
        return "FixableCounts{"
                + "critical="
                + critical
                + ", high="
                + high
                + ", total="
                + total
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FixableCounts}. */
    public static final class Builder {
        private Integer critical;
        private Integer high;
        private Integer total;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code critical} property.
         *
         * @param critical the value
         * @return this builder
         */
        public Builder critical(Integer critical) {
            this.critical = critical;
            return this;
        }

        /**
         * The {@code high} property.
         *
         * @param high the value
         * @return this builder
         */
        public Builder high(Integer high) {
            this.high = high;
            return this;
        }

        /**
         * The {@code total} property.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Integer total) {
            this.total = total;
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
         * The {@code FixableCounts}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FixableCounts build() {
            Utils.checkRequired(critical, "critical");
            Utils.checkRequired(high, "high");
            Utils.checkRequired(total, "total");
            return new FixableCounts(this);
        }
    }

    /**
     * Parse {@code json} as {@code FixableCounts}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FixableCounts fromJson(String json) {
        return Utils.parse(json, FixableCounts.class);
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
