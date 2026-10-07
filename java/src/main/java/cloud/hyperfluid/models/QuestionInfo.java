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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * One question inside a pending question request.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class QuestionInfo {
    @JsonProperty("custom")
    private Boolean custom;

    @JsonProperty("header")
    private String header;

    @JsonProperty("multiple")
    private Boolean multiple;

    @JsonProperty("options")
    private List<QuestionOption> options;

    @JsonProperty("question")
    private String question;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private QuestionInfo() {}

    private QuestionInfo(Builder builder) {
        this.custom = builder.custom;
        this.header = builder.header;
        this.multiple = builder.multiple;
        this.options = Utils.copyList(builder.options);
        this.question = builder.question;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code QuestionInfo}.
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
        builder.custom = custom;
        builder.header = header;
        builder.multiple = multiple;
        builder.options = Utils.mutableList(options);
        builder.question = question;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * True when a free-text custom answer is allowed (opencode defaults to allowing it when the
     * field is absent).
     *
     * @return the value, never null
     */
    public Boolean custom() {
        return Utils.required(custom, "custom");
    }

    /**
     * Very short label (chip/tag) for the question.
     *
     * @return the value, never null
     */
    public String header() {
        return Utils.required(header, "header");
    }

    /**
     * True when several options may be selected.
     *
     * @return the value, never null
     */
    public Boolean multiple() {
        return Utils.required(multiple, "multiple");
    }

    /**
     * The available choices.
     *
     * @return the value, never null
     */
    public List<QuestionOption> options() {
        return Utils.required(options, "options");
    }

    /**
     * The complete question to ask the user.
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
        QuestionInfo that = (QuestionInfo) o;
        return Objects.equals(custom, that.custom)
                && Objects.equals(header, that.header)
                && Objects.equals(multiple, that.multiple)
                && Objects.equals(options, that.options)
                && Objects.equals(question, that.question)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(custom, header, multiple, options, question, additionalProperties);
    }

    @Override
    public String toString() {
        return "QuestionInfo{"
                + "custom="
                + custom
                + ", header="
                + header
                + ", multiple="
                + multiple
                + ", options="
                + options
                + ", question="
                + question
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link QuestionInfo}. */
    public static final class Builder {
        private Boolean custom;
        private String header;
        private Boolean multiple;
        private List<QuestionOption> options;
        private String question;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * True when a free-text custom answer is allowed (opencode defaults to allowing it when the
         * field is absent).
         *
         * @param custom the value
         * @return this builder
         */
        public Builder custom(Boolean custom) {
            this.custom = custom;
            return this;
        }

        /**
         * Very short label (chip/tag) for the question.
         *
         * @param header the value
         * @return this builder
         */
        public Builder header(String header) {
            this.header = header;
            return this;
        }

        /**
         * True when several options may be selected.
         *
         * @param multiple the value
         * @return this builder
         */
        public Builder multiple(Boolean multiple) {
            this.multiple = multiple;
            return this;
        }

        /**
         * The available choices.
         *
         * @param options the value
         * @return this builder
         */
        public Builder options(List<QuestionOption> options) {
            this.options = Utils.mutableList(options);
            return this;
        }

        /**
         * Adds an item to {@code options}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOptionsItem(QuestionOption item) {
            if (this.options == null) {
                this.options = new ArrayList<>();
            }
            this.options.add(item);
            return this;
        }

        /**
         * The complete question to ask the user.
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
         * The {@code QuestionInfo}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public QuestionInfo build() {
            Utils.checkRequired(custom, "custom");
            Utils.checkRequired(header, "header");
            Utils.checkRequired(multiple, "multiple");
            Utils.checkRequired(options, "options");
            Utils.checkRequired(question, "question");
            return new QuestionInfo(this);
        }
    }

    /**
     * Parse {@code json} as {@code QuestionInfo}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static QuestionInfo fromJson(String json) {
        return Utils.parse(json, QuestionInfo.class);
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
