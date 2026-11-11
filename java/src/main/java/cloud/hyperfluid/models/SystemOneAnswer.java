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
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * One of the variants below, told apart by {@code type}. A value this version of the SDK does not
 * know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = SystemOneAnswer.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = SystemOneAnswer.Choice.class, name = "choice"),
    @JsonSubTypes.Type(value = SystemOneAnswer.Noul.class, name = "noul"),
    @JsonSubTypes.Type(value = SystemOneAnswer.Score.class, name = "score")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class SystemOneAnswer {

    private SystemOneAnswer() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code choice} variant.
     *
     * @return whether it is
     */
    public final boolean isChoice() {
        return this instanceof Choice;
    }

    /**
     * This value as the {@code choice} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Choice asChoice() {
        if (this instanceof Choice) {
            return (Choice) this;
        }
        throw new IllegalStateException("not the choice variant: " + type());
    }

    /**
     * Whether this is the {@code noul} variant.
     *
     * @return whether it is
     */
    public final boolean isNoul() {
        return this instanceof Noul;
    }

    /**
     * This value as the {@code noul} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Noul asNoul() {
        if (this instanceof Noul) {
            return (Noul) this;
        }
        throw new IllegalStateException("not the noul variant: " + type());
    }

    /**
     * Whether this is the {@code score} variant.
     *
     * @return whether it is
     */
    public final boolean isScore() {
        return this instanceof Score;
    }

    /**
     * This value as the {@code score} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Score asScore() {
        if (this instanceof Score) {
            return (Score) this;
        }
        throw new IllegalStateException("not the score variant: " + type());
    }

    /**
     * Whether this is a variant this version of the SDK does not know.
     *
     * @return whether it is
     */
    public final boolean isUnrecognized() {
        return this instanceof Unrecognized;
    }

    /**
     * This value as a variant this version of the SDK does not know.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unrecognized asUnrecognized() {
        if (this instanceof Unrecognized) {
            return (Unrecognized) this;
        }
        throw new IllegalStateException("not a known variant: " + type());
    }

    /**
     * Calls the method of {@code visitor} for this variant.
     *
     * @param <R> the result type
     * @param visitor the visitor
     * @return the result of the visitor
     */
    public abstract <R> R accept(Visitor<R> visitor);

    /**
     * A function of each variant, called by {@link #accept}.
     *
     * @param <R> the result type
     */
    public interface Visitor<R> {
        /**
         * Visits the {@code choice} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitChoice(SystemOneAnswerChoiceVariant value);

        /**
         * Visits the {@code noul} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitNoul(SystemOneAnswerNoulVariant value);

        /**
         * Visits the {@code score} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitScore(SystemOneAnswerScoreVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown SystemOneAnswer variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code SystemOneAnswer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SystemOneAnswer fromJson(String json) {
        return Utils.parse(json, SystemOneAnswer.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code choice} variant. */
    @JsonTypeName("choice")
    public static final class Choice extends SystemOneAnswer {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SystemOneAnswerChoiceVariant data;

        private Choice() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Choice(SystemOneAnswerChoiceVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Choice of(SystemOneAnswerChoiceVariant data) {
            return new Choice(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "choice";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SystemOneAnswerChoiceVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Choice that = (Choice) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Choice{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitChoice(data);
        }
    }

    /** The {@code noul} variant. */
    @JsonTypeName("noul")
    public static final class Noul extends SystemOneAnswer {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SystemOneAnswerNoulVariant data;

        private Noul() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Noul(SystemOneAnswerNoulVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Noul of(SystemOneAnswerNoulVariant data) {
            return new Noul(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "noul";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SystemOneAnswerNoulVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Noul that = (Noul) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Noul{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitNoul(data);
        }
    }

    /** The {@code score} variant. */
    @JsonTypeName("score")
    public static final class Score extends SystemOneAnswer {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SystemOneAnswerScoreVariant data;

        private Score() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Score(SystemOneAnswerScoreVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Score of(SystemOneAnswerScoreVariant data) {
            return new Score(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "score";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SystemOneAnswerScoreVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Score that = (Score) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Score{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitScore(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends SystemOneAnswer {
        @JsonProperty("type")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("type")
        public String type() {
            return discriminator;
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(this);
        }

        /**
         * Every other property of the variant.
         *
         * @return the properties by name, unmodifiable
         */
        @JsonAnyGetter
        public Map<String, JsonNode> properties() {
            return Collections.unmodifiableMap(properties);
        }

        @JsonAnySetter
        private void putProperty(String name, JsonNode value) {
            properties.put(name, value);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unrecognized that = (Unrecognized) o;
            return Objects.equals(discriminator, that.discriminator)
                    && Objects.equals(properties, that.properties);
        }

        @Override
        public int hashCode() {
            return Objects.hash(discriminator, properties);
        }

        @Override
        public String toString() {
            return "Unrecognized{"
                    + "discriminator="
                    + discriminator
                    + ", properties="
                    + properties
                    + "}";
        }
    }
}
