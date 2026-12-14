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
 * An answer to a question the Assistant asked, or (without <code>question</code>) something the
 * person added.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DraftAnswer {
    @JsonProperty("answer")
    private String answer;

    @JsonProperty("question")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> question = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DraftAnswer() {}

    private DraftAnswer(Builder builder) {
        this.answer = builder.answer;
        this.question = builder.question;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DraftAnswer}.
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
        builder.answer = answer;
        builder.question = question;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code answer} property.
     *
     * @return the value, never null
     */
    public String answer() {
        return Utils.required(answer, "answer");
    }

    /**
     * The question as it was asked; absent for something the person added on their own.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> question() {
        return question.asOptional();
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
        DraftAnswer that = (DraftAnswer) o;
        return Objects.equals(answer, that.answer)
                && Objects.equals(question, that.question)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(answer, question, additionalProperties);
    }

    @Override
    public String toString() {
        return "DraftAnswer{"
                + "answer="
                + answer
                + ", question="
                + question
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DraftAnswer}. */
    public static final class Builder {
        private String answer;
        private JsonField<String> question = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code answer} property.
         *
         * @param answer the value
         * @return this builder
         */
        public Builder answer(String answer) {
            this.answer = answer;
            return this;
        }

        /**
         * The question as it was asked; absent for something the person added on their own.
         *
         * @param question the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder question(String question) {
            this.question = JsonField.ofNullable(question);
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
         * The {@code DraftAnswer}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DraftAnswer build() {
            Utils.checkRequired(answer, "answer");
            return new DraftAnswer(this);
        }
    }

    /**
     * Parse {@code json} as {@code DraftAnswer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DraftAnswer fromJson(String json) {
        return Utils.parse(json, DraftAnswer.class);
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
