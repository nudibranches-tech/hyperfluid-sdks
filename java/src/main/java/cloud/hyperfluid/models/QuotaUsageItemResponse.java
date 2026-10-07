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
public final class QuotaUsageItemResponse {
    @JsonProperty("current")
    private Long current;

    @JsonProperty("limit")
    private Long limit;

    @JsonProperty("percentage")
    private Double percentage;

    @JsonProperty("resource_type")
    private QuotaResourceType resourceType;

    @JsonProperty("status")
    private QuotaStatus status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private QuotaUsageItemResponse() {}

    private QuotaUsageItemResponse(Builder builder) {
        this.current = builder.current;
        this.limit = builder.limit;
        this.percentage = builder.percentage;
        this.resourceType = builder.resourceType;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code QuotaUsageItemResponse}.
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
        builder.limit = limit;
        builder.percentage = percentage;
        builder.resourceType = resourceType;
        builder.status = status;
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
     * The {@code limit} property.
     *
     * @return the value, never null
     */
    public Long limit() {
        return Utils.required(limit, "limit");
    }

    /**
     * Usage percentage (0-100+), -1 if unlimited
     *
     * @return the value, never null
     */
    public Double percentage() {
        return Utils.required(percentage, "percentage");
    }

    /**
     * The {@code resource_type} property.
     *
     * @return the value, never null
     */
    public QuotaResourceType resourceType() {
        return Utils.required(resourceType, "resource_type");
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
        QuotaUsageItemResponse that = (QuotaUsageItemResponse) o;
        return Objects.equals(current, that.current)
                && Objects.equals(limit, that.limit)
                && Objects.equals(percentage, that.percentage)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(current, limit, percentage, resourceType, status, additionalProperties);
    }

    @Override
    public String toString() {
        return "QuotaUsageItemResponse{"
                + "current="
                + current
                + ", limit="
                + limit
                + ", percentage="
                + percentage
                + ", resourceType="
                + resourceType
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link QuotaUsageItemResponse}. */
    public static final class Builder {
        private Long current;
        private Long limit;
        private Double percentage;
        private QuotaResourceType resourceType;
        private QuotaStatus status;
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
         * Usage percentage (0-100+), -1 if unlimited
         *
         * @param percentage the value
         * @return this builder
         */
        public Builder percentage(Double percentage) {
            this.percentage = percentage;
            return this;
        }

        /**
         * The {@code resource_type} property.
         *
         * @param resourceType the value
         * @return this builder
         */
        public Builder resourceType(QuotaResourceType resourceType) {
            this.resourceType = resourceType;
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
         * The {@code QuotaUsageItemResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public QuotaUsageItemResponse build() {
            Utils.checkRequired(current, "current");
            Utils.checkRequired(limit, "limit");
            Utils.checkRequired(percentage, "percentage");
            Utils.checkRequired(resourceType, "resource_type");
            Utils.checkRequired(status, "status");
            return new QuotaUsageItemResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code QuotaUsageItemResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static QuotaUsageItemResponse fromJson(String json) {
        return Utils.parse(json, QuotaUsageItemResponse.class);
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
