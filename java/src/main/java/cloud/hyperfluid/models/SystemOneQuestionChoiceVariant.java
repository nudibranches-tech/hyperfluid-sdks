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
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SystemOneQuestionChoiceVariant {
    @JsonProperty("criteria")
    private Map<String, Object> criteria;

    @JsonProperty("instructions")
    private Object instructions;

    @JsonProperty("type")
    private String type = "choice";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SystemOneQuestionChoiceVariant() {}

    private SystemOneQuestionChoiceVariant(Builder builder) {
        this.criteria = Utils.copyMap(builder.criteria);
        this.instructions = builder.instructions;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SystemOneQuestionChoiceVariant}.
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
        builder.criteria = Utils.mutableMap(criteria);
        builder.instructions = instructions;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Choice name → description of when it applies (<code>null</code>: the name alone).
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, Object>> criteria() {
        return Optional.ofNullable(criteria);
    }

    /**
     * The {@code instructions} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> instructions() {
        return Optional.ofNullable(instructions);
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        SystemOneQuestionChoiceVariant that = (SystemOneQuestionChoiceVariant) o;
        return Objects.equals(criteria, that.criteria)
                && Objects.equals(instructions, that.instructions)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(criteria, instructions, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "SystemOneQuestionChoiceVariant{"
                + "criteria="
                + criteria
                + ", instructions="
                + instructions
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SystemOneQuestionChoiceVariant}. */
    public static final class Builder {
        private Map<String, Object> criteria;
        private Object instructions;
        private String type = "choice";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Choice name → description of when it applies (<code>null</code>: the name alone).
         *
         * @param criteria the value
         * @return this builder
         */
        public Builder criteria(Map<String, Object> criteria) {
            this.criteria = Utils.mutableMap(criteria);
            return this;
        }

        /**
         * Puts an entry in {@code criteria}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putCriteriaItem(String key, Object item) {
            if (this.criteria == null) {
                this.criteria = new LinkedHashMap<>();
            }
            this.criteria.put(key, item);
            return this;
        }

        /**
         * The {@code instructions} property.
         *
         * @param instructions the value
         * @return this builder
         */
        public Builder instructions(Object instructions) {
            this.instructions = instructions;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code SystemOneQuestionChoiceVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SystemOneQuestionChoiceVariant build() {
            Utils.checkRequired(type, "type");
            return new SystemOneQuestionChoiceVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code SystemOneQuestionChoiceVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SystemOneQuestionChoiceVariant fromJson(String json) {
        return Utils.parse(json, SystemOneQuestionChoiceVariant.class);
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
