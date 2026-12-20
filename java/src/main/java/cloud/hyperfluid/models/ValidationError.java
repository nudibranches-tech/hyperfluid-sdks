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
 * One line-level error of a rejected batch (at most <code>VALIDATION_ERRORS_MAX</code>). <code>line
 * </code> is 0-based; <code>None</code> for a file-level error.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ValidationError {
    @JsonProperty("code")
    private String code;

    @JsonProperty("line")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> line = JsonField.missing();

    @JsonProperty("message")
    private String message;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ValidationError() {}

    private ValidationError(Builder builder) {
        this.code = builder.code;
        this.line = builder.line;
        this.message = builder.message;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ValidationError}.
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
        builder.code = code;
        builder.line = line;
        builder.message = message;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code code} property.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * The {@code line} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> line() {
        return line.asOptional();
    }

    /**
     * The {@code message} property.
     *
     * @return the value, never null
     */
    public String message() {
        return Utils.required(message, "message");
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
        ValidationError that = (ValidationError) o;
        return Objects.equals(code, that.code)
                && Objects.equals(line, that.line)
                && Objects.equals(message, that.message)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, line, message, additionalProperties);
    }

    @Override
    public String toString() {
        return "ValidationError{"
                + "code="
                + code
                + ", line="
                + line
                + ", message="
                + message
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ValidationError}. */
    public static final class Builder {
        private String code;
        private JsonField<Integer> line = JsonField.missing();
        private String message;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code code} property.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * The {@code line} property.
         *
         * @param line the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder line(Integer line) {
            this.line = JsonField.ofNullable(line);
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value
         * @return this builder
         */
        public Builder message(String message) {
            this.message = message;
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
         * The {@code ValidationError}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ValidationError build() {
            Utils.checkRequired(code, "code");
            Utils.checkRequired(message, "message");
            return new ValidationError(this);
        }
    }

    /**
     * Parse {@code json} as {@code ValidationError}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ValidationError fromJson(String json) {
        return Utils.parse(json, ValidationError.class);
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
