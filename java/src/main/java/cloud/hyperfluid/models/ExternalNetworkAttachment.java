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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * One attachment of a container app to an external network (<code>spec.network.externalNetworks[]
 * </code>). Absent or empty list means none.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ExternalNetworkAttachment {
    @JsonProperty("destinations")
    private List<String> destinations;

    @JsonProperty("network")
    private String network;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ExternalNetworkAttachment() {}

    private ExternalNetworkAttachment(Builder builder) {
        this.destinations = Utils.copyList(builder.destinations);
        this.network = builder.network;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ExternalNetworkAttachment}.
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
        builder.destinations = Utils.mutableList(destinations);
        builder.network = network;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Names of the destinations of that network the app may reach. Absent or empty: none, the app
     * gets an address and reaches nothing. Distinct: a list set, enforced by the apiserver at no
     * CEL cost.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> destinations() {
        return Optional.ofNullable(destinations);
    }

    /**
     * <code>metadata.name</code> of the <code>ExternalNetwork</code>.
     *
     * @return the value, never null
     */
    public String network() {
        return Utils.required(network, "network");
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
        ExternalNetworkAttachment that = (ExternalNetworkAttachment) o;
        return Objects.equals(destinations, that.destinations)
                && Objects.equals(network, that.network)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(destinations, network, additionalProperties);
    }

    @Override
    public String toString() {
        return "ExternalNetworkAttachment{"
                + "destinations="
                + destinations
                + ", network="
                + network
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ExternalNetworkAttachment}. */
    public static final class Builder {
        private List<String> destinations;
        private String network;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Names of the destinations of that network the app may reach. Absent or empty: none, the
         * app gets an address and reaches nothing. Distinct: a list set, enforced by the apiserver
         * at no CEL cost.
         *
         * @param destinations the value
         * @return this builder
         */
        public Builder destinations(List<String> destinations) {
            this.destinations = Utils.mutableList(destinations);
            return this;
        }

        /**
         * Adds an item to {@code destinations}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDestinationsItem(String item) {
            if (this.destinations == null) {
                this.destinations = new ArrayList<>();
            }
            this.destinations.add(item);
            return this;
        }

        /**
         * <code>metadata.name</code> of the <code>ExternalNetwork</code>.
         *
         * @param network the value
         * @return this builder
         */
        public Builder network(String network) {
            this.network = network;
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
         * The {@code ExternalNetworkAttachment}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ExternalNetworkAttachment build() {
            Utils.checkRequired(network, "network");
            return new ExternalNetworkAttachment(this);
        }
    }

    /**
     * Parse {@code json} as {@code ExternalNetworkAttachment}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ExternalNetworkAttachment fromJson(String json) {
        return Utils.parse(json, ExternalNetworkAttachment.class);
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
