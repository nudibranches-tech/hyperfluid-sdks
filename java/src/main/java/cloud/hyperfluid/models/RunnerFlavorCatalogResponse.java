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
 * The platform's runner sizing catalog.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RunnerFlavorCatalogResponse {
    @JsonProperty("custom_bounds")
    private CustomFlavorBoundsDto customBounds;

    @JsonProperty("default_flavor")
    private RunnerFlavorName defaultFlavor;

    @JsonProperty("flavors")
    private List<RunnerFlavorCatalogEntry> flavors;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RunnerFlavorCatalogResponse() {}

    private RunnerFlavorCatalogResponse(Builder builder) {
        this.customBounds = builder.customBounds;
        this.defaultFlavor = builder.defaultFlavor;
        this.flavors = Utils.copyList(builder.flavors);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RunnerFlavorCatalogResponse}.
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
        builder.customBounds = customBounds;
        builder.defaultFlavor = defaultFlavor;
        builder.flavors = Utils.mutableList(flavors);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code custom_bounds} property.
     *
     * @return the value, never null
     */
    public CustomFlavorBoundsDto customBounds() {
        return Utils.required(customBounds, "custom_bounds");
    }

    /**
     * The {@code default_flavor} property.
     *
     * @return the value, never null
     */
    public RunnerFlavorName defaultFlavor() {
        return Utils.required(defaultFlavor, "default_flavor");
    }

    /**
     * The {@code flavors} property.
     *
     * @return the value, never null
     */
    public List<RunnerFlavorCatalogEntry> flavors() {
        return Utils.required(flavors, "flavors");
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
        RunnerFlavorCatalogResponse that = (RunnerFlavorCatalogResponse) o;
        return Objects.equals(customBounds, that.customBounds)
                && Objects.equals(defaultFlavor, that.defaultFlavor)
                && Objects.equals(flavors, that.flavors)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customBounds, defaultFlavor, flavors, additionalProperties);
    }

    @Override
    public String toString() {
        return "RunnerFlavorCatalogResponse{"
                + "customBounds="
                + customBounds
                + ", defaultFlavor="
                + defaultFlavor
                + ", flavors="
                + flavors
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RunnerFlavorCatalogResponse}. */
    public static final class Builder {
        private CustomFlavorBoundsDto customBounds;
        private RunnerFlavorName defaultFlavor;
        private List<RunnerFlavorCatalogEntry> flavors;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code custom_bounds} property.
         *
         * @param customBounds the value
         * @return this builder
         */
        public Builder customBounds(CustomFlavorBoundsDto customBounds) {
            this.customBounds = customBounds;
            return this;
        }

        /**
         * The {@code default_flavor} property.
         *
         * @param defaultFlavor the value
         * @return this builder
         */
        public Builder defaultFlavor(RunnerFlavorName defaultFlavor) {
            this.defaultFlavor = defaultFlavor;
            return this;
        }

        /**
         * The {@code flavors} property.
         *
         * @param flavors the value
         * @return this builder
         */
        public Builder flavors(List<RunnerFlavorCatalogEntry> flavors) {
            this.flavors = Utils.mutableList(flavors);
            return this;
        }

        /**
         * Adds an item to {@code flavors}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFlavorsItem(RunnerFlavorCatalogEntry item) {
            if (this.flavors == null) {
                this.flavors = new ArrayList<>();
            }
            this.flavors.add(item);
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
         * The {@code RunnerFlavorCatalogResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RunnerFlavorCatalogResponse build() {
            Utils.checkRequired(customBounds, "custom_bounds");
            Utils.checkRequired(defaultFlavor, "default_flavor");
            Utils.checkRequired(flavors, "flavors");
            return new RunnerFlavorCatalogResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RunnerFlavorCatalogResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RunnerFlavorCatalogResponse fromJson(String json) {
        return Utils.parse(json, RunnerFlavorCatalogResponse.class);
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
