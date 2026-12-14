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
 * "Is the barcode scanner supported?", asked in the workshop.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DraftQuestionRequest {
    @JsonProperty("current")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DraftSpec> current = JsonField.missing();

    @JsonProperty("question")
    private String question;

    @JsonProperty("sentence")
    private String sentence;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DraftQuestionRequest() {}

    private DraftQuestionRequest(Builder builder) {
        this.current = builder.current;
        this.question = builder.question;
        this.sentence = builder.sentence;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DraftQuestionRequest}.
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
        builder.current = current;
        builder.question = question;
        builder.sentence = sentence;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code current} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DraftSpec> current() {
        return current.asOptional();
    }

    /**
     * Their question (at most 1000 characters).
     *
     * @return the value, never null
     */
    public String question() {
        return Utils.required(question, "question");
    }

    /**
     * What the person needs, in their words (at most 4000 characters).
     *
     * @return the value, never null
     */
    public String sentence() {
        return Utils.required(sentence, "sentence");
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
        DraftQuestionRequest that = (DraftQuestionRequest) o;
        return Objects.equals(current, that.current)
                && Objects.equals(question, that.question)
                && Objects.equals(sentence, that.sentence)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(current, question, sentence, additionalProperties);
    }

    @Override
    public String toString() {
        return "DraftQuestionRequest{"
                + "current="
                + current
                + ", question="
                + question
                + ", sentence="
                + sentence
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DraftQuestionRequest}. */
    public static final class Builder {
        private JsonField<DraftSpec> current = JsonField.missing();
        private String question;
        private String sentence;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code current} property.
         *
         * @param current the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder current(DraftSpec current) {
            this.current = JsonField.ofNullable(current);
            return this;
        }

        /**
         * Their question (at most 1000 characters).
         *
         * @param question the value
         * @return this builder
         */
        public Builder question(String question) {
            this.question = question;
            return this;
        }

        /**
         * What the person needs, in their words (at most 4000 characters).
         *
         * @param sentence the value
         * @return this builder
         */
        public Builder sentence(String sentence) {
            this.sentence = sentence;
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
         * The {@code DraftQuestionRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DraftQuestionRequest build() {
            Utils.checkRequired(question, "question");
            Utils.checkRequired(sentence, "sentence");
            return new DraftQuestionRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code DraftQuestionRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DraftQuestionRequest fromJson(String json) {
        return Utils.parse(json, DraftQuestionRequest.class);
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
