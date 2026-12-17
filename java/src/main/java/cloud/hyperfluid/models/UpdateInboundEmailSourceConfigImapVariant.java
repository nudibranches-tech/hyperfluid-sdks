// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Unions;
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
public final class UpdateInboundEmailSourceConfigImapVariant {
    @JsonProperty("transport")
    private String transport = "imap";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateInboundEmailSourceConfigImapVariant() {}

    private UpdateInboundEmailSourceConfigImapVariant(Builder builder) {
        this.transport = builder.transport;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateInboundEmailSourceConfigImapVariant}.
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
        builder.transport = transport;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The properties of {@link UpdateImapTransportConfig}, which this schema extends.
     *
     * @return the properties of this part
     */
    public UpdateImapTransportConfig updateImapTransportConfig() {
        return Unions.convert(additionalProperties, UpdateImapTransportConfig.class);
    }

    /**
     * The {@code transport} property.
     *
     * @return the value, never null
     */
    public String transport() {
        return Utils.required(transport, "transport");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        Map<String, JsonNode> unknown = new LinkedHashMap<>(additionalProperties);
        unknown.keySet().retainAll(updateImapTransportConfig().additionalProperties().keySet());
        return Collections.unmodifiableMap(unknown);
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
        UpdateInboundEmailSourceConfigImapVariant that =
                (UpdateInboundEmailSourceConfigImapVariant) o;
        return Objects.equals(transport, that.transport)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(transport, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateInboundEmailSourceConfigImapVariant{"
                + "transport="
                + transport
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateInboundEmailSourceConfigImapVariant}. */
    public static final class Builder {
        private String transport = "imap";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sets the properties of {@link UpdateImapTransportConfig}, which this schema extends.
         *
         * @param updateImapTransportConfig the properties
         * @return this builder
         */
        public Builder updateImapTransportConfig(
                UpdateImapTransportConfig updateImapTransportConfig) {
            additionalProperties.putAll(Utils.properties(updateImapTransportConfig));
            return this;
        }

        /**
         * The {@code transport} property.
         *
         * @param transport the value
         * @return this builder
         */
        public Builder transport(String transport) {
            this.transport = transport;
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
         * The {@code UpdateInboundEmailSourceConfigImapVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateInboundEmailSourceConfigImapVariant build() {
            Utils.checkRequired(transport, "transport");
            return new UpdateInboundEmailSourceConfigImapVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateInboundEmailSourceConfigImapVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateInboundEmailSourceConfigImapVariant fromJson(String json) {
        return Utils.parse(json, UpdateInboundEmailSourceConfigImapVariant.class);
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
