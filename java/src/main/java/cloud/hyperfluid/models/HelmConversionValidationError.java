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
public final class HelmConversionValidationError {
    @JsonProperty("code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> code = JsonField.missing();

    @JsonProperty("document")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> document = JsonField.missing();

    @JsonProperty("pointer")
    private String pointer;

    @JsonProperty("rule")
    private String rule;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HelmConversionValidationError() {}

    private HelmConversionValidationError(Builder builder) {
        this.code = builder.code;
        this.document = builder.document;
        this.pointer = builder.pointer;
        this.rule = builder.rule;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HelmConversionValidationError}.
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
        builder.document = document;
        builder.pointer = pointer;
        builder.rule = rule;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code code} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> code() {
        return code.asOptional();
    }

    /**
     * The {@code document} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> document() {
        return document.asOptional();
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
     * <code>HC001</code> to <code>HC012</code>.
     *
     * @return the value, never null
     */
    public String rule() {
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
        HelmConversionValidationError that = (HelmConversionValidationError) o;
        return Objects.equals(code, that.code)
                && Objects.equals(document, that.document)
                && Objects.equals(pointer, that.pointer)
                && Objects.equals(rule, that.rule)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, document, pointer, rule, additionalProperties);
    }

    @Override
    public String toString() {
        return "HelmConversionValidationError{"
                + "code="
                + code
                + ", document="
                + document
                + ", pointer="
                + pointer
                + ", rule="
                + rule
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HelmConversionValidationError}. */
    public static final class Builder {
        private JsonField<String> code = JsonField.missing();
        private JsonField<Long> document = JsonField.missing();
        private String pointer;
        private String rule;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code code} property.
         *
         * @param code the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder code(String code) {
            this.code = JsonField.ofNullable(code);
            return this;
        }

        /**
         * The {@code document} property.
         *
         * @param document the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder document(Long document) {
            this.document = JsonField.ofNullable(document);
            return this;
        }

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
         * <code>HC001</code> to <code>HC012</code>.
         *
         * @param rule the value
         * @return this builder
         */
        public Builder rule(String rule) {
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
         * The {@code HelmConversionValidationError}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HelmConversionValidationError build() {
            Utils.checkRequired(pointer, "pointer");
            Utils.checkRequired(rule, "rule");
            return new HelmConversionValidationError(this);
        }
    }

    /**
     * Parse {@code json} as {@code HelmConversionValidationError}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HelmConversionValidationError fromJson(String json) {
        return Utils.parse(json, HelmConversionValidationError.class);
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
