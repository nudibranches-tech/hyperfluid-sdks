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
 * Dynamic label configuration with format string and placeholders. The format string contains
 * placeholders like {year}, {date}, {name} that get replaced with extracted values.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DynamicLabel {
    @JsonProperty("format")
    private String format;

    @JsonProperty("placeholders")
    private List<DynamicLabelPlaceholder> placeholders;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DynamicLabel() {}

    private DynamicLabel(Builder builder) {
        this.format = builder.format;
        this.placeholders = Utils.copyList(builder.placeholders);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DynamicLabel}.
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
        builder.placeholders = Utils.mutableList(placeholders);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Format string with placeholders (e.g., "TRAVAUX/{year}/{date}-{work_name}")
     *
     * @return the value, never null
     */
    public String format() {
        return Utils.required(format, "format");
    }

    /**
     * Placeholders to extract from the document
     *
     * @return the value, never null
     */
    public List<DynamicLabelPlaceholder> placeholders() {
        return Utils.required(placeholders, "placeholders");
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
        DynamicLabel that = (DynamicLabel) o;
        return Objects.equals(format, that.format)
                && Objects.equals(placeholders, that.placeholders)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(format, placeholders, additionalProperties);
    }

    @Override
    public String toString() {
        return "DynamicLabel{"
                + "format="
                + format
                + ", placeholders="
                + placeholders
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DynamicLabel}. */
    public static final class Builder {
        private String format;
        private List<DynamicLabelPlaceholder> placeholders;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Format string with placeholders (e.g., "TRAVAUX/{year}/{date}-{work_name}")
         *
         * @param format the value
         * @return this builder
         */
        public Builder format(String format) {
            this.format = format;
            return this;
        }

        /**
         * Placeholders to extract from the document
         *
         * @param placeholders the value
         * @return this builder
         */
        public Builder placeholders(List<DynamicLabelPlaceholder> placeholders) {
            this.placeholders = Utils.mutableList(placeholders);
            return this;
        }

        /**
         * Adds an item to {@code placeholders}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPlaceholdersItem(DynamicLabelPlaceholder item) {
            if (this.placeholders == null) {
                this.placeholders = new ArrayList<>();
            }
            this.placeholders.add(item);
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
         * The {@code DynamicLabel}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DynamicLabel build() {
            Utils.checkRequired(format, "format");
            Utils.checkRequired(placeholders, "placeholders");
            return new DynamicLabel(this);
        }
    }

    /**
     * Parse {@code json} as {@code DynamicLabel}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DynamicLabel fromJson(String json) {
        return Utils.parse(json, DynamicLabel.class);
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
