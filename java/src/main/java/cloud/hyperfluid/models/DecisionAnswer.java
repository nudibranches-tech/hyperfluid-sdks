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
public final class DecisionAnswer {
    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> id = JsonField.missing();

    @JsonProperty("index")
    private Integer index;

    @JsonProperty("label")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> label = JsonField.missing();

    @JsonProperty("options")
    private List<OptionProbability> options;

    @JsonProperty("score")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> score = JsonField.missing();

    @JsonProperty("type")
    private QuestionKind type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DecisionAnswer() {}

    private DecisionAnswer(Builder builder) {
        this.id = builder.id;
        this.index = builder.index;
        this.label = builder.label;
        this.options = Utils.copyList(builder.options);
        this.score = builder.score;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DecisionAnswer}.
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
        builder.index = index;
        builder.label = label;
        builder.options = Utils.mutableList(options);
        builder.score = score;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> id() {
        return id.asOptional();
    }

    /**
     * The {@code index} property.
     *
     * @return the value, never null
     */
    public Integer index() {
        return Utils.required(index, "index");
    }

    /**
     * Top option for <code>choice</code>/<code>noul</code>; absent for <code>score</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> label() {
        return label.asOptional();
    }

    /**
     * Sums to 1 (±1e-9). <code>choice</code>: request order. <code>noul</code>/<code>score</code>:
     * [yes, no].
     *
     * @return the value, never null
     */
    public List<OptionProbability> options() {
        return Utils.required(options, "options");
    }

    /**
     * <code>score</code> only: P(yes) in [0,1].
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> score() {
        return score.asOptional();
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
        DecisionAnswer that = (DecisionAnswer) o;
        return Objects.equals(id, that.id)
                && Objects.equals(index, that.index)
                && Objects.equals(label, that.label)
                && Objects.equals(options, that.options)
                && Objects.equals(score, that.score)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, index, label, options, score, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "DecisionAnswer{"
                + "id="
                + id
                + ", index="
                + index
                + ", label="
                + label
                + ", options="
                + options
                + ", score="
                + score
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DecisionAnswer}. */
    public static final class Builder {
        private JsonField<String> id = JsonField.missing();
        private Integer index;
        private JsonField<String> label = JsonField.missing();
        private List<OptionProbability> options;
        private JsonField<Double> score = JsonField.missing();
        private QuestionKind type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code id} property.
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(String id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * The {@code index} property.
         *
         * @param index the value
         * @return this builder
         */
        public Builder index(Integer index) {
            this.index = index;
            return this;
        }

        /**
         * Top option for <code>choice</code>/<code>noul</code>; absent for <code>score</code>.
         *
         * @param label the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder label(String label) {
            this.label = JsonField.ofNullable(label);
            return this;
        }

        /**
         * Sums to 1 (±1e-9). <code>choice</code>: request order. <code>noul</code>/<code>score
         * </code>: [yes, no].
         *
         * @param options the value
         * @return this builder
         */
        public Builder options(List<OptionProbability> options) {
            this.options = Utils.mutableList(options);
            return this;
        }

        /**
         * Adds an item to {@code options}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOptionsItem(OptionProbability item) {
            if (this.options == null) {
                this.options = new ArrayList<>();
            }
            this.options.add(item);
            return this;
        }

        /**
         * <code>score</code> only: P(yes) in [0,1].
         *
         * @param score the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder score(Double score) {
            this.score = JsonField.ofNullable(score);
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
         * The {@code DecisionAnswer}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DecisionAnswer build() {
            Utils.checkRequired(index, "index");
            Utils.checkRequired(options, "options");
            Utils.checkRequired(type, "type");
            return new DecisionAnswer(this);
        }
    }

    /**
     * Parse {@code json} as {@code DecisionAnswer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DecisionAnswer fromJson(String json) {
        return Utils.parse(json, DecisionAnswer.class);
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
