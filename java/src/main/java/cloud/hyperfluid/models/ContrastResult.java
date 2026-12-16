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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContrastResult {
    @JsonProperty("bg")
    private StyleToken bg;

    @JsonProperty("fg")
    private StyleToken fg;

    @JsonProperty("min")
    private Double min;

    @JsonProperty("pass")
    private Boolean pass;

    @JsonProperty("ratio")
    private Double ratio;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContrastResult() {}

    private ContrastResult(Builder builder) {
        this.bg = builder.bg;
        this.fg = builder.fg;
        this.min = builder.min;
        this.pass = builder.pass;
        this.ratio = builder.ratio;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContrastResult}.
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
        builder.bg = bg;
        builder.fg = fg;
        builder.min = min;
        builder.pass = pass;
        builder.ratio = ratio;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code bg} property.
     *
     * @return the value, never null
     */
    public StyleToken bg() {
        return Utils.required(bg, "bg");
    }

    /**
     * The {@code fg} property.
     *
     * @return the value, never null
     */
    public StyleToken fg() {
        return Utils.required(fg, "fg");
    }

    /**
     * The {@code min} property.
     *
     * @return the value, never null
     */
    public Double min() {
        return Utils.required(min, "min");
    }

    /**
     * The {@code pass} property.
     *
     * @return the value, never null
     */
    public Boolean pass() {
        return Utils.required(pass, "pass");
    }

    /**
     * Floored to two decimals.
     *
     * @return the value, never null
     */
    public Double ratio() {
        return Utils.required(ratio, "ratio");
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
        ContrastResult that = (ContrastResult) o;
        return Objects.equals(bg, that.bg)
                && Objects.equals(fg, that.fg)
                && Objects.equals(min, that.min)
                && Objects.equals(pass, that.pass)
                && Objects.equals(ratio, that.ratio)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bg, fg, min, pass, ratio, additionalProperties);
    }

    @Override
    public String toString() {
        return "ContrastResult{"
                + "bg="
                + bg
                + ", fg="
                + fg
                + ", min="
                + min
                + ", pass="
                + pass
                + ", ratio="
                + ratio
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContrastResult}. */
    public static final class Builder {
        private StyleToken bg;
        private StyleToken fg;
        private Double min;
        private Boolean pass;
        private Double ratio;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code bg} property.
         *
         * @param bg the value
         * @return this builder
         */
        public Builder bg(StyleToken bg) {
            this.bg = bg;
            return this;
        }

        /**
         * The {@code fg} property.
         *
         * @param fg the value
         * @return this builder
         */
        public Builder fg(StyleToken fg) {
            this.fg = fg;
            return this;
        }

        /**
         * The {@code min} property.
         *
         * @param min the value
         * @return this builder
         */
        public Builder min(Double min) {
            this.min = min;
            return this;
        }

        /**
         * The {@code pass} property.
         *
         * @param pass the value
         * @return this builder
         */
        public Builder pass(Boolean pass) {
            this.pass = pass;
            return this;
        }

        /**
         * Floored to two decimals.
         *
         * @param ratio the value
         * @return this builder
         */
        public Builder ratio(Double ratio) {
            this.ratio = ratio;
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
         * The {@code ContrastResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContrastResult build() {
            Utils.checkRequired(bg, "bg");
            Utils.checkRequired(fg, "fg");
            Utils.checkRequired(min, "min");
            Utils.checkRequired(pass, "pass");
            Utils.checkRequired(ratio, "ratio");
            return new ContrastResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContrastResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContrastResult fromJson(String json) {
        return Utils.parse(json, ContrastResult.class);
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
