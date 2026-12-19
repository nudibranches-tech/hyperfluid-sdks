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
 * The organization's own certifications are not an input: the response only ever reports what the
 * platform asserted on a site.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ModelSitesResponse {
    @JsonProperty("model")
    private String model;

    @JsonProperty("sites")
    private List<ModelSiteView> sites;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ModelSitesResponse() {}

    private ModelSitesResponse(Builder builder) {
        this.model = builder.model;
        this.sites = Utils.copyList(builder.sites);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ModelSitesResponse}.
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
        builder.model = model;
        builder.sites = Utils.mutableList(sites);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code model} property.
     *
     * @return the value, never null
     */
    public String model() {
        return Utils.required(model, "model");
    }

    /**
     * The {@code sites} property.
     *
     * @return the value, never null
     */
    public List<ModelSiteView> sites() {
        return Utils.required(sites, "sites");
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
        ModelSitesResponse that = (ModelSitesResponse) o;
        return Objects.equals(model, that.model)
                && Objects.equals(sites, that.sites)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, sites, additionalProperties);
    }

    @Override
    public String toString() {
        return "ModelSitesResponse{"
                + "model="
                + model
                + ", sites="
                + sites
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ModelSitesResponse}. */
    public static final class Builder {
        private String model;
        private List<ModelSiteView> sites;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code model} property.
         *
         * @param model the value
         * @return this builder
         */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * The {@code sites} property.
         *
         * @param sites the value
         * @return this builder
         */
        public Builder sites(List<ModelSiteView> sites) {
            this.sites = Utils.mutableList(sites);
            return this;
        }

        /**
         * Adds an item to {@code sites}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSitesItem(ModelSiteView item) {
            if (this.sites == null) {
                this.sites = new ArrayList<>();
            }
            this.sites.add(item);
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
         * The {@code ModelSitesResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ModelSitesResponse build() {
            Utils.checkRequired(model, "model");
            Utils.checkRequired(sites, "sites");
            return new ModelSitesResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ModelSitesResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ModelSitesResponse fromJson(String json) {
        return Utils.parse(json, ModelSitesResponse.class);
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
