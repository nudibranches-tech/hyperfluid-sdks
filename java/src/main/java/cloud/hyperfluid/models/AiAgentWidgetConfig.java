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
 * A widget configuration. Unset optional fields stay unset on the agent: their defaults are applied
 * where they are used, never stored.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentWidgetConfig {
    @JsonProperty("allow_any_origin")
    private Boolean allowAnyOrigin;

    @JsonProperty("allowed_origins")
    private List<String> allowedOrigins;

    @JsonProperty("colour")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> colour = JsonField.missing();

    @JsonProperty("greeting")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> greeting = JsonField.missing();

    @JsonProperty("lang")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lang = JsonField.missing();

    @JsonProperty("max_question_length")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxQuestionLength = JsonField.missing();

    @JsonProperty("privacy_url")
    private String privacyUrl;

    @JsonProperty("session_retention_hours")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> sessionRetentionHours = JsonField.missing();

    @JsonProperty("suggestions")
    private List<String> suggestions;

    @JsonProperty("title")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> title = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentWidgetConfig() {}

    private AiAgentWidgetConfig(Builder builder) {
        this.allowAnyOrigin = builder.allowAnyOrigin;
        this.allowedOrigins = Utils.copyList(builder.allowedOrigins);
        this.colour = builder.colour;
        this.greeting = builder.greeting;
        this.lang = builder.lang;
        this.maxQuestionLength = builder.maxQuestionLength;
        this.privacyUrl = builder.privacyUrl;
        this.sessionRetentionHours = builder.sessionRetentionHours;
        this.suggestions = Utils.copyList(builder.suggestions);
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentWidgetConfig}.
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
        builder.allowAnyOrigin = allowAnyOrigin;
        builder.allowedOrigins = Utils.mutableList(allowedOrigins);
        builder.colour = colour;
        builder.greeting = greeting;
        builder.lang = lang;
        builder.maxQuestionLength = maxQuestionLength;
        builder.privacyUrl = privacyUrl;
        builder.sessionRetentionHours = sessionRetentionHours;
        builder.suggestions = Utils.mutableList(suggestions);
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Accept any origin. Deliberately explicit; the console flags it.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> allowAnyOrigin() {
        return Optional.ofNullable(allowAnyOrigin);
    }

    /**
     * Origins allowed to embed the widget, each <code>https://host[:port]</code> (<code>http://
     * </code> only for localhost). Required unless <code>allow_any_origin</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> allowedOrigins() {
        return Optional.ofNullable(allowedOrigins);
    }

    /**
     * <code>#rrggbb</code>. Refused when neither dark nor white text reaches WCAG AA on it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> colour() {
        return colour.asOptional();
    }

    /**
     * The {@code greeting} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> greeting() {
        return greeting.asOptional();
    }

    /**
     * <code>fr</code> or <code>en</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lang() {
        return lang.asOptional();
    }

    /**
     * Longest visitor question, 1-4000 characters. Unset: 800.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxQuestionLength() {
        return maxQuestionLength.asOptional();
    }

    /**
     * The customer's privacy notice, <code>https://</code>. Required.
     *
     * @return the value, never null
     */
    public String privacyUrl() {
        return Utils.required(privacyUrl, "privacy_url");
    }

    /**
     * Idle widget conversations are kept this long, 1-720 hours. Unset: 24.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> sessionRetentionHours() {
        return sessionRetentionHours.asOptional();
    }

    /**
     * Up to 6 suggestion chips, 200 characters each.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> suggestions() {
        return Optional.ofNullable(suggestions);
    }

    /**
     * The {@code title} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> title() {
        return title.asOptional();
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
        AiAgentWidgetConfig that = (AiAgentWidgetConfig) o;
        return Objects.equals(allowAnyOrigin, that.allowAnyOrigin)
                && Objects.equals(allowedOrigins, that.allowedOrigins)
                && Objects.equals(colour, that.colour)
                && Objects.equals(greeting, that.greeting)
                && Objects.equals(lang, that.lang)
                && Objects.equals(maxQuestionLength, that.maxQuestionLength)
                && Objects.equals(privacyUrl, that.privacyUrl)
                && Objects.equals(sessionRetentionHours, that.sessionRetentionHours)
                && Objects.equals(suggestions, that.suggestions)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowAnyOrigin,
                allowedOrigins,
                colour,
                greeting,
                lang,
                maxQuestionLength,
                privacyUrl,
                sessionRetentionHours,
                suggestions,
                title,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentWidgetConfig{"
                + "allowAnyOrigin="
                + allowAnyOrigin
                + ", allowedOrigins="
                + allowedOrigins
                + ", colour="
                + colour
                + ", greeting="
                + greeting
                + ", lang="
                + lang
                + ", maxQuestionLength="
                + maxQuestionLength
                + ", privacyUrl="
                + privacyUrl
                + ", sessionRetentionHours="
                + sessionRetentionHours
                + ", suggestions="
                + suggestions
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentWidgetConfig}. */
    public static final class Builder {
        private Boolean allowAnyOrigin;
        private List<String> allowedOrigins;
        private JsonField<String> colour = JsonField.missing();
        private JsonField<String> greeting = JsonField.missing();
        private JsonField<String> lang = JsonField.missing();
        private JsonField<Integer> maxQuestionLength = JsonField.missing();
        private String privacyUrl;
        private JsonField<Integer> sessionRetentionHours = JsonField.missing();
        private List<String> suggestions;
        private JsonField<String> title = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Accept any origin. Deliberately explicit; the console flags it.
         *
         * @param allowAnyOrigin the value
         * @return this builder
         */
        public Builder allowAnyOrigin(Boolean allowAnyOrigin) {
            this.allowAnyOrigin = allowAnyOrigin;
            return this;
        }

        /**
         * Origins allowed to embed the widget, each <code>https://host[:port]</code> (<code>http://
         * </code> only for localhost). Required unless <code>allow_any_origin</code>.
         *
         * @param allowedOrigins the value
         * @return this builder
         */
        public Builder allowedOrigins(List<String> allowedOrigins) {
            this.allowedOrigins = Utils.mutableList(allowedOrigins);
            return this;
        }

        /**
         * Adds an item to {@code allowed_origins}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowedOriginsItem(String item) {
            if (this.allowedOrigins == null) {
                this.allowedOrigins = new ArrayList<>();
            }
            this.allowedOrigins.add(item);
            return this;
        }

        /**
         * <code>#rrggbb</code>. Refused when neither dark nor white text reaches WCAG AA on it.
         *
         * @param colour the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder colour(String colour) {
            this.colour = JsonField.ofNullable(colour);
            return this;
        }

        /**
         * The {@code greeting} property.
         *
         * @param greeting the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder greeting(String greeting) {
            this.greeting = JsonField.ofNullable(greeting);
            return this;
        }

        /**
         * <code>fr</code> or <code>en</code>.
         *
         * @param lang the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lang(String lang) {
            this.lang = JsonField.ofNullable(lang);
            return this;
        }

        /**
         * Longest visitor question, 1-4000 characters. Unset: 800.
         *
         * @param maxQuestionLength the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxQuestionLength(Integer maxQuestionLength) {
            this.maxQuestionLength = JsonField.ofNullable(maxQuestionLength);
            return this;
        }

        /**
         * The customer's privacy notice, <code>https://</code>. Required.
         *
         * @param privacyUrl the value
         * @return this builder
         */
        public Builder privacyUrl(String privacyUrl) {
            this.privacyUrl = privacyUrl;
            return this;
        }

        /**
         * Idle widget conversations are kept this long, 1-720 hours. Unset: 24.
         *
         * @param sessionRetentionHours the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sessionRetentionHours(Integer sessionRetentionHours) {
            this.sessionRetentionHours = JsonField.ofNullable(sessionRetentionHours);
            return this;
        }

        /**
         * Up to 6 suggestion chips, 200 characters each.
         *
         * @param suggestions the value
         * @return this builder
         */
        public Builder suggestions(List<String> suggestions) {
            this.suggestions = Utils.mutableList(suggestions);
            return this;
        }

        /**
         * Adds an item to {@code suggestions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSuggestionsItem(String item) {
            if (this.suggestions == null) {
                this.suggestions = new ArrayList<>();
            }
            this.suggestions.add(item);
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder title(String title) {
            this.title = JsonField.ofNullable(title);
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
         * The {@code AiAgentWidgetConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentWidgetConfig build() {
            Utils.checkRequired(privacyUrl, "privacy_url");
            return new AiAgentWidgetConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentWidgetConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentWidgetConfig fromJson(String json) {
        return Utils.parse(json, AiAgentWidgetConfig.class);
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
