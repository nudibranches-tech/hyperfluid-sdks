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
 * The limits that apply, every field set.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class McpEffectiveLimits {
    @JsonProperty("argument_bytes")
    private Long argumentBytes;

    @JsonProperty("call_duration_seconds")
    private Integer callDurationSeconds;

    @JsonProperty("in_flight_per_key")
    private Integer inFlightPerKey;

    @JsonProperty("in_flight_per_organization")
    private Integer inFlightPerOrganization;

    @JsonProperty("in_flight_per_server")
    private Integer inFlightPerServer;

    @JsonProperty("result_bytes")
    private Long resultBytes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpEffectiveLimits() {}

    private McpEffectiveLimits(Builder builder) {
        this.argumentBytes = builder.argumentBytes;
        this.callDurationSeconds = builder.callDurationSeconds;
        this.inFlightPerKey = builder.inFlightPerKey;
        this.inFlightPerOrganization = builder.inFlightPerOrganization;
        this.inFlightPerServer = builder.inFlightPerServer;
        this.resultBytes = builder.resultBytes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpEffectiveLimits}.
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
        builder.argumentBytes = argumentBytes;
        builder.callDurationSeconds = callDurationSeconds;
        builder.inFlightPerKey = inFlightPerKey;
        builder.inFlightPerOrganization = inFlightPerOrganization;
        builder.inFlightPerServer = inFlightPerServer;
        builder.resultBytes = resultBytes;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code argument_bytes} property.
     *
     * @return the value, never null
     */
    public Long argumentBytes() {
        return Utils.required(argumentBytes, "argument_bytes");
    }

    /**
     * The {@code call_duration_seconds} property.
     *
     * @return the value, never null
     */
    public Integer callDurationSeconds() {
        return Utils.required(callDurationSeconds, "call_duration_seconds");
    }

    /**
     * The {@code in_flight_per_key} property.
     *
     * @return the value, never null
     */
    public Integer inFlightPerKey() {
        return Utils.required(inFlightPerKey, "in_flight_per_key");
    }

    /**
     * The {@code in_flight_per_organization} property.
     *
     * @return the value, never null
     */
    public Integer inFlightPerOrganization() {
        return Utils.required(inFlightPerOrganization, "in_flight_per_organization");
    }

    /**
     * Calls at once on this server for one organization.
     *
     * @return the value, never null
     */
    public Integer inFlightPerServer() {
        return Utils.required(inFlightPerServer, "in_flight_per_server");
    }

    /**
     * The {@code result_bytes} property.
     *
     * @return the value, never null
     */
    public Long resultBytes() {
        return Utils.required(resultBytes, "result_bytes");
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
        McpEffectiveLimits that = (McpEffectiveLimits) o;
        return Objects.equals(argumentBytes, that.argumentBytes)
                && Objects.equals(callDurationSeconds, that.callDurationSeconds)
                && Objects.equals(inFlightPerKey, that.inFlightPerKey)
                && Objects.equals(inFlightPerOrganization, that.inFlightPerOrganization)
                && Objects.equals(inFlightPerServer, that.inFlightPerServer)
                && Objects.equals(resultBytes, that.resultBytes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                argumentBytes,
                callDurationSeconds,
                inFlightPerKey,
                inFlightPerOrganization,
                inFlightPerServer,
                resultBytes,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "McpEffectiveLimits{"
                + "argumentBytes="
                + argumentBytes
                + ", callDurationSeconds="
                + callDurationSeconds
                + ", inFlightPerKey="
                + inFlightPerKey
                + ", inFlightPerOrganization="
                + inFlightPerOrganization
                + ", inFlightPerServer="
                + inFlightPerServer
                + ", resultBytes="
                + resultBytes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link McpEffectiveLimits}. */
    public static final class Builder {
        private Long argumentBytes;
        private Integer callDurationSeconds;
        private Integer inFlightPerKey;
        private Integer inFlightPerOrganization;
        private Integer inFlightPerServer;
        private Long resultBytes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code argument_bytes} property.
         *
         * @param argumentBytes the value
         * @return this builder
         */
        public Builder argumentBytes(Long argumentBytes) {
            this.argumentBytes = argumentBytes;
            return this;
        }

        /**
         * The {@code call_duration_seconds} property.
         *
         * @param callDurationSeconds the value
         * @return this builder
         */
        public Builder callDurationSeconds(Integer callDurationSeconds) {
            this.callDurationSeconds = callDurationSeconds;
            return this;
        }

        /**
         * The {@code in_flight_per_key} property.
         *
         * @param inFlightPerKey the value
         * @return this builder
         */
        public Builder inFlightPerKey(Integer inFlightPerKey) {
            this.inFlightPerKey = inFlightPerKey;
            return this;
        }

        /**
         * The {@code in_flight_per_organization} property.
         *
         * @param inFlightPerOrganization the value
         * @return this builder
         */
        public Builder inFlightPerOrganization(Integer inFlightPerOrganization) {
            this.inFlightPerOrganization = inFlightPerOrganization;
            return this;
        }

        /**
         * Calls at once on this server for one organization.
         *
         * @param inFlightPerServer the value
         * @return this builder
         */
        public Builder inFlightPerServer(Integer inFlightPerServer) {
            this.inFlightPerServer = inFlightPerServer;
            return this;
        }

        /**
         * The {@code result_bytes} property.
         *
         * @param resultBytes the value
         * @return this builder
         */
        public Builder resultBytes(Long resultBytes) {
            this.resultBytes = resultBytes;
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
         * The {@code McpEffectiveLimits}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpEffectiveLimits build() {
            Utils.checkRequired(argumentBytes, "argument_bytes");
            Utils.checkRequired(callDurationSeconds, "call_duration_seconds");
            Utils.checkRequired(inFlightPerKey, "in_flight_per_key");
            Utils.checkRequired(inFlightPerOrganization, "in_flight_per_organization");
            Utils.checkRequired(inFlightPerServer, "in_flight_per_server");
            Utils.checkRequired(resultBytes, "result_bytes");
            return new McpEffectiveLimits(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpEffectiveLimits}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpEffectiveLimits fromJson(String json) {
        return Utils.parse(json, McpEffectiveLimits.class);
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
