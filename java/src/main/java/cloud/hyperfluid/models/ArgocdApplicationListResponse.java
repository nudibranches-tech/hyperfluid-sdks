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
public final class ArgocdApplicationListResponse {
    @JsonProperty("connection")
    private ArgocdConnectionSummary connection;

    @JsonProperty("counters")
    private ArgocdCounters counters;

    @JsonProperty("items")
    private List<ArgocdApplicationSummary> items;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdApplicationListResponse() {}

    private ArgocdApplicationListResponse(Builder builder) {
        this.connection = builder.connection;
        this.counters = builder.counters;
        this.items = Utils.copyList(builder.items);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdApplicationListResponse}.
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
        builder.connection = connection;
        builder.counters = counters;
        builder.items = Utils.mutableList(items);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code connection} property.
     *
     * @return the value, never null
     */
    public ArgocdConnectionSummary connection() {
        return Utils.required(connection, "connection");
    }

    /**
     * The {@code counters} property.
     *
     * @return the value, never null
     */
    public ArgocdCounters counters() {
        return Utils.required(counters, "counters");
    }

    /**
     * The {@code items} property.
     *
     * @return the value, never null
     */
    public List<ArgocdApplicationSummary> items() {
        return Utils.required(items, "items");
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
        ArgocdApplicationListResponse that = (ArgocdApplicationListResponse) o;
        return Objects.equals(connection, that.connection)
                && Objects.equals(counters, that.counters)
                && Objects.equals(items, that.items)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(connection, counters, items, additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdApplicationListResponse{"
                + "connection="
                + connection
                + ", counters="
                + counters
                + ", items="
                + items
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdApplicationListResponse}. */
    public static final class Builder {
        private ArgocdConnectionSummary connection;
        private ArgocdCounters counters;
        private List<ArgocdApplicationSummary> items;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code connection} property.
         *
         * @param connection the value
         * @return this builder
         */
        public Builder connection(ArgocdConnectionSummary connection) {
            this.connection = connection;
            return this;
        }

        /**
         * The {@code counters} property.
         *
         * @param counters the value
         * @return this builder
         */
        public Builder counters(ArgocdCounters counters) {
            this.counters = counters;
            return this;
        }

        /**
         * The {@code items} property.
         *
         * @param items the value
         * @return this builder
         */
        public Builder items(List<ArgocdApplicationSummary> items) {
            this.items = Utils.mutableList(items);
            return this;
        }

        /**
         * Adds an item to {@code items}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addItemsItem(ArgocdApplicationSummary item) {
            if (this.items == null) {
                this.items = new ArrayList<>();
            }
            this.items.add(item);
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
         * The {@code ArgocdApplicationListResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdApplicationListResponse build() {
            Utils.checkRequired(connection, "connection");
            Utils.checkRequired(counters, "counters");
            Utils.checkRequired(items, "items");
            return new ArgocdApplicationListResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdApplicationListResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdApplicationListResponse fromJson(String json) {
        return Utils.parse(json, ArgocdApplicationListResponse.class);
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
