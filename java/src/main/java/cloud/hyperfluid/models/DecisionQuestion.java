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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DecisionQuestion {
    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> id = JsonField.missing();

    @JsonProperty("options")
    private List<String> options;

    @JsonProperty("question")
    private String question;

    @JsonProperty("type")
    private QuestionKind type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DecisionQuestion() {}

    private DecisionQuestion(Builder builder) {
        this.id = builder.id;
        this.options = Utils.copyList(builder.options);
        this.question = builder.question;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DecisionQuestion}.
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
        builder.id = id;
        builder.options = Utils.mutableList(options);
        builder.question = question;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Optional caller id, echoed back. Unique within a request, 1..=64 chars.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> id() {
        return id.asOptional();
    }

    /**
     * <code>choice</code> only (2..=26, unique, 1..=128 chars each). Must be empty for <code>noul
     * </code>/<code>score</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> options() {
        return Optional.ofNullable(options);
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
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public QuestionKind type() {
        return Utils.required(type, "type");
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
        DecisionQuestion that = (DecisionQuestion) o;
        return Objects.equals(id, that.id)
                && Objects.equals(options, that.options)
                && Objects.equals(question, that.question)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, options, question, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "DecisionQuestion{"
                + "id="
                + id
                + ", options="
                + options
                + ", question="
                + question
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DecisionQuestion}. */
    public static final class Builder {
        private JsonField<String> id = JsonField.missing();
        private List<String> options;
        private String question;
        private QuestionKind type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Optional caller id, echoed back. Unique within a request, 1..=64 chars.
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(String id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * <code>choice</code> only (2..=26, unique, 1..=128 chars each). Must be empty for <code>
         * noul</code>/<code>score</code>.
         *
         * @param options the value
         * @return this builder
         */
        public Builder options(List<String> options) {
            this.options = Utils.mutableList(options);
            return this;
        }

        /**
         * Adds an item to {@code options}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOptionsItem(String item) {
            if (this.options == null) {
                this.options = new ArrayList<>();
            }
            this.options.add(item);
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
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(QuestionKind type) {
            this.type = type;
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
         * The {@code DecisionQuestion}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DecisionQuestion build() {
            Utils.checkRequired(question, "question");
            Utils.checkRequired(type, "type");
            return new DecisionQuestion(this);
        }
    }

    /**
     * Parse {@code json} as {@code DecisionQuestion}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DecisionQuestion fromJson(String json) {
        return Utils.parse(json, DecisionQuestion.class);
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
