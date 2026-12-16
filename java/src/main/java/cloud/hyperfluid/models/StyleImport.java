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
public final class StyleImport {
    @JsonProperty("mapped")
    private List<MappedToken> mapped;

    @JsonProperty("style")
    private CatalogStyle style;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StyleImport() {}

    private StyleImport(Builder builder) {
        this.mapped = Utils.copyList(builder.mapped);
        this.style = builder.style;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StyleImport}.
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
        builder.mapped = Utils.mutableList(mapped);
        builder.style = style;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code mapped} property.
     *
     * @return the value, never null
     */
    public List<MappedToken> mapped() {
        return Utils.required(mapped, "mapped");
    }

    /**
     * The {@code style} property.
     *
     * @return the value, never null
     */
    public CatalogStyle style() {
        return Utils.required(style, "style");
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
        StyleImport that = (StyleImport) o;
        return Objects.equals(mapped, that.mapped)
                && Objects.equals(style, that.style)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(mapped, style, additionalProperties);
    }

    @Override
    public String toString() {
        return "StyleImport{"
                + "mapped="
                + mapped
                + ", style="
                + style
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StyleImport}. */
    public static final class Builder {
        private List<MappedToken> mapped;
        private CatalogStyle style;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code mapped} property.
         *
         * @param mapped the value
         * @return this builder
         */
        public Builder mapped(List<MappedToken> mapped) {
            this.mapped = Utils.mutableList(mapped);
            return this;
        }

        /**
         * Adds an item to {@code mapped}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMappedItem(MappedToken item) {
            if (this.mapped == null) {
                this.mapped = new ArrayList<>();
            }
            this.mapped.add(item);
            return this;
        }

        /**
         * The {@code style} property.
         *
         * @param style the value
         * @return this builder
         */
        public Builder style(CatalogStyle style) {
            this.style = style;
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
         * The {@code StyleImport}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StyleImport build() {
            Utils.checkRequired(mapped, "mapped");
            Utils.checkRequired(style, "style");
            return new StyleImport(this);
        }
    }

    /**
     * Parse {@code json} as {@code StyleImport}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StyleImport fromJson(String json) {
        return Utils.parse(json, StyleImport.class);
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
