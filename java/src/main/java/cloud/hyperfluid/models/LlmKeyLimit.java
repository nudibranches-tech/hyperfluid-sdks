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
 * One limit of an API key, and the value asked for.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = LlmKeyLimit.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = LlmKeyLimit.Budget.class, name = "budget"),
    @JsonSubTypes.Type(value = LlmKeyLimit.Rate.class, name = "rate")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class LlmKeyLimit {

    private LlmKeyLimit() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code budget} variant.
     *
     * @return whether it is
     */
    public final boolean isBudget() {
        return this instanceof Budget;
    }

    /**
     * This value as the {@code budget} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Budget asBudget() {
        if (this instanceof Budget) {
            return (Budget) this;
        }
        throw new IllegalStateException("not the budget variant: " + type());
    }

    /**
     * Whether this is the {@code rate} variant.
     *
     * @return whether it is
     */
    public final boolean isRate() {
        return this instanceof Rate;
    }

    /**
     * This value as the {@code rate} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Rate asRate() {
        if (this instanceof Rate) {
            return (Rate) this;
        }
        throw new IllegalStateException("not the rate variant: " + type());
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
         * Visits the {@code budget} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitBudget(LlmKeyLimitBudgetVariant value);

        /**
         * Visits the {@code rate} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRate(LlmKeyLimitRateVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown LlmKeyLimit variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code LlmKeyLimit}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LlmKeyLimit fromJson(String json) {
        return Utils.parse(json, LlmKeyLimit.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code budget} variant. */
    @JsonTypeName("budget")
    public static final class Budget extends LlmKeyLimit {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private LlmKeyLimitBudgetVariant data;

        private Budget() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Budget(LlmKeyLimitBudgetVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Budget of(LlmKeyLimitBudgetVariant data) {
            return new Budget(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "budget";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public LlmKeyLimitBudgetVariant data() {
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
            Budget that = (Budget) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Budget{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitBudget(data);
        }
    }

    /** The {@code rate} variant. */
    @JsonTypeName("rate")
    public static final class Rate extends LlmKeyLimit {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private LlmKeyLimitRateVariant data;

        private Rate() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Rate(LlmKeyLimitRateVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Rate of(LlmKeyLimitRateVariant data) {
            return new Rate(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "rate";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public LlmKeyLimitRateVariant data() {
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
            Rate that = (Rate) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Rate{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRate(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends LlmKeyLimit {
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
