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
 * The public read: overrides already shaped as i18next resource bundles, keyed by console namespace
 * (<code>signup</code>, <code>invite</code>, <code>system</code>) and nested exactly like the
 * shipped locale files, so the SPA merges them in without mapping anything itself.
 *
 * <p>Only overridden keys appear. An empty <code>bundles</code> is the normal answer on a
 * deployment that never customised the copy.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PublicSignupPageCopy {
    @JsonProperty("bundles")
    private Map<String, Object> bundles;

    @JsonProperty("locale")
    private String locale;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PublicSignupPageCopy() {}

    private PublicSignupPageCopy(Builder builder) {
        this.bundles = Utils.copyMap(builder.bundles);
        this.locale = builder.locale;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PublicSignupPageCopy}.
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
        builder.bundles = Utils.mutableMap(bundles);
        builder.locale = locale;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>{ "signup": { "brand": { "tagline": "…" } } }</code>
     *
     * @return the value, never null
     */
    public Map<String, Object> bundles() {
        return Utils.required(bundles, "bundles");
    }

    /**
     * The {@code locale} property.
     *
     * @return the value, never null
     */
    public String locale() {
        return Utils.required(locale, "locale");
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
        PublicSignupPageCopy that = (PublicSignupPageCopy) o;
        return Objects.equals(bundles, that.bundles)
                && Objects.equals(locale, that.locale)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bundles, locale, additionalProperties);
    }

    @Override
    public String toString() {
        return "PublicSignupPageCopy{"
                + "bundles="
                + bundles
                + ", locale="
                + locale
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PublicSignupPageCopy}. */
    public static final class Builder {
        private Map<String, Object> bundles;
        private String locale;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>{ "signup": { "brand": { "tagline": "…" } } }</code>
         *
         * @param bundles the value
         * @return this builder
         */
        public Builder bundles(Map<String, Object> bundles) {
            this.bundles = Utils.mutableMap(bundles);
            return this;
        }

        /**
         * Puts an entry in {@code bundles}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putBundlesItem(String key, Object item) {
            if (this.bundles == null) {
                this.bundles = new LinkedHashMap<>();
            }
            this.bundles.put(key, item);
            return this;
        }

        /**
         * The {@code locale} property.
         *
         * @param locale the value
         * @return this builder
         */
        public Builder locale(String locale) {
            this.locale = locale;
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
         * The {@code PublicSignupPageCopy}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PublicSignupPageCopy build() {
            Utils.checkRequired(bundles, "bundles");
            Utils.checkRequired(locale, "locale");
            return new PublicSignupPageCopy(this);
        }
    }

    /**
     * Parse {@code json} as {@code PublicSignupPageCopy}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PublicSignupPageCopy fromJson(String json) {
        return Utils.parse(json, PublicSignupPageCopy.class);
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
