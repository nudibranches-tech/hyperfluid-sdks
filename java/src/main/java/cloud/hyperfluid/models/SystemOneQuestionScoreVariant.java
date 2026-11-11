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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SystemOneQuestionScoreVariant {
    @JsonProperty("criteria")
    private List<Object> criteria;

    @JsonProperty("instructions")
    private Object instructions;

    @JsonProperty("type")
    private String type = "score";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SystemOneQuestionScoreVariant() {}

    private SystemOneQuestionScoreVariant(Builder builder) {
        this.criteria = Utils.copyList(builder.criteria);
        this.instructions = builder.instructions;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SystemOneQuestionScoreVariant}.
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
        builder.criteria = Utils.mutableList(criteria);
        builder.instructions = instructions;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Rubric levels, lowest first: a level's position is its score.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Object>> criteria() {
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
        SystemOneQuestionScoreVariant that = (SystemOneQuestionScoreVariant) o;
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
        return "SystemOneQuestionScoreVariant{"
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

    /** Builds {@link SystemOneQuestionScoreVariant}. */
    public static final class Builder {
        private List<Object> criteria;
        private Object instructions;
        private String type = "score";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Rubric levels, lowest first: a level's position is its score.
         *
         * @param criteria the value
         * @return this builder
         */
        public Builder criteria(List<Object> criteria) {
            this.criteria = Utils.mutableList(criteria);
            return this;
        }

        /**
         * Adds an item to {@code criteria}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCriteriaItem(Object item) {
            if (this.criteria == null) {
                this.criteria = new ArrayList<>();
            }
            this.criteria.add(item);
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
         * The {@code SystemOneQuestionScoreVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SystemOneQuestionScoreVariant build() {
            Utils.checkRequired(type, "type");
            return new SystemOneQuestionScoreVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code SystemOneQuestionScoreVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SystemOneQuestionScoreVariant fromJson(String json) {
        return Utils.parse(json, SystemOneQuestionScoreVariant.class);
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
