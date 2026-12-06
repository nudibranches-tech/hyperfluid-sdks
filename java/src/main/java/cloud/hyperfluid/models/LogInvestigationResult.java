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
 * How a turn ends. An invalid terminal call goes back to the model as a tool error and costs a
 * step.
 *
 * <p>One of the variants below, told apart by {@code outcome}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "outcome",
        visible = true,
        defaultImpl = LogInvestigationResult.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = LogInvestigationResult.Found.class, name = "found"),
    @JsonSubTypes.Type(value = LogInvestigationResult.Inconclusive.class, name = "inconclusive")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class LogInvestigationResult {

    private LogInvestigationResult() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code outcome} value
     */
    @JsonProperty("outcome")
    public abstract String outcome();

    /**
     * Whether this is the {@code found} variant.
     *
     * @return whether it is
     */
    public final boolean isFound() {
        return this instanceof Found;
    }

    /**
     * This value as the {@code found} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Found asFound() {
        if (this instanceof Found) {
            return (Found) this;
        }
        throw new IllegalStateException("not the found variant: " + outcome());
    }

    /**
     * Whether this is the {@code inconclusive} variant.
     *
     * @return whether it is
     */
    public final boolean isInconclusive() {
        return this instanceof Inconclusive;
    }

    /**
     * This value as the {@code inconclusive} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Inconclusive asInconclusive() {
        if (this instanceof Inconclusive) {
            return (Inconclusive) this;
        }
        throw new IllegalStateException("not the inconclusive variant: " + outcome());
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
        throw new IllegalStateException("not a known variant: " + outcome());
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
         * Visits the {@code found} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitFound(LogInvestigationResultFoundVariant value);

        /**
         * Visits the {@code inconclusive} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitInconclusive(LogInvestigationResultInconclusiveVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown LogInvestigationResult variant: " + value.outcome());
        }
    }

    /**
     * Parse {@code json} as {@code LogInvestigationResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LogInvestigationResult fromJson(String json) {
        return Utils.parse(json, LogInvestigationResult.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code found} variant. */
    @JsonTypeName("found")
    public static final class Found extends LogInvestigationResult {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "outcome", allowSetters = true)
        private LogInvestigationResultFoundVariant data;

        private Found() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Found(LogInvestigationResultFoundVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Found of(LogInvestigationResultFoundVariant data) {
            return new Found(data);
        }

        @Override
        @JsonProperty("outcome")
        public String outcome() {
            return "found";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public LogInvestigationResultFoundVariant data() {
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
            Found that = (Found) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Found{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitFound(data);
        }
    }

    /** The {@code inconclusive} variant. */
    @JsonTypeName("inconclusive")
    public static final class Inconclusive extends LogInvestigationResult {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "outcome", allowSetters = true)
        private LogInvestigationResultInconclusiveVariant data;

        private Inconclusive() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Inconclusive(LogInvestigationResultInconclusiveVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Inconclusive of(LogInvestigationResultInconclusiveVariant data) {
            return new Inconclusive(data);
        }

        @Override
        @JsonProperty("outcome")
        public String outcome() {
            return "inconclusive";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public LogInvestigationResultInconclusiveVariant data() {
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
            Inconclusive that = (Inconclusive) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Inconclusive{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitInconclusive(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends LogInvestigationResult {
        @JsonProperty("outcome")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("outcome")
        public String outcome() {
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
