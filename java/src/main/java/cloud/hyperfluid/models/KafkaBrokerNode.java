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
public final class KafkaBrokerNode {
    @JsonProperty("host")
    private String host;

    @JsonProperty("id")
    private Integer id;

    @JsonProperty("port")
    private Integer port;

    @JsonProperty("rack")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> rack = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaBrokerNode() {}

    private KafkaBrokerNode(Builder builder) {
        this.host = builder.host;
        this.id = builder.id;
        this.port = builder.port;
        this.rack = builder.rack;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaBrokerNode}.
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
        builder.host = host;
        builder.id = id;
        builder.port = port;
        builder.rack = rack;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code host} property.
     *
     * @return the value, never null
     */
    public String host() {
        return Utils.required(host, "host");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public Integer id() {
        return Utils.required(id, "id");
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
     * The {@code rack} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> rack() {
        return rack.asOptional();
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
        KafkaBrokerNode that = (KafkaBrokerNode) o;
        return Objects.equals(host, that.host)
                && Objects.equals(id, that.id)
                && Objects.equals(port, that.port)
                && Objects.equals(rack, that.rack)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(host, id, port, rack, additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaBrokerNode{"
                + "host="
                + host
                + ", id="
                + id
                + ", port="
                + port
                + ", rack="
                + rack
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaBrokerNode}. */
    public static final class Builder {
        private String host;
        private Integer id;
        private Integer port;
        private JsonField<String> rack = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code host} property.
         *
         * @param host the value
         * @return this builder
         */
        public Builder host(String host) {
            this.host = host;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(Integer id) {
            this.id = id;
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
         * The {@code rack} property.
         *
         * @param rack the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rack(String rack) {
            this.rack = JsonField.ofNullable(rack);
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
         * The {@code KafkaBrokerNode}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaBrokerNode build() {
            Utils.checkRequired(host, "host");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(port, "port");
            return new KafkaBrokerNode(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaBrokerNode}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaBrokerNode fromJson(String json) {
        return Utils.parse(json, KafkaBrokerNode.class);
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
