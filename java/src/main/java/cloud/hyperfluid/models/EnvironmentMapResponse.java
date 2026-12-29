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
 * The whole environment map for a harbor: nodes (services) + edges (links), built from a single SQL
 * query. Only the services the caller may read are listed, and only the links with an end among
 * them.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EnvironmentMapResponse {
    @JsonProperty("links")
    private List<ServiceLinkResponse> links;

    @JsonProperty("services")
    private List<EnvironmentMapNode> services;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EnvironmentMapResponse() {}

    private EnvironmentMapResponse(Builder builder) {
        this.links = Utils.copyList(builder.links);
        this.services = Utils.copyList(builder.services);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EnvironmentMapResponse}.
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
        builder.links = Utils.mutableList(links);
        builder.services = Utils.mutableList(services);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code links} property.
     *
     * @return the value, never null
     */
    public List<ServiceLinkResponse> links() {
        return Utils.required(links, "links");
    }

    /**
     * The {@code services} property.
     *
     * @return the value, never null
     */
    public List<EnvironmentMapNode> services() {
        return Utils.required(services, "services");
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
        EnvironmentMapResponse that = (EnvironmentMapResponse) o;
        return Objects.equals(links, that.links)
                && Objects.equals(services, that.services)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(links, services, additionalProperties);
    }

    @Override
    public String toString() {
        return "EnvironmentMapResponse{"
                + "links="
                + links
                + ", services="
                + services
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EnvironmentMapResponse}. */
    public static final class Builder {
        private List<ServiceLinkResponse> links;
        private List<EnvironmentMapNode> services;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code links} property.
         *
         * @param links the value
         * @return this builder
         */
        public Builder links(List<ServiceLinkResponse> links) {
            this.links = Utils.mutableList(links);
            return this;
        }

        /**
         * Adds an item to {@code links}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinksItem(ServiceLinkResponse item) {
            if (this.links == null) {
                this.links = new ArrayList<>();
            }
            this.links.add(item);
            return this;
        }

        /**
         * The {@code services} property.
         *
         * @param services the value
         * @return this builder
         */
        public Builder services(List<EnvironmentMapNode> services) {
            this.services = Utils.mutableList(services);
            return this;
        }

        /**
         * Adds an item to {@code services}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addServicesItem(EnvironmentMapNode item) {
            if (this.services == null) {
                this.services = new ArrayList<>();
            }
            this.services.add(item);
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
         * The {@code EnvironmentMapResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EnvironmentMapResponse build() {
            Utils.checkRequired(links, "links");
            Utils.checkRequired(services, "services");
            return new EnvironmentMapResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code EnvironmentMapResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EnvironmentMapResponse fromJson(String json) {
        return Utils.parse(json, EnvironmentMapResponse.class);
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
