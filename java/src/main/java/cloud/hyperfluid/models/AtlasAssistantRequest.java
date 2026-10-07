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
public final class AtlasAssistantRequest {
    @JsonProperty("article_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> articleId = JsonField.missing();

    @JsonProperty("locale")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> locale = JsonField.missing();

    @JsonProperty("question")
    private String question;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AtlasAssistantRequest() {}

    private AtlasAssistantRequest(Builder builder) {
        this.articleId = builder.articleId;
        this.locale = builder.locale;
        this.question = builder.question;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AtlasAssistantRequest}.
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
        builder.articleId = articleId;
        builder.locale = locale;
        builder.question = question;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code article_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> articleId() {
        return articleId.asOptional();
    }

    /**
     * The {@code locale} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> locale() {
        return locale.asOptional();
    }

    /**
     * The {@code question} property.
     *
     * @return the value, never null
     */
    public String question() {
        return Utils.required(question, "question");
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
        AtlasAssistantRequest that = (AtlasAssistantRequest) o;
        return Objects.equals(articleId, that.articleId)
                && Objects.equals(locale, that.locale)
                && Objects.equals(question, that.question)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(articleId, locale, question, additionalProperties);
    }

    @Override
    public String toString() {
        return "AtlasAssistantRequest{"
                + "articleId="
                + articleId
                + ", locale="
                + locale
                + ", question="
                + question
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AtlasAssistantRequest}. */
    public static final class Builder {
        private JsonField<String> articleId = JsonField.missing();
        private JsonField<String> locale = JsonField.missing();
        private String question;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code article_id} property.
         *
         * @param articleId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder articleId(String articleId) {
            this.articleId = JsonField.ofNullable(articleId);
            return this;
        }

        /**
         * The {@code locale} property.
         *
         * @param locale the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder locale(String locale) {
            this.locale = JsonField.ofNullable(locale);
            return this;
        }

        /**
         * The {@code question} property.
         *
         * @param question the value
         * @return this builder
         */
        public Builder question(String question) {
            this.question = question;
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
         * The {@code AtlasAssistantRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AtlasAssistantRequest build() {
            Utils.checkRequired(question, "question");
            return new AtlasAssistantRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code AtlasAssistantRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AtlasAssistantRequest fromJson(String json) {
        return Utils.parse(json, AtlasAssistantRequest.class);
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
