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
public final class AtlasVerification {
    @JsonProperty("reviewed_at")
    private String reviewedAt;

    @JsonProperty("runtime_verified")
    private Boolean runtimeVerified;

    @JsonProperty("status")
    private String status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AtlasVerification() {}

    private AtlasVerification(Builder builder) {
        this.reviewedAt = builder.reviewedAt;
        this.runtimeVerified = builder.runtimeVerified;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AtlasVerification}.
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
        builder.reviewedAt = reviewedAt;
        builder.runtimeVerified = runtimeVerified;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code reviewed_at} property.
     *
     * @return the value, never null
     */
    public String reviewedAt() {
        return Utils.required(reviewedAt, "reviewed_at");
    }

    /**
     * The {@code runtime_verified} property.
     *
     * @return the value, never null
     */
    public Boolean runtimeVerified() {
        return Utils.required(runtimeVerified, "runtime_verified");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public String status() {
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
        AtlasVerification that = (AtlasVerification) o;
        return Objects.equals(reviewedAt, that.reviewedAt)
                && Objects.equals(runtimeVerified, that.runtimeVerified)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reviewedAt, runtimeVerified, status, additionalProperties);
    }

    @Override
    public String toString() {
        return "AtlasVerification{"
                + "reviewedAt="
                + reviewedAt
                + ", runtimeVerified="
                + runtimeVerified
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AtlasVerification}. */
    public static final class Builder {
        private String reviewedAt;
        private Boolean runtimeVerified;
        private String status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code reviewed_at} property.
         *
         * @param reviewedAt the value
         * @return this builder
         */
        public Builder reviewedAt(String reviewedAt) {
            this.reviewedAt = reviewedAt;
            return this;
        }

        /**
         * The {@code runtime_verified} property.
         *
         * @param runtimeVerified the value
         * @return this builder
         */
        public Builder runtimeVerified(Boolean runtimeVerified) {
            this.runtimeVerified = runtimeVerified;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(String status) {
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
         * The {@code AtlasVerification}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AtlasVerification build() {
            Utils.checkRequired(reviewedAt, "reviewed_at");
            Utils.checkRequired(runtimeVerified, "runtime_verified");
            Utils.checkRequired(status, "status");
            return new AtlasVerification(this);
        }
    }

    /**
     * Parse {@code json} as {@code AtlasVerification}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AtlasVerification fromJson(String json) {
        return Utils.parse(json, AtlasVerification.class);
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
