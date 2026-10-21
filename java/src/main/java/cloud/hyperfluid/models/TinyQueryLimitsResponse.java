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
 * Timeout range the execute endpoint accepts, in seconds.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TinyQueryLimitsResponse {
    @JsonProperty("default_timeout_seconds")
    private Long defaultTimeoutSeconds;

    @JsonProperty("max_timeout_seconds")
    private Long maxTimeoutSeconds;

    @JsonProperty("min_timeout_seconds")
    private Long minTimeoutSeconds;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TinyQueryLimitsResponse() {}

    private TinyQueryLimitsResponse(Builder builder) {
        this.defaultTimeoutSeconds = builder.defaultTimeoutSeconds;
        this.maxTimeoutSeconds = builder.maxTimeoutSeconds;
        this.minTimeoutSeconds = builder.minTimeoutSeconds;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TinyQueryLimitsResponse}.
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
        builder.defaultTimeoutSeconds = defaultTimeoutSeconds;
        builder.maxTimeoutSeconds = maxTimeoutSeconds;
        builder.minTimeoutSeconds = minTimeoutSeconds;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code default_timeout_seconds} property.
     *
     * @return the value, never null
     */
    public Long defaultTimeoutSeconds() {
        return Utils.required(defaultTimeoutSeconds, "default_timeout_seconds");
    }

    /**
     * The {@code max_timeout_seconds} property.
     *
     * @return the value, never null
     */
    public Long maxTimeoutSeconds() {
        return Utils.required(maxTimeoutSeconds, "max_timeout_seconds");
    }

    /**
     * The {@code min_timeout_seconds} property.
     *
     * @return the value, never null
     */
    public Long minTimeoutSeconds() {
        return Utils.required(minTimeoutSeconds, "min_timeout_seconds");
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
        TinyQueryLimitsResponse that = (TinyQueryLimitsResponse) o;
        return Objects.equals(defaultTimeoutSeconds, that.defaultTimeoutSeconds)
                && Objects.equals(maxTimeoutSeconds, that.maxTimeoutSeconds)
                && Objects.equals(minTimeoutSeconds, that.minTimeoutSeconds)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                defaultTimeoutSeconds, maxTimeoutSeconds, minTimeoutSeconds, additionalProperties);
    }

    @Override
    public String toString() {
        return "TinyQueryLimitsResponse{"
                + "defaultTimeoutSeconds="
                + defaultTimeoutSeconds
                + ", maxTimeoutSeconds="
                + maxTimeoutSeconds
                + ", minTimeoutSeconds="
                + minTimeoutSeconds
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TinyQueryLimitsResponse}. */
    public static final class Builder {
        private Long defaultTimeoutSeconds;
        private Long maxTimeoutSeconds;
        private Long minTimeoutSeconds;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code default_timeout_seconds} property.
         *
         * @param defaultTimeoutSeconds the value
         * @return this builder
         */
        public Builder defaultTimeoutSeconds(Long defaultTimeoutSeconds) {
            this.defaultTimeoutSeconds = defaultTimeoutSeconds;
            return this;
        }

        /**
         * The {@code max_timeout_seconds} property.
         *
         * @param maxTimeoutSeconds the value
         * @return this builder
         */
        public Builder maxTimeoutSeconds(Long maxTimeoutSeconds) {
            this.maxTimeoutSeconds = maxTimeoutSeconds;
            return this;
        }

        /**
         * The {@code min_timeout_seconds} property.
         *
         * @param minTimeoutSeconds the value
         * @return this builder
         */
        public Builder minTimeoutSeconds(Long minTimeoutSeconds) {
            this.minTimeoutSeconds = minTimeoutSeconds;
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
         * The {@code TinyQueryLimitsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TinyQueryLimitsResponse build() {
            Utils.checkRequired(defaultTimeoutSeconds, "default_timeout_seconds");
            Utils.checkRequired(maxTimeoutSeconds, "max_timeout_seconds");
            Utils.checkRequired(minTimeoutSeconds, "min_timeout_seconds");
            return new TinyQueryLimitsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code TinyQueryLimitsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TinyQueryLimitsResponse fromJson(String json) {
        return Utils.parse(json, TinyQueryLimitsResponse.class);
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
