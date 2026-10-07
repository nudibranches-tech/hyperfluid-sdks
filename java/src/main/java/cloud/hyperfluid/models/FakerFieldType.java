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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FakerFieldType {
    @JsonProperty("category")
    private String category;

    @JsonProperty("description")
    private String description;

    @JsonProperty("field_type")
    private String fieldType;

    @JsonProperty("generator")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> generator = JsonField.missing();

    @JsonProperty("name")
    private String name;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FakerFieldType() {}

    private FakerFieldType(Builder builder) {
        this.category = builder.category;
        this.description = builder.description;
        this.fieldType = builder.fieldType;
        this.generator = builder.generator;
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FakerFieldType}.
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
        builder.category = category;
        builder.description = description;
        builder.fieldType = fieldType;
        builder.generator = generator;
        builder.name = name;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code category} property.
     *
     * @return the value, never null
     */
    public String category() {
        return Utils.required(category, "category");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
    }

    /**
     * The {@code field_type} property.
     *
     * @return the value, never null
     */
    public String fieldType() {
        return Utils.required(fieldType, "field_type");
    }

    /**
     * The {@code generator} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> generator() {
        return generator.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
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
        FakerFieldType that = (FakerFieldType) o;
        return Objects.equals(category, that.category)
                && Objects.equals(description, that.description)
                && Objects.equals(fieldType, that.fieldType)
                && Objects.equals(generator, that.generator)
                && Objects.equals(name, that.name)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                category, description, fieldType, generator, name, additionalProperties);
    }

    @Override
    public String toString() {
        return "FakerFieldType{"
                + "category="
                + category
                + ", description="
                + description
                + ", fieldType="
                + fieldType
                + ", generator="
                + generator
                + ", name="
                + name
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FakerFieldType}. */
    public static final class Builder {
        private String category;
        private String description;
        private String fieldType;
        private JsonField<String> generator = JsonField.missing();
        private String name;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code category} property.
         *
         * @param category the value
         * @return this builder
         */
        public Builder category(String category) {
            this.category = category;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * The {@code field_type} property.
         *
         * @param fieldType the value
         * @return this builder
         */
        public Builder fieldType(String fieldType) {
            this.fieldType = fieldType;
            return this;
        }

        /**
         * The {@code generator} property.
         *
         * @param generator the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder generator(String generator) {
            this.generator = JsonField.ofNullable(generator);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * The {@code FakerFieldType}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FakerFieldType build() {
            Utils.checkRequired(category, "category");
            Utils.checkRequired(description, "description");
            Utils.checkRequired(fieldType, "field_type");
            Utils.checkRequired(name, "name");
            return new FakerFieldType(this);
        }
    }

    /**
     * Parse {@code json} as {@code FakerFieldType}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FakerFieldType fromJson(String json) {
        return Utils.parse(json, FakerFieldType.class);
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
