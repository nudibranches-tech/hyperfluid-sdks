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

/**
 * A rows-mode decide step added after a document pipeline's text extraction.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DecideStepConfig {
    @JsonProperty("max_content_chars")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> maxContentChars = JsonField.missing();

    @JsonProperty("questions")
    private Map<String, SystemOneQuestion> questions;

    @JsonProperty("route_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> routeBy = JsonField.missing();

    @JsonProperty("url")
    private String url;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DecideStepConfig() {}

    private DecideStepConfig(Builder builder) {
        this.maxContentChars = builder.maxContentChars;
        this.questions = Utils.copyMap(builder.questions);
        this.routeBy = builder.routeBy;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DecideStepConfig}.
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
        builder.maxContentChars = maxContentChars;
        builder.questions = Utils.mutableMap(questions);
        builder.routeBy = routeBy;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Cap on the row content sent as the decision state, in characters.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> maxContentChars() {
        return maxContentChars.asOptional();
    }

    /**
     * System One questions keyed by question id <code>[a-z0-9_]{1,32}</code>.
     *
     * @return the value, never null
     */
    public Map<String, SystemOneQuestion> questions() {
        return Utils.required(questions, "questions");
    }

    /**
     * Id of a <code>choice</code> question whose label becomes the row's category, so a category
     * router downstream files the document by it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> routeBy() {
        return routeBy.asOptional();
    }

    /**
     * Per-model gateway URL <code>
     * &lt;gw&gt;/v1/organizations/&lt;org&gt;/(models|shared-models)/&lt;model&gt;</code>. The
     * operator mints the pipeline's gateway key for it.
     *
     * @return the value, never null
     */
    public String url() {
        return Utils.required(url, "url");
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
        DecideStepConfig that = (DecideStepConfig) o;
        return Objects.equals(maxContentChars, that.maxContentChars)
                && Objects.equals(questions, that.questions)
                && Objects.equals(routeBy, that.routeBy)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maxContentChars, questions, routeBy, url, additionalProperties);
    }

    @Override
    public String toString() {
        return "DecideStepConfig{"
                + "maxContentChars="
                + maxContentChars
                + ", questions="
                + questions
                + ", routeBy="
                + routeBy
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DecideStepConfig}. */
    public static final class Builder {
        private JsonField<Long> maxContentChars = JsonField.missing();
        private Map<String, SystemOneQuestion> questions;
        private JsonField<String> routeBy = JsonField.missing();
        private String url;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Cap on the row content sent as the decision state, in characters.
         *
         * @param maxContentChars the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxContentChars(Long maxContentChars) {
            this.maxContentChars = JsonField.ofNullable(maxContentChars);
            return this;
        }

        /**
         * System One questions keyed by question id <code>[a-z0-9_]{1,32}</code>.
         *
         * @param questions the value
         * @return this builder
         */
        public Builder questions(Map<String, SystemOneQuestion> questions) {
            this.questions = Utils.mutableMap(questions);
            return this;
        }

        /**
         * Puts an entry in {@code questions}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putQuestionsItem(String key, SystemOneQuestion item) {
            if (this.questions == null) {
                this.questions = new LinkedHashMap<>();
            }
            this.questions.put(key, item);
            return this;
        }

        /**
         * Id of a <code>choice</code> question whose label becomes the row's category, so a
         * category router downstream files the document by it.
         *
         * @param routeBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder routeBy(String routeBy) {
            this.routeBy = JsonField.ofNullable(routeBy);
            return this;
        }

        /**
         * Per-model gateway URL <code>
         * &lt;gw&gt;/v1/organizations/&lt;org&gt;/(models|shared-models)/&lt;model&gt;</code>. The
         * operator mints the pipeline's gateway key for it.
         *
         * @param url the value
         * @return this builder
         */
        public Builder url(String url) {
            this.url = url;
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
         * The {@code DecideStepConfig}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DecideStepConfig build() {
            Utils.checkRequired(questions, "questions");
            Utils.checkRequired(url, "url");
            return new DecideStepConfig(this);
        }
    }

    /**
     * Parse {@code json} as {@code DecideStepConfig}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DecideStepConfig fromJson(String json) {
        return Utils.parse(json, DecideStepConfig.class);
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
