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

import java.time.OffsetDateTime;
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
public final class ArgocdRevisionOverride {
    @JsonProperty("applied")
    private String applied;

    @JsonProperty("at")
    private OffsetDateTime at;

    @JsonProperty("by_name")
    private String byName;

    @JsonProperty("original")
    private String original;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdRevisionOverride() {}

    private ArgocdRevisionOverride(Builder builder) {
        this.applied = builder.applied;
        this.at = builder.at;
        this.byName = builder.byName;
        this.original = builder.original;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdRevisionOverride}.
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
        builder.applied = applied;
        builder.at = at;
        builder.byName = byName;
        builder.original = original;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code applied} property.
     *
     * @return the value, never null
     */
    public String applied() {
        return Utils.required(applied, "applied");
    }

    /**
     * The {@code at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime at() {
        return Utils.required(at, "at");
    }

    /**
     * The {@code by_name} property.
     *
     * @return the value, never null
     */
    public String byName() {
        return Utils.required(byName, "by_name");
    }

    /**
     * The {@code original} property.
     *
     * @return the value, never null
     */
    public String original() {
        return Utils.required(original, "original");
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
        ArgocdRevisionOverride that = (ArgocdRevisionOverride) o;
        return Objects.equals(applied, that.applied)
                && Objects.equals(at, that.at)
                && Objects.equals(byName, that.byName)
                && Objects.equals(original, that.original)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(applied, at, byName, original, additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdRevisionOverride{"
                + "applied="
                + applied
                + ", at="
                + at
                + ", byName="
                + byName
                + ", original="
                + original
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdRevisionOverride}. */
    public static final class Builder {
        private String applied;
        private OffsetDateTime at;
        private String byName;
        private String original;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code applied} property.
         *
         * @param applied the value
         * @return this builder
         */
        public Builder applied(String applied) {
            this.applied = applied;
            return this;
        }

        /**
         * The {@code at} property.
         *
         * @param at the value
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = at;
            return this;
        }

        /**
         * The {@code by_name} property.
         *
         * @param byName the value
         * @return this builder
         */
        public Builder byName(String byName) {
            this.byName = byName;
            return this;
        }

        /**
         * The {@code original} property.
         *
         * @param original the value
         * @return this builder
         */
        public Builder original(String original) {
            this.original = original;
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
         * The {@code ArgocdRevisionOverride}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdRevisionOverride build() {
            Utils.checkRequired(applied, "applied");
            Utils.checkRequired(at, "at");
            Utils.checkRequired(byName, "by_name");
            Utils.checkRequired(original, "original");
            return new ArgocdRevisionOverride(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdRevisionOverride}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdRevisionOverride fromJson(String json) {
        return Utils.parse(json, ArgocdRevisionOverride.class);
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
