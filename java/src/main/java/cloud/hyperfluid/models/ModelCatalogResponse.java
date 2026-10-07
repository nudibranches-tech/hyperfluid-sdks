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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ModelCatalogResponse {
    @JsonProperty("models")
    private List<CatalogModel> models;

    @JsonProperty("total")
    private Long total;

    @JsonProperty("vendors")
    private List<String> vendors;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ModelCatalogResponse() {}

    private ModelCatalogResponse(Builder builder) {
        this.models = Utils.copyList(builder.models);
        this.total = builder.total;
        this.vendors = Utils.copyList(builder.vendors);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ModelCatalogResponse}.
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
        builder.models = Utils.mutableList(models);
        builder.total = total;
        builder.vendors = Utils.mutableList(vendors);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code models} property.
     *
     * @return the value, never null
     */
    public List<CatalogModel> models() {
        return Utils.required(models, "models");
    }

    /**
     * The {@code total} property.
     *
     * @return the value, never null
     */
    public Long total() {
        return Utils.required(total, "total");
    }

    /**
     * The {@code vendors} property.
     *
     * @return the value, never null
     */
    public List<String> vendors() {
        return Utils.required(vendors, "vendors");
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
        ModelCatalogResponse that = (ModelCatalogResponse) o;
        return Objects.equals(models, that.models)
                && Objects.equals(total, that.total)
                && Objects.equals(vendors, that.vendors)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(models, total, vendors, additionalProperties);
    }

    @Override
    public String toString() {
        return "ModelCatalogResponse{"
                + "models="
                + models
                + ", total="
                + total
                + ", vendors="
                + vendors
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ModelCatalogResponse}. */
    public static final class Builder {
        private List<CatalogModel> models;
        private Long total;
        private List<String> vendors;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code models} property.
         *
         * @param models the value
         * @return this builder
         */
        public Builder models(List<CatalogModel> models) {
            this.models = Utils.mutableList(models);
            return this;
        }

        /**
         * Adds an item to {@code models}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addModelsItem(CatalogModel item) {
            if (this.models == null) {
                this.models = new ArrayList<>();
            }
            this.models.add(item);
            return this;
        }

        /**
         * The {@code total} property.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        /**
         * The {@code vendors} property.
         *
         * @param vendors the value
         * @return this builder
         */
        public Builder vendors(List<String> vendors) {
            this.vendors = Utils.mutableList(vendors);
            return this;
        }

        /**
         * Adds an item to {@code vendors}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addVendorsItem(String item) {
            if (this.vendors == null) {
                this.vendors = new ArrayList<>();
            }
            this.vendors.add(item);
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
         * The {@code ModelCatalogResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ModelCatalogResponse build() {
            Utils.checkRequired(models, "models");
            Utils.checkRequired(total, "total");
            Utils.checkRequired(vendors, "vendors");
            return new ModelCatalogResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ModelCatalogResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ModelCatalogResponse fromJson(String json) {
        return Utils.parse(json, ModelCatalogResponse.class);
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
