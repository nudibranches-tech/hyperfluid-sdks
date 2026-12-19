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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The <code>network</code> object of a create or patch request. Only the external networks live
 * here; the other network fields of the request stay flat.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContainerAppNetworkInput {
    @JsonProperty("external_networks")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<ExternalNetworkAttachment>> externalNetworks = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContainerAppNetworkInput() {}

    private ContainerAppNetworkInput(Builder builder) {
        this.externalNetworks = builder.externalNetworks.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContainerAppNetworkInput}.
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
        builder.externalNetworks = externalNetworks.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The external networks (ADR-0093) the app is attached to, with the destinations of each it may
     * reach. Needs <code>external_network:attach</code> on the environment whenever it is set or
     * changed. On create, absent or empty means none. On patch, absent leaves the attachments
     * untouched and an empty list detaches every network. Refused with 422 <code>
     * EXTERNAL_NETWORK_NOT_FOUND</code>, <code>EXTERNAL_NETWORK_NOT_ALLOWED</code>, <code>
     * EXTERNAL_NETWORK_DESTINATION_NOT_OFFERED</code>, <code>EXTERNAL_NETWORK_DUPLICATE</code> or
     * <code>EXTERNAL_NETWORK_REQUIRES_KATA</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<ExternalNetworkAttachment>> externalNetworks() {
        return externalNetworks.asOptional();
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
        ContainerAppNetworkInput that = (ContainerAppNetworkInput) o;
        return Objects.equals(externalNetworks, that.externalNetworks)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(externalNetworks, additionalProperties);
    }

    @Override
    public String toString() {
        return "ContainerAppNetworkInput{"
                + "externalNetworks="
                + externalNetworks
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContainerAppNetworkInput}. */
    public static final class Builder {
        private JsonField<List<ExternalNetworkAttachment>> externalNetworks = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The external networks (ADR-0093) the app is attached to, with the destinations of each it
         * may reach. Needs <code>external_network:attach</code> on the environment whenever it is
         * set or changed. On create, absent or empty means none. On patch, absent leaves the
         * attachments untouched and an empty list detaches every network. Refused with 422 <code>
         * EXTERNAL_NETWORK_NOT_FOUND</code>, <code>EXTERNAL_NETWORK_NOT_ALLOWED</code>, <code>
         * EXTERNAL_NETWORK_DESTINATION_NOT_OFFERED</code>, <code>EXTERNAL_NETWORK_DUPLICATE</code>
         * or <code>EXTERNAL_NETWORK_REQUIRES_KATA</code>.
         *
         * @param externalNetworks the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalNetworks(List<ExternalNetworkAttachment> externalNetworks) {
            this.externalNetworks = JsonField.ofNullable(Utils.mutableList(externalNetworks));
            return this;
        }

        /**
         * Adds an item to {@code external_networks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExternalNetworksItem(ExternalNetworkAttachment item) {
            List<ExternalNetworkAttachment> items = this.externalNetworks.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.externalNetworks = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code ContainerAppNetworkInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContainerAppNetworkInput build() {
            return new ContainerAppNetworkInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContainerAppNetworkInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContainerAppNetworkInput fromJson(String json) {
        return Utils.parse(json, ContainerAppNetworkInput.class);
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
