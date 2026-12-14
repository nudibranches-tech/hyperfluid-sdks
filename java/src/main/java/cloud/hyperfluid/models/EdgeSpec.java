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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EdgeSpec {
    @JsonProperty("provides")
    private List<Edge> provides;

    @JsonProperty("stores_in")
    private List<Edge> storesIn;

    @JsonProperty("uses")
    private List<Edge> uses;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EdgeSpec() {}

    private EdgeSpec(Builder builder) {
        this.provides = Utils.copyList(builder.provides);
        this.storesIn = Utils.copyList(builder.storesIn);
        this.uses = Utils.copyList(builder.uses);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EdgeSpec}.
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
        builder.provides = Utils.mutableList(provides);
        builder.storesIn = Utils.mutableList(storesIn);
        builder.uses = Utils.mutableList(uses);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code provides} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Edge>> provides() {
        return Optional.ofNullable(provides);
    }

    /**
     * The {@code stores_in} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Edge>> storesIn() {
        return Optional.ofNullable(storesIn);
    }

    /**
     * The {@code uses} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Edge>> uses() {
        return Optional.ofNullable(uses);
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
        EdgeSpec that = (EdgeSpec) o;
        return Objects.equals(provides, that.provides)
                && Objects.equals(storesIn, that.storesIn)
                && Objects.equals(uses, that.uses)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(provides, storesIn, uses, additionalProperties);
    }

    @Override
    public String toString() {
        return "EdgeSpec{"
                + "provides="
                + provides
                + ", storesIn="
                + storesIn
                + ", uses="
                + uses
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EdgeSpec}. */
    public static final class Builder {
        private List<Edge> provides;
        private List<Edge> storesIn;
        private List<Edge> uses;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code provides} property.
         *
         * @param provides the value
         * @return this builder
         */
        public Builder provides(List<Edge> provides) {
            this.provides = Utils.mutableList(provides);
            return this;
        }

        /**
         * Adds an item to {@code provides}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addProvidesItem(Edge item) {
            if (this.provides == null) {
                this.provides = new ArrayList<>();
            }
            this.provides.add(item);
            return this;
        }

        /**
         * The {@code stores_in} property.
         *
         * @param storesIn the value
         * @return this builder
         */
        public Builder storesIn(List<Edge> storesIn) {
            this.storesIn = Utils.mutableList(storesIn);
            return this;
        }

        /**
         * Adds an item to {@code stores_in}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addStoresInItem(Edge item) {
            if (this.storesIn == null) {
                this.storesIn = new ArrayList<>();
            }
            this.storesIn.add(item);
            return this;
        }

        /**
         * The {@code uses} property.
         *
         * @param uses the value
         * @return this builder
         */
        public Builder uses(List<Edge> uses) {
            this.uses = Utils.mutableList(uses);
            return this;
        }

        /**
         * Adds an item to {@code uses}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addUsesItem(Edge item) {
            if (this.uses == null) {
                this.uses = new ArrayList<>();
            }
            this.uses.add(item);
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
         * The {@code EdgeSpec}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EdgeSpec build() {
            return new EdgeSpec(this);
        }
    }

    /**
     * Parse {@code json} as {@code EdgeSpec}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EdgeSpec fromJson(String json) {
        return Utils.parse(json, EdgeSpec.class);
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
