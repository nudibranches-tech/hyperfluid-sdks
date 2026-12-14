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
public final class Spec {
    @JsonProperty("edges")
    private EdgeSpec edges;

    @JsonProperty("functional")
    private FunctionalSpec functional;

    @JsonProperty("infra")
    private InfraSpec infra;

    @JsonProperty("product")
    private ProductSpec product;

    @JsonProperty("technical")
    private TechnicalSpec technical;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Spec() {}

    private Spec(Builder builder) {
        this.edges = builder.edges;
        this.functional = builder.functional;
        this.infra = builder.infra;
        this.product = builder.product;
        this.technical = builder.technical;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Spec}.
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
        builder.edges = edges;
        builder.functional = functional;
        builder.infra = infra;
        builder.product = product;
        builder.technical = technical;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code edges} property.
     *
     * @return the value, empty when unset
     */
    public Optional<EdgeSpec> edges() {
        return Optional.ofNullable(edges);
    }

    /**
     * The {@code functional} property.
     *
     * @return the value, empty when unset
     */
    public Optional<FunctionalSpec> functional() {
        return Optional.ofNullable(functional);
    }

    /**
     * The {@code infra} property.
     *
     * @return the value, empty when unset
     */
    public Optional<InfraSpec> infra() {
        return Optional.ofNullable(infra);
    }

    /**
     * The {@code product} property.
     *
     * @return the value, empty when unset
     */
    public Optional<ProductSpec> product() {
        return Optional.ofNullable(product);
    }

    /**
     * The {@code technical} property.
     *
     * @return the value, empty when unset
     */
    public Optional<TechnicalSpec> technical() {
        return Optional.ofNullable(technical);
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
        Spec that = (Spec) o;
        return Objects.equals(edges, that.edges)
                && Objects.equals(functional, that.functional)
                && Objects.equals(infra, that.infra)
                && Objects.equals(product, that.product)
                && Objects.equals(technical, that.technical)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(edges, functional, infra, product, technical, additionalProperties);
    }

    @Override
    public String toString() {
        return "Spec{"
                + "edges="
                + edges
                + ", functional="
                + functional
                + ", infra="
                + infra
                + ", product="
                + product
                + ", technical="
                + technical
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Spec}. */
    public static final class Builder {
        private EdgeSpec edges;
        private FunctionalSpec functional;
        private InfraSpec infra;
        private ProductSpec product;
        private TechnicalSpec technical;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code edges} property.
         *
         * @param edges the value
         * @return this builder
         */
        public Builder edges(EdgeSpec edges) {
            this.edges = edges;
            return this;
        }

        /**
         * The {@code functional} property.
         *
         * @param functional the value
         * @return this builder
         */
        public Builder functional(FunctionalSpec functional) {
            this.functional = functional;
            return this;
        }

        /**
         * The {@code infra} property.
         *
         * @param infra the value
         * @return this builder
         */
        public Builder infra(InfraSpec infra) {
            this.infra = infra;
            return this;
        }

        /**
         * The {@code product} property.
         *
         * @param product the value
         * @return this builder
         */
        public Builder product(ProductSpec product) {
            this.product = product;
            return this;
        }

        /**
         * The {@code technical} property.
         *
         * @param technical the value
         * @return this builder
         */
        public Builder technical(TechnicalSpec technical) {
            this.technical = technical;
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
         * The {@code Spec}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Spec build() {
            return new Spec(this);
        }
    }

    /**
     * Parse {@code json} as {@code Spec}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Spec fromJson(String json) {
        return Utils.parse(json, Spec.class);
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
