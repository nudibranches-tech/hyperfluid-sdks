// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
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

/**
 * FileSorter routing configuration
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FileSorterRoutingConfig {
    @JsonProperty("default_category")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> defaultCategory = JsonField.missing();

    @JsonProperty("source_prefix_regex")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sourcePrefixRegex = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FileSorterRoutingConfig() {}

    private FileSorterRoutingConfig(Builder builder) {
        this.defaultCategory = builder.defaultCategory;
        this.sourcePrefixRegex = builder.sourcePrefixRegex;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FileSorterRoutingConfig}.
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
        builder.defaultCategory = defaultCategory;
        builder.sourcePrefixRegex = sourcePrefixRegex;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Default category if no label matches
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> defaultCategory() {
        return defaultCategory.asOptional();
    }

    /**
     * Regex to extract prefix from source path (single capture group)
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sourcePrefixRegex() {
        return sourcePrefixRegex.asOptional();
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
        FileSorterRoutingConfig that = (FileSorterRoutingConfig) o;
        return Objects.equals(defaultCategory, that.defaultCategory)
                && Objects.equals(sourcePrefixRegex, that.sourcePrefixRegex)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(defaultCategory, sourcePrefixRegex, additionalProperties);
    }

    @Override
    public String toString() {
        return "FileSorterRoutingConfig{"
                + "defaultCategory="
                + defaultCategory
                + ", sourcePrefixRegex="
                + sourcePrefixRegex
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FileSorterRoutingConfig}. */
    public static final class Builder {
        private JsonField<String> defaultCategory = JsonField.missing();
        private JsonField<String> sourcePrefixRegex = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Default category if no label matches
         *
         * @param defaultCategory the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder defaultCategory(String defaultCategory) {
            this.defaultCategory = JsonField.ofNullable(defaultCategory);
            return this;
        }

        /**
         * Regex to extract prefix from source path (single capture group)
         *
         * @param sourcePrefixRegex the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sourcePrefixRegex(String sourcePrefixRegex) {
            this.sourcePrefixRegex = JsonField.ofNullable(sourcePrefixRegex);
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
         * The {@code FileSorterRoutingConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FileSorterRoutingConfig build() {
            return new FileSorterRoutingConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code FileSorterRoutingConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FileSorterRoutingConfig fromJson(String json) {
        return Utils.parse(json, FileSorterRoutingConfig.class);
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
