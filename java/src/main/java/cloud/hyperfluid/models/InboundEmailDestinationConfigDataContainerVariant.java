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
import java.util.UUID;

/**
 * Legacy path: resolve via DataContainerBucket UUID.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InboundEmailDestinationConfigDataContainerVariant {
    @JsonProperty("data_container_id")
    private UUID dataContainerId;

    @JsonProperty("destination_prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> destinationPrefix = JsonField.missing();

    @JsonProperty("type")
    private String type = "data_container";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InboundEmailDestinationConfigDataContainerVariant() {}

    private InboundEmailDestinationConfigDataContainerVariant(Builder builder) {
        this.dataContainerId = builder.dataContainerId;
        this.destinationPrefix = builder.destinationPrefix;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InboundEmailDestinationConfigDataContainerVariant}.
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
        builder.dataContainerId = dataContainerId;
        builder.destinationPrefix = destinationPrefix;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Data Container ID for the destination bucket
     *
     * @return the value, never null
     */
    public UUID dataContainerId() {
        return Utils.required(dataContainerId, "data_container_id");
    }

    /**
     * Optional prefix path within the destination bucket
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> destinationPrefix() {
        return destinationPrefix.asOptional();
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        InboundEmailDestinationConfigDataContainerVariant that =
                (InboundEmailDestinationConfigDataContainerVariant) o;
        return Objects.equals(dataContainerId, that.dataContainerId)
                && Objects.equals(destinationPrefix, that.destinationPrefix)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dataContainerId, destinationPrefix, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "InboundEmailDestinationConfigDataContainerVariant{"
                + "dataContainerId="
                + dataContainerId
                + ", destinationPrefix="
                + destinationPrefix
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InboundEmailDestinationConfigDataContainerVariant}. */
    public static final class Builder {
        private UUID dataContainerId;
        private JsonField<String> destinationPrefix = JsonField.missing();
        private String type = "data_container";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Data Container ID for the destination bucket
         *
         * @param dataContainerId the value
         * @return this builder
         */
        public Builder dataContainerId(UUID dataContainerId) {
            this.dataContainerId = dataContainerId;
            return this;
        }

        /**
         * Optional prefix path within the destination bucket
         *
         * @param destinationPrefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder destinationPrefix(String destinationPrefix) {
            this.destinationPrefix = JsonField.ofNullable(destinationPrefix);
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code InboundEmailDestinationConfigDataContainerVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InboundEmailDestinationConfigDataContainerVariant build() {
            Utils.checkRequired(dataContainerId, "data_container_id");
            Utils.checkRequired(type, "type");
            return new InboundEmailDestinationConfigDataContainerVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code InboundEmailDestinationConfigDataContainerVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InboundEmailDestinationConfigDataContainerVariant fromJson(String json) {
        return Utils.parse(json, InboundEmailDestinationConfigDataContainerVariant.class);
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
