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
 * An external network the environment may attach apps to.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ExternalNetworkResponse {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("destinations")
    private List<ExternalDestinationResponse> destinations;

    @JsonProperty("display_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> displayName = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("subnet")
    private String subnet;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ExternalNetworkResponse() {}

    private ExternalNetworkResponse(Builder builder) {
        this.description = builder.description;
        this.destinations = Utils.copyList(builder.destinations);
        this.displayName = builder.displayName;
        this.name = builder.name;
        this.ready = builder.ready;
        this.subnet = builder.subnet;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ExternalNetworkResponse}.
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
        builder.description = description;
        builder.destinations = Utils.mutableList(destinations);
        builder.displayName = displayName;
        builder.name = name;
        builder.ready = ready;
        builder.subnet = subnet;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code destinations} property.
     *
     * @return the value, never null
     */
    public List<ExternalDestinationResponse> destinations() {
        return Utils.required(destinations, "destinations");
    }

    /**
     * The {@code display_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> displayName() {
        return displayName.asOptional();
    }

    /**
     * The network id: what <code>network.external_networks[].network</code> names.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Whether the platform declared the network usable now.
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
    }

    /**
     * The VLAN's IPv4 subnet.
     *
     * @return the value, never null
     */
    public String subnet() {
        return Utils.required(subnet, "subnet");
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
        ExternalNetworkResponse that = (ExternalNetworkResponse) o;
        return Objects.equals(description, that.description)
                && Objects.equals(destinations, that.destinations)
                && Objects.equals(displayName, that.displayName)
                && Objects.equals(name, that.name)
                && Objects.equals(ready, that.ready)
                && Objects.equals(subnet, that.subnet)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                description, destinations, displayName, name, ready, subnet, additionalProperties);
    }

    @Override
    public String toString() {
        return "ExternalNetworkResponse{"
                + "description="
                + description
                + ", destinations="
                + destinations
                + ", displayName="
                + displayName
                + ", name="
                + name
                + ", ready="
                + ready
                + ", subnet="
                + subnet
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ExternalNetworkResponse}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private List<ExternalDestinationResponse> destinations;
        private JsonField<String> displayName = JsonField.missing();
        private String name;
        private Boolean ready;
        private String subnet;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code destinations} property.
         *
         * @param destinations the value
         * @return this builder
         */
        public Builder destinations(List<ExternalDestinationResponse> destinations) {
            this.destinations = Utils.mutableList(destinations);
            return this;
        }

        /**
         * Adds an item to {@code destinations}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDestinationsItem(ExternalDestinationResponse item) {
            if (this.destinations == null) {
                this.destinations = new ArrayList<>();
            }
            this.destinations.add(item);
            return this;
        }

        /**
         * The {@code display_name} property.
         *
         * @param displayName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = JsonField.ofNullable(displayName);
            return this;
        }

        /**
         * The network id: what <code>network.external_networks[].network</code> names.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Whether the platform declared the network usable now.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
            return this;
        }

        /**
         * The VLAN's IPv4 subnet.
         *
         * @param subnet the value
         * @return this builder
         */
        public Builder subnet(String subnet) {
            this.subnet = subnet;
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
         * The {@code ExternalNetworkResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ExternalNetworkResponse build() {
            Utils.checkRequired(destinations, "destinations");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(subnet, "subnet");
            return new ExternalNetworkResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ExternalNetworkResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ExternalNetworkResponse fromJson(String json) {
        return Utils.parse(json, ExternalNetworkResponse.class);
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
