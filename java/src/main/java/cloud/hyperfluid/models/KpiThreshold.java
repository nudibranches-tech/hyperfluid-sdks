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
 * A colored KPI threshold (issue #2959): when the stat value crosses <code>at</code>, render it in
 * <code>color</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KpiThreshold {
    @JsonProperty("at")
    private Double at;

    @JsonProperty("color")
    private String color;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KpiThreshold() {}

    private KpiThreshold(Builder builder) {
        this.at = builder.at;
        this.color = builder.color;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KpiThreshold}.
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
        builder.at = at;
        builder.color = color;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code at} property.
     *
     * @return the value, never null
     */
    public Double at() {
        return Utils.required(at, "at");
    }

    /**
     * "success" | "warning" | "danger".
     *
     * @return the value, never null
     */
    public String color() {
        return Utils.required(color, "color");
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
        KpiThreshold that = (KpiThreshold) o;
        return Objects.equals(at, that.at)
                && Objects.equals(color, that.color)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(at, color, additionalProperties);
    }

    @Override
    public String toString() {
        return "KpiThreshold{"
                + "at="
                + at
                + ", color="
                + color
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KpiThreshold}. */
    public static final class Builder {
        private Double at;
        private String color;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code at} property.
         *
         * @param at the value
         * @return this builder
         */
        public Builder at(Double at) {
            this.at = at;
            return this;
        }

        /**
         * "success" | "warning" | "danger".
         *
         * @param color the value
         * @return this builder
         */
        public Builder color(String color) {
            this.color = color;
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
         * The {@code KpiThreshold}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KpiThreshold build() {
            Utils.checkRequired(at, "at");
            Utils.checkRequired(color, "color");
            return new KpiThreshold(this);
        }
    }

    /**
     * Parse {@code json} as {@code KpiThreshold}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KpiThreshold fromJson(String json) {
        return Utils.parse(json, KpiThreshold.class);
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
