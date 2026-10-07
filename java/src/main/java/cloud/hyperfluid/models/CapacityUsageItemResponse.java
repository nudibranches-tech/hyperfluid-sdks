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
public final class CapacityUsageItemResponse {
    @JsonProperty("current")
    private Long current;

    @JsonProperty("dimension")
    private QuotaCapacityDimension dimension;

    @JsonProperty("limit")
    private Long limit;

    @JsonProperty("percentage")
    private Double percentage;

    @JsonProperty("requested")
    private Long requested;

    @JsonProperty("status")
    private QuotaStatus status;

    @JsonProperty("unit")
    private String unit;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CapacityUsageItemResponse() {}

    private CapacityUsageItemResponse(Builder builder) {
        this.current = builder.current;
        this.dimension = builder.dimension;
        this.limit = builder.limit;
        this.percentage = builder.percentage;
        this.requested = builder.requested;
        this.status = builder.status;
        this.unit = builder.unit;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CapacityUsageItemResponse}.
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
        builder.current = current;
        builder.dimension = dimension;
        builder.limit = limit;
        builder.percentage = percentage;
        builder.requested = requested;
        builder.status = status;
        builder.unit = unit;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code current} property.
     *
     * @return the value, never null
     */
    public Long current() {
        return Utils.required(current, "current");
    }

    /**
     * The {@code dimension} property.
     *
     * @return the value, never null
     */
    public QuotaCapacityDimension dimension() {
        return Utils.required(dimension, "dimension");
    }

    /**
     * The {@code limit} property.
     *
     * @return the value, never null
     */
    public Long limit() {
        return Utils.required(limit, "limit");
    }

    /**
     * Usage percentage (0-100+) based on post-admission value (current + requested), or -1 if
     * unlimited (limit &lt; 0).
     *
     * @return the value, never null
     */
    public Double percentage() {
        return Utils.required(percentage, "percentage");
    }

    /**
     * The {@code requested} property.
     *
     * @return the value, never null
     */
    public Long requested() {
        return Utils.required(requested, "requested");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public QuotaStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * Canonical display unit for the dimension's values (millicores / MiB / GiB).
     *
     * @return the value, never null
     */
    public String unit() {
        return Utils.required(unit, "unit");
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
        CapacityUsageItemResponse that = (CapacityUsageItemResponse) o;
        return Objects.equals(current, that.current)
                && Objects.equals(dimension, that.dimension)
                && Objects.equals(limit, that.limit)
                && Objects.equals(percentage, that.percentage)
                && Objects.equals(requested, that.requested)
                && Objects.equals(status, that.status)
                && Objects.equals(unit, that.unit)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                current,
                dimension,
                limit,
                percentage,
                requested,
                status,
                unit,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CapacityUsageItemResponse{"
                + "current="
                + current
                + ", dimension="
                + dimension
                + ", limit="
                + limit
                + ", percentage="
                + percentage
                + ", requested="
                + requested
                + ", status="
                + status
                + ", unit="
                + unit
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CapacityUsageItemResponse}. */
    public static final class Builder {
        private Long current;
        private QuotaCapacityDimension dimension;
        private Long limit;
        private Double percentage;
        private Long requested;
        private QuotaStatus status;
        private String unit;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code current} property.
         *
         * @param current the value
         * @return this builder
         */
        public Builder current(Long current) {
            this.current = current;
            return this;
        }

        /**
         * The {@code dimension} property.
         *
         * @param dimension the value
         * @return this builder
         */
        public Builder dimension(QuotaCapacityDimension dimension) {
            this.dimension = dimension;
            return this;
        }

        /**
         * The {@code limit} property.
         *
         * @param limit the value
         * @return this builder
         */
        public Builder limit(Long limit) {
            this.limit = limit;
            return this;
        }

        /**
         * Usage percentage (0-100+) based on post-admission value (current + requested), or -1 if
         * unlimited (limit &lt; 0).
         *
         * @param percentage the value
         * @return this builder
         */
        public Builder percentage(Double percentage) {
            this.percentage = percentage;
            return this;
        }

        /**
         * The {@code requested} property.
         *
         * @param requested the value
         * @return this builder
         */
        public Builder requested(Long requested) {
            this.requested = requested;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(QuotaStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Canonical display unit for the dimension's values (millicores / MiB / GiB).
         *
         * @param unit the value
         * @return this builder
         */
        public Builder unit(String unit) {
            this.unit = unit;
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
         * The {@code CapacityUsageItemResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CapacityUsageItemResponse build() {
            Utils.checkRequired(current, "current");
            Utils.checkRequired(dimension, "dimension");
            Utils.checkRequired(limit, "limit");
            Utils.checkRequired(percentage, "percentage");
            Utils.checkRequired(requested, "requested");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(unit, "unit");
            return new CapacityUsageItemResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code CapacityUsageItemResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CapacityUsageItemResponse fromJson(String json) {
        return Utils.parse(json, CapacityUsageItemResponse.class);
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
