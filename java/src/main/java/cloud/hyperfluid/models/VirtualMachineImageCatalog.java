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
public final class VirtualMachineImageCatalog {
    @JsonProperty("sources")
    private List<VirtualMachineImageCatalogSource> sources;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private VirtualMachineImageCatalog() {}

    private VirtualMachineImageCatalog(Builder builder) {
        this.sources = Utils.copyList(builder.sources);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code VirtualMachineImageCatalog}.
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
        builder.sources = Utils.mutableList(sources);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Only sources with at least one enabled image.
     *
     * @return the value, never null
     */
    public List<VirtualMachineImageCatalogSource> sources() {
        return Utils.required(sources, "sources");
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
        VirtualMachineImageCatalog that = (VirtualMachineImageCatalog) o;
        return Objects.equals(sources, that.sources)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sources, additionalProperties);
    }

    @Override
    public String toString() {
        return "VirtualMachineImageCatalog{"
                + "sources="
                + sources
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link VirtualMachineImageCatalog}. */
    public static final class Builder {
        private List<VirtualMachineImageCatalogSource> sources;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Only sources with at least one enabled image.
         *
         * @param sources the value
         * @return this builder
         */
        public Builder sources(List<VirtualMachineImageCatalogSource> sources) {
            this.sources = Utils.mutableList(sources);
            return this;
        }

        /**
         * Adds an item to {@code sources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSourcesItem(VirtualMachineImageCatalogSource item) {
            if (this.sources == null) {
                this.sources = new ArrayList<>();
            }
            this.sources.add(item);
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
         * The {@code VirtualMachineImageCatalog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public VirtualMachineImageCatalog build() {
            Utils.checkRequired(sources, "sources");
            return new VirtualMachineImageCatalog(this);
        }
    }

    /**
     * Parse {@code json} as {@code VirtualMachineImageCatalog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VirtualMachineImageCatalog fromJson(String json) {
        return Utils.parse(json, VirtualMachineImageCatalog.class);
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
