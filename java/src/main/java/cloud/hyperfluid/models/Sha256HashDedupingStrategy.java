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
public final class Sha256HashDedupingStrategy {
    @JsonProperty("flatten")
    private Boolean flatten;

    @JsonProperty("length")
    private Long length;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Sha256HashDedupingStrategy() {}

    private Sha256HashDedupingStrategy(Builder builder) {
        this.flatten = builder.flatten;
        this.length = builder.length;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Sha256HashDedupingStrategy}.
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
        builder.flatten = flatten;
        builder.length = length;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether to flatten directory structure (true) or preserve it (false)
     *
     * @return the value, never null
     */
    public Boolean flatten() {
        return Utils.required(flatten, "flatten");
    }

    /**
     * Number of characters from SHA256 hash to use as suffix
     *
     * @return the value, never null
     */
    public Long length() {
        return Utils.required(length, "length");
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
        Sha256HashDedupingStrategy that = (Sha256HashDedupingStrategy) o;
        return Objects.equals(flatten, that.flatten)
                && Objects.equals(length, that.length)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(flatten, length, additionalProperties);
    }

    @Override
    public String toString() {
        return "Sha256HashDedupingStrategy{"
                + "flatten="
                + flatten
                + ", length="
                + length
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Sha256HashDedupingStrategy}. */
    public static final class Builder {
        private Boolean flatten;
        private Long length;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether to flatten directory structure (true) or preserve it (false)
         *
         * @param flatten the value
         * @return this builder
         */
        public Builder flatten(Boolean flatten) {
            this.flatten = flatten;
            return this;
        }

        /**
         * Number of characters from SHA256 hash to use as suffix
         *
         * @param length the value
         * @return this builder
         */
        public Builder length(Long length) {
            this.length = length;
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
         * The {@code Sha256HashDedupingStrategy}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Sha256HashDedupingStrategy build() {
            Utils.checkRequired(flatten, "flatten");
            Utils.checkRequired(length, "length");
            return new Sha256HashDedupingStrategy(this);
        }
    }

    /**
     * Parse {@code json} as {@code Sha256HashDedupingStrategy}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Sha256HashDedupingStrategy fromJson(String json) {
        return Utils.parse(json, Sha256HashDedupingStrategy.class);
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
