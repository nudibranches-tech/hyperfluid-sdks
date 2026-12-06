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
public final class EnvironmentRef {
    @JsonProperty("classification")
    private EnvironmentClassification classification;

    @JsonProperty("slug")
    private String slug;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EnvironmentRef() {}

    private EnvironmentRef(Builder builder) {
        this.classification = builder.classification;
        this.slug = builder.slug;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EnvironmentRef}.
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
        builder.classification = classification;
        builder.slug = slug;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code classification} property.
     *
     * @return the value, never null
     */
    public EnvironmentClassification classification() {
        return Utils.required(classification, "classification");
    }

    /**
     * The {@code slug} property.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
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
        EnvironmentRef that = (EnvironmentRef) o;
        return Objects.equals(classification, that.classification)
                && Objects.equals(slug, that.slug)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(classification, slug, additionalProperties);
    }

    @Override
    public String toString() {
        return "EnvironmentRef{"
                + "classification="
                + classification
                + ", slug="
                + slug
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EnvironmentRef}. */
    public static final class Builder {
        private EnvironmentClassification classification;
        private String slug;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code classification} property.
         *
         * @param classification the value
         * @return this builder
         */
        public Builder classification(EnvironmentClassification classification) {
            this.classification = classification;
            return this;
        }

        /**
         * The {@code slug} property.
         *
         * @param slug the value
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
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
         * The {@code EnvironmentRef}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EnvironmentRef build() {
            Utils.checkRequired(classification, "classification");
            Utils.checkRequired(slug, "slug");
            return new EnvironmentRef(this);
        }
    }

    /**
     * Parse {@code json} as {@code EnvironmentRef}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EnvironmentRef fromJson(String json) {
        return Utils.parse(json, EnvironmentRef.class);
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
