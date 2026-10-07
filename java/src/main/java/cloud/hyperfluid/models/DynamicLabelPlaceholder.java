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

/**
 * Placeholder definition for dynamic labels. Used to extract variable parts from documents (dates,
 * names, etc.)
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DynamicLabelPlaceholder {
    @JsonProperty("format")
    private String format;

    @JsonProperty("id")
    private String id;

    @JsonProperty("rules")
    private List<String> rules;

    @JsonProperty("source")
    private String source;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DynamicLabelPlaceholder() {}

    private DynamicLabelPlaceholder(Builder builder) {
        this.format = builder.format;
        this.id = builder.id;
        this.rules = Utils.copyList(builder.rules);
        this.source = builder.source;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DynamicLabelPlaceholder}.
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
        builder.format = format;
        builder.id = id;
        builder.rules = Utils.mutableList(rules);
        builder.source = source;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Expected format (e.g., "YYYY", "YYMMDD", "Texte en majuscules")
     *
     * @return the value, never null
     */
    public String format() {
        return Utils.required(format, "format");
    }

    /**
     * Unique identifier for this placeholder (e.g., "year", "employee_name")
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * Validation rules for the extracted value
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> rules() {
        return Optional.ofNullable(rules);
    }

    /**
     * Instructions for the LLM on how to extract this value from the document
     *
     * @return the value, never null
     */
    public String source() {
        return Utils.required(source, "source");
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
        DynamicLabelPlaceholder that = (DynamicLabelPlaceholder) o;
        return Objects.equals(format, that.format)
                && Objects.equals(id, that.id)
                && Objects.equals(rules, that.rules)
                && Objects.equals(source, that.source)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(format, id, rules, source, additionalProperties);
    }

    @Override
    public String toString() {
        return "DynamicLabelPlaceholder{"
                + "format="
                + format
                + ", id="
                + id
                + ", rules="
                + rules
                + ", source="
                + source
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DynamicLabelPlaceholder}. */
    public static final class Builder {
        private String format;
        private String id;
        private List<String> rules;
        private String source;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Expected format (e.g., "YYYY", "YYMMDD", "Texte en majuscules")
         *
         * @param format the value
         * @return this builder
         */
        public Builder format(String format) {
            this.format = format;
            return this;
        }

        /**
         * Unique identifier for this placeholder (e.g., "year", "employee_name")
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Validation rules for the extracted value
         *
         * @param rules the value
         * @return this builder
         */
        public Builder rules(List<String> rules) {
            this.rules = Utils.mutableList(rules);
            return this;
        }

        /**
         * Adds an item to {@code rules}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRulesItem(String item) {
            if (this.rules == null) {
                this.rules = new ArrayList<>();
            }
            this.rules.add(item);
            return this;
        }

        /**
         * Instructions for the LLM on how to extract this value from the document
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(String source) {
            this.source = source;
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
         * The {@code DynamicLabelPlaceholder}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DynamicLabelPlaceholder build() {
            Utils.checkRequired(format, "format");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(source, "source");
            return new DynamicLabelPlaceholder(this);
        }
    }

    /**
     * Parse {@code json} as {@code DynamicLabelPlaceholder}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DynamicLabelPlaceholder fromJson(String json) {
        return Utils.parse(json, DynamicLabelPlaceholder.class);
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
