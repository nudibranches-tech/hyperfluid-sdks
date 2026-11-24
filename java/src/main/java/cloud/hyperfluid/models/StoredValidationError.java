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
 * The stored and served form of a [<code>ValidationError</code>] (the run row's <code>
 * validation_errors</code>): the same two strings, readable back.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class StoredValidationError {
    @JsonProperty("pointer")
    private String pointer;

    @JsonProperty("rule")
    private RuleId rule;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private StoredValidationError() {}

    private StoredValidationError(Builder builder) {
        this.pointer = builder.pointer;
        this.rule = builder.rule;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code StoredValidationError}.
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
        builder.pointer = pointer;
        builder.rule = rule;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code pointer} property.
     *
     * @return the value, never null
     */
    public String pointer() {
        return Utils.required(pointer, "pointer");
    }

    /**
     * The {@code rule} property.
     *
     * @return the value, never null
     */
    public RuleId rule() {
        return Utils.required(rule, "rule");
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
        StoredValidationError that = (StoredValidationError) o;
        return Objects.equals(pointer, that.pointer)
                && Objects.equals(rule, that.rule)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pointer, rule, additionalProperties);
    }

    @Override
    public String toString() {
        return "StoredValidationError{"
                + "pointer="
                + pointer
                + ", rule="
                + rule
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link StoredValidationError}. */
    public static final class Builder {
        private String pointer;
        private RuleId rule;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code pointer} property.
         *
         * @param pointer the value
         * @return this builder
         */
        public Builder pointer(String pointer) {
            this.pointer = pointer;
            return this;
        }

        /**
         * The {@code rule} property.
         *
         * @param rule the value
         * @return this builder
         */
        public Builder rule(RuleId rule) {
            this.rule = rule;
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
         * The {@code StoredValidationError}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public StoredValidationError build() {
            Utils.checkRequired(pointer, "pointer");
            Utils.checkRequired(rule, "rule");
            return new StoredValidationError(this);
        }
    }

    /**
     * Parse {@code json} as {@code StoredValidationError}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static StoredValidationError fromJson(String json) {
        return Utils.parse(json, StoredValidationError.class);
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
