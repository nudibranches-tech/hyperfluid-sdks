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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A locale key a declared language lacks, or a Term that does not say a declared language.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TranslationMissing {
    @JsonProperty("key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> key = JsonField.missing();

    @JsonProperty("language")
    private String language;

    @JsonProperty("screens")
    private List<String> screens;

    @JsonProperty("term")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> term = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TranslationMissing() {}

    private TranslationMissing(Builder builder) {
        this.key = builder.key;
        this.language = builder.language;
        this.screens = Utils.copyList(builder.screens);
        this.term = builder.term;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TranslationMissing}.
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
        builder.key = key;
        builder.language = language;
        builder.screens = Utils.mutableList(screens);
        builder.term = term;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The locale key; absent for a Term.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> key() {
        return key.asOptional();
    }

    /**
     * The {@code language} property.
     *
     * @return the value, never null
     */
    public String language() {
        return Utils.required(language, "language");
    }

    /**
     * The Screens whose renders show the key's text, when known.
     *
     * @return the value, never null
     */
    public List<String> screens() {
        return Utils.required(screens, "screens");
    }

    /**
     * The Term id; absent for a locale key.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> term() {
        return term.asOptional();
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
        TranslationMissing that = (TranslationMissing) o;
        return Objects.equals(key, that.key)
                && Objects.equals(language, that.language)
                && Objects.equals(screens, that.screens)
                && Objects.equals(term, that.term)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, language, screens, term, additionalProperties);
    }

    @Override
    public String toString() {
        return "TranslationMissing{"
                + "key="
                + key
                + ", language="
                + language
                + ", screens="
                + screens
                + ", term="
                + term
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TranslationMissing}. */
    public static final class Builder {
        private JsonField<String> key = JsonField.missing();
        private String language;
        private List<String> screens;
        private JsonField<String> term = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The locale key; absent for a Term.
         *
         * @param key the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder key(String key) {
            this.key = JsonField.ofNullable(key);
            return this;
        }

        /**
         * The {@code language} property.
         *
         * @param language the value
         * @return this builder
         */
        public Builder language(String language) {
            this.language = language;
            return this;
        }

        /**
         * The Screens whose renders show the key's text, when known.
         *
         * @param screens the value
         * @return this builder
         */
        public Builder screens(List<String> screens) {
            this.screens = Utils.mutableList(screens);
            return this;
        }

        /**
         * Adds an item to {@code screens}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScreensItem(String item) {
            if (this.screens == null) {
                this.screens = new ArrayList<>();
            }
            this.screens.add(item);
            return this;
        }

        /**
         * The Term id; absent for a locale key.
         *
         * @param term the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder term(String term) {
            this.term = JsonField.ofNullable(term);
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
         * The {@code TranslationMissing}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TranslationMissing build() {
            Utils.checkRequired(language, "language");
            Utils.checkRequired(screens, "screens");
            return new TranslationMissing(this);
        }
    }

    /**
     * Parse {@code json} as {@code TranslationMissing}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TranslationMissing fromJson(String json) {
        return Utils.parse(json, TranslationMissing.class);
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
