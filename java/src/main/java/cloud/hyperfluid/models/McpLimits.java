// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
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
import java.util.Optional;

/**
 * Limits an entry or a server declares. An absent field is inherited.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class McpLimits {
    @JsonProperty("argumentBytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> argumentBytes = JsonField.missing();

    @JsonProperty("callDurationSeconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> callDurationSeconds = JsonField.missing();

    @JsonProperty("inFlightPerKey")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> inFlightPerKey = JsonField.missing();

    @JsonProperty("inFlightPerOrganization")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> inFlightPerOrganization = JsonField.missing();

    @JsonProperty("inFlightPerServer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> inFlightPerServer = JsonField.missing();

    @JsonProperty("resultBytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> resultBytes = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private McpLimits() {}

    private McpLimits(Builder builder) {
        this.argumentBytes = builder.argumentBytes;
        this.callDurationSeconds = builder.callDurationSeconds;
        this.inFlightPerKey = builder.inFlightPerKey;
        this.inFlightPerOrganization = builder.inFlightPerOrganization;
        this.inFlightPerServer = builder.inFlightPerServer;
        this.resultBytes = builder.resultBytes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code McpLimits}.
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
     * The {@code argumentBytes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> argumentBytes() {
        return argumentBytes.asOptional();
    }

    /**
     * The {@code callDurationSeconds} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> callDurationSeconds() {
        return callDurationSeconds.asOptional();
    }

    /**
     * The {@code inFlightPerKey} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> inFlightPerKey() {
        return inFlightPerKey.asOptional();
    }

    /**
     * The {@code inFlightPerOrganization} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> inFlightPerOrganization() {
        return inFlightPerOrganization.asOptional();
    }

    /**
     * Calls in flight on this server for one organization.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> inFlightPerServer() {
        return inFlightPerServer.asOptional();
    }

    /**
     * The {@code resultBytes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> resultBytes() {
        return resultBytes.asOptional();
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
        McpLimits that = (McpLimits) o;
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
        return "McpLimits{"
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

    /** Builds {@link McpLimits}. */
    public static final class Builder {
        private JsonField<Long> argumentBytes = JsonField.missing();
        private JsonField<Integer> callDurationSeconds = JsonField.missing();
        private JsonField<Integer> inFlightPerKey = JsonField.missing();
        private JsonField<Integer> inFlightPerOrganization = JsonField.missing();
        private JsonField<Integer> inFlightPerServer = JsonField.missing();
        private JsonField<Long> resultBytes = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code argumentBytes} property.
         *
         * @param argumentBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder argumentBytes(Long argumentBytes) {
            this.argumentBytes = JsonField.ofNullable(argumentBytes);
            return this;
        }

        /**
         * The {@code callDurationSeconds} property.
         *
         * @param callDurationSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder callDurationSeconds(Integer callDurationSeconds) {
            this.callDurationSeconds = JsonField.ofNullable(callDurationSeconds);
            return this;
        }

        /**
         * The {@code inFlightPerKey} property.
         *
         * @param inFlightPerKey the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inFlightPerKey(Integer inFlightPerKey) {
            this.inFlightPerKey = JsonField.ofNullable(inFlightPerKey);
            return this;
        }

        /**
         * The {@code inFlightPerOrganization} property.
         *
         * @param inFlightPerOrganization the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inFlightPerOrganization(Integer inFlightPerOrganization) {
            this.inFlightPerOrganization = JsonField.ofNullable(inFlightPerOrganization);
            return this;
        }

        /**
         * Calls in flight on this server for one organization.
         *
         * @param inFlightPerServer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inFlightPerServer(Integer inFlightPerServer) {
            this.inFlightPerServer = JsonField.ofNullable(inFlightPerServer);
            return this;
        }

        /**
         * The {@code resultBytes} property.
         *
         * @param resultBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resultBytes(Long resultBytes) {
            this.resultBytes = JsonField.ofNullable(resultBytes);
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
         * The {@code McpLimits}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public McpLimits build() {
            return new McpLimits(this);
        }
    }

    /**
     * Parse {@code json} as {@code McpLimits}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static McpLimits fromJson(String json) {
        return Utils.parse(json, McpLimits.class);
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
