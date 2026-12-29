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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EgressPortDto {
    @JsonProperty("end_port")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> endPort = JsonField.missing();

    @JsonProperty("port")
    private Integer port;

    @JsonProperty("protocol")
    private EgressProtocolDto protocol;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EgressPortDto() {}

    private EgressPortDto(Builder builder) {
        this.endPort = builder.endPort;
        this.port = builder.port;
        this.protocol = builder.protocol;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EgressPortDto}.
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
        builder.endPort = endPort;
        builder.port = port;
        builder.protocol = protocol;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code end_port} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> endPort() {
        return endPort.asOptional();
    }

    /**
     * The {@code port} property.
     *
     * @return the value, never null
     */
    public Integer port() {
        return Utils.required(port, "port");
    }

    /**
     * The {@code protocol} property.
     *
     * @return the value, never null
     */
    public EgressProtocolDto protocol() {
        return Utils.required(protocol, "protocol");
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
        EgressPortDto that = (EgressPortDto) o;
        return Objects.equals(endPort, that.endPort)
                && Objects.equals(port, that.port)
                && Objects.equals(protocol, that.protocol)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(endPort, port, protocol, additionalProperties);
    }

    @Override
    public String toString() {
        return "EgressPortDto{"
                + "endPort="
                + endPort
                + ", port="
                + port
                + ", protocol="
                + protocol
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EgressPortDto}. */
    public static final class Builder {
        private JsonField<Integer> endPort = JsonField.missing();
        private Integer port;
        private EgressProtocolDto protocol;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code end_port} property.
         *
         * @param endPort the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endPort(Integer endPort) {
            this.endPort = JsonField.ofNullable(endPort);
            return this;
        }

        /**
         * The {@code port} property.
         *
         * @param port the value
         * @return this builder
         */
        public Builder port(Integer port) {
            this.port = port;
            return this;
        }

        /**
         * The {@code protocol} property.
         *
         * @param protocol the value
         * @return this builder
         */
        public Builder protocol(EgressProtocolDto protocol) {
            this.protocol = protocol;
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
         * The {@code EgressPortDto}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EgressPortDto build() {
            Utils.checkRequired(port, "port");
            Utils.checkRequired(protocol, "protocol");
            return new EgressPortDto(this);
        }
    }

    /**
     * Parse {@code json} as {@code EgressPortDto}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EgressPortDto fromJson(String json) {
        return Utils.parse(json, EgressPortDto.class);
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
