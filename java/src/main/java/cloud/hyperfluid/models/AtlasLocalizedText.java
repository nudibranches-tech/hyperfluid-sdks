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
public final class AtlasLocalizedText {
    @JsonProperty("en")
    private String en;

    @JsonProperty("fr")
    private String fr;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AtlasLocalizedText() {}

    private AtlasLocalizedText(Builder builder) {
        this.en = builder.en;
        this.fr = builder.fr;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AtlasLocalizedText}.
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
        builder.en = en;
        builder.fr = fr;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code en} property.
     *
     * @return the value, never null
     */
    public String en() {
        return Utils.required(en, "en");
    }

    /**
     * The {@code fr} property.
     *
     * @return the value, never null
     */
    public String fr() {
        return Utils.required(fr, "fr");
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
        AtlasLocalizedText that = (AtlasLocalizedText) o;
        return Objects.equals(en, that.en)
                && Objects.equals(fr, that.fr)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(en, fr, additionalProperties);
    }

    @Override
    public String toString() {
        return "AtlasLocalizedText{"
                + "en="
                + en
                + ", fr="
                + fr
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AtlasLocalizedText}. */
    public static final class Builder {
        private String en;
        private String fr;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code en} property.
         *
         * @param en the value
         * @return this builder
         */
        public Builder en(String en) {
            this.en = en;
            return this;
        }

        /**
         * The {@code fr} property.
         *
         * @param fr the value
         * @return this builder
         */
        public Builder fr(String fr) {
            this.fr = fr;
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
         * The {@code AtlasLocalizedText}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AtlasLocalizedText build() {
            Utils.checkRequired(en, "en");
            Utils.checkRequired(fr, "fr");
            return new AtlasLocalizedText(this);
        }
    }

    /**
     * Parse {@code json} as {@code AtlasLocalizedText}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AtlasLocalizedText fromJson(String json) {
        return Utils.parse(json, AtlasLocalizedText.class);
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
