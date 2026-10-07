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

/**
 * One rung of the catalog.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RunnerFlavorCatalogEntry {
    @JsonProperty("flavor")
    private RunnerFlavorName flavor;

    @JsonProperty("resources")
    private RunnerResourcesDto resources;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RunnerFlavorCatalogEntry() {}

    private RunnerFlavorCatalogEntry(Builder builder) {
        this.flavor = builder.flavor;
        this.resources = builder.resources;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RunnerFlavorCatalogEntry}.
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
        builder.flavor = flavor;
        builder.resources = resources;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code flavor} property.
     *
     * @return the value, never null
     */
    public RunnerFlavorName flavor() {
        return Utils.required(flavor, "flavor");
    }

    /**
     * The {@code resources} property.
     *
     * @return the value, never null
     */
    public RunnerResourcesDto resources() {
        return Utils.required(resources, "resources");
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
        RunnerFlavorCatalogEntry that = (RunnerFlavorCatalogEntry) o;
        return Objects.equals(flavor, that.flavor)
                && Objects.equals(resources, that.resources)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(flavor, resources, additionalProperties);
    }

    @Override
    public String toString() {
        return "RunnerFlavorCatalogEntry{"
                + "flavor="
                + flavor
                + ", resources="
                + resources
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RunnerFlavorCatalogEntry}. */
    public static final class Builder {
        private RunnerFlavorName flavor;
        private RunnerResourcesDto resources;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code flavor} property.
         *
         * @param flavor the value
         * @return this builder
         */
        public Builder flavor(RunnerFlavorName flavor) {
            this.flavor = flavor;
            return this;
        }

        /**
         * The {@code resources} property.
         *
         * @param resources the value
         * @return this builder
         */
        public Builder resources(RunnerResourcesDto resources) {
            this.resources = resources;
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
         * The {@code RunnerFlavorCatalogEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RunnerFlavorCatalogEntry build() {
            Utils.checkRequired(flavor, "flavor");
            Utils.checkRequired(resources, "resources");
            return new RunnerFlavorCatalogEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code RunnerFlavorCatalogEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RunnerFlavorCatalogEntry fromJson(String json) {
        return Utils.parse(json, RunnerFlavorCatalogEntry.class);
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
