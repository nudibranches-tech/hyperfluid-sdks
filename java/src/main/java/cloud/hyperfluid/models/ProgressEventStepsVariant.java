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
 * The steps still to come, in order: the ones not begun yet are replaced by these.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ProgressEventStepsVariant {
    @JsonProperty("steps")
    private List<ProgressStep> steps;

    @JsonProperty("type")
    private String type = "steps";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ProgressEventStepsVariant() {}

    private ProgressEventStepsVariant(Builder builder) {
        this.steps = Utils.copyList(builder.steps);
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ProgressEventStepsVariant}.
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
        builder.steps = Utils.mutableList(steps);
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code steps} property.
     *
     * @return the value, never null
     */
    public List<ProgressStep> steps() {
        return Utils.required(steps, "steps");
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
        ProgressEventStepsVariant that = (ProgressEventStepsVariant) o;
        return Objects.equals(steps, that.steps)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(steps, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "ProgressEventStepsVariant{"
                + "steps="
                + steps
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ProgressEventStepsVariant}. */
    public static final class Builder {
        private List<ProgressStep> steps;
        private String type = "steps";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code steps} property.
         *
         * @param steps the value
         * @return this builder
         */
        public Builder steps(List<ProgressStep> steps) {
            this.steps = Utils.mutableList(steps);
            return this;
        }

        /**
         * Adds an item to {@code steps}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addStepsItem(ProgressStep item) {
            if (this.steps == null) {
                this.steps = new ArrayList<>();
            }
            this.steps.add(item);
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
         * The {@code ProgressEventStepsVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ProgressEventStepsVariant build() {
            Utils.checkRequired(steps, "steps");
            Utils.checkRequired(type, "type");
            return new ProgressEventStepsVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code ProgressEventStepsVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ProgressEventStepsVariant fromJson(String json) {
        return Utils.parse(json, ProgressEventStepsVariant.class);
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
