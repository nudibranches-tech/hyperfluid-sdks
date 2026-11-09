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
 * When a columns-mode scan raises the table's sensitivity. <code>PartialEq</code> only, like the
 * <code>f64</code> it holds; the executor's step arguments write their <code>Eq</code> by hand,
 * which holds because [<code>validate_decide_questions</code>] refuses a non-finite threshold.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DecideSensitivity {
    @JsonProperty("level")
    private String level;

    @JsonProperty("min_probability")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> minProbability = JsonField.missing();

    @JsonProperty("question")
    private String question;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DecideSensitivity() {}

    private DecideSensitivity(Builder builder) {
        this.level = builder.level;
        this.minProbability = builder.minProbability;
        this.question = builder.question;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DecideSensitivity}.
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
        builder.level = level;
        builder.minProbability = minProbability;
        builder.question = question;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>public</code>, <code>internal</code>, <code>confidential</code> or <code>restricted
     * </code>.
     *
     * @return the value, never null
     */
    public String level() {
        return Utils.required(level, "level");
    }

    /**
     * Absent means 0.5.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> minProbability() {
        return minProbability.asOptional();
    }

    /**
     * Id of a <code>noul</code> question; a column passes when its <code>yes</code> probability
     * reaches <code>min_probability</code>.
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
        DecideSensitivity that = (DecideSensitivity) o;
        return Objects.equals(level, that.level)
                && Objects.equals(minProbability, that.minProbability)
                && Objects.equals(question, that.question)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(level, minProbability, question, additionalProperties);
    }

    @Override
    public String toString() {
        return "DecideSensitivity{"
                + "level="
                + level
                + ", minProbability="
                + minProbability
                + ", question="
                + question
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DecideSensitivity}. */
    public static final class Builder {
        private String level;
        private JsonField<Double> minProbability = JsonField.missing();
        private String question;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>public</code>, <code>internal</code>, <code>confidential</code> or <code>restricted
         * </code>.
         *
         * @param level the value
         * @return this builder
         */
        public Builder level(String level) {
            this.level = level;
            return this;
        }

        /**
         * Absent means 0.5.
         *
         * @param minProbability the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder minProbability(Double minProbability) {
            this.minProbability = JsonField.ofNullable(minProbability);
            return this;
        }

        /**
         * Id of a <code>noul</code> question; a column passes when its <code>yes</code> probability
         * reaches <code>min_probability</code>.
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
         * The {@code DecideSensitivity}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DecideSensitivity build() {
            Utils.checkRequired(level, "level");
            Utils.checkRequired(question, "question");
            return new DecideSensitivity(this);
        }
    }

    /**
     * Parse {@code json} as {@code DecideSensitivity}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DecideSensitivity fromJson(String json) {
        return Utils.parse(json, DecideSensitivity.class);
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
