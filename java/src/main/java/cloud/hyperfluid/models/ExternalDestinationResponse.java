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

/**
 * One destination of a network an app may be allowed to reach.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ExternalDestinationResponse {
    @JsonProperty("cidr")
    private String cidr;

    @JsonProperty("description")
    private String description;

    @JsonProperty("name")
    private String name;

    @JsonProperty("ports")
    private List<ExternalDestinationPortResponse> ports;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ExternalDestinationResponse() {}

    private ExternalDestinationResponse(Builder builder) {
        this.cidr = builder.cidr;
        this.description = builder.description;
        this.name = builder.name;
        this.ports = Utils.copyList(builder.ports);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ExternalDestinationResponse}.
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
        builder.cidr = cidr;
        builder.description = description;
        builder.name = name;
        builder.ports = Utils.mutableList(ports);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cidr} property.
     *
     * @return the value, never null
     */
    public String cidr() {
        return Utils.required(cidr, "cidr");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code ports} property.
     *
     * @return the value, never null
     */
    public List<ExternalDestinationPortResponse> ports() {
        return Utils.required(ports, "ports");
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
        ExternalDestinationResponse that = (ExternalDestinationResponse) o;
        return Objects.equals(cidr, that.cidr)
                && Objects.equals(description, that.description)
                && Objects.equals(name, that.name)
                && Objects.equals(ports, that.ports)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cidr, description, name, ports, additionalProperties);
    }

    @Override
    public String toString() {
        return "ExternalDestinationResponse{"
                + "cidr="
                + cidr
                + ", description="
                + description
                + ", name="
                + name
                + ", ports="
                + ports
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ExternalDestinationResponse}. */
    public static final class Builder {
        private String cidr;
        private String description;
        private String name;
        private List<ExternalDestinationPortResponse> ports;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cidr} property.
         *
         * @param cidr the value
         * @return this builder
         */
        public Builder cidr(String cidr) {
            this.cidr = cidr;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code ports} property.
         *
         * @param ports the value
         * @return this builder
         */
        public Builder ports(List<ExternalDestinationPortResponse> ports) {
            this.ports = Utils.mutableList(ports);
            return this;
        }

        /**
         * Adds an item to {@code ports}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPortsItem(ExternalDestinationPortResponse item) {
            if (this.ports == null) {
                this.ports = new ArrayList<>();
            }
            this.ports.add(item);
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
         * The {@code ExternalDestinationResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ExternalDestinationResponse build() {
            Utils.checkRequired(cidr, "cidr");
            Utils.checkRequired(description, "description");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(ports, "ports");
            return new ExternalDestinationResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ExternalDestinationResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ExternalDestinationResponse fromJson(String json) {
        return Utils.parse(json, ExternalDestinationResponse.class);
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
