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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The monthly ceiling of the app's model keys, in Production, is above this many credits.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class YggRuleConditionOverBudgetVariant {
    @JsonProperty("monthly_credits")
    private Long monthlyCredits;

    @JsonProperty("type")
    private String type = "over_budget";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private YggRuleConditionOverBudgetVariant() {}

    private YggRuleConditionOverBudgetVariant(Builder builder) {
        this.monthlyCredits = builder.monthlyCredits;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code YggRuleConditionOverBudgetVariant}.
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
        builder.monthlyCredits = monthlyCredits;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code monthly_credits} property.
     *
     * @return the value, never null
     */
    public Long monthlyCredits() {
        return Utils.required(monthlyCredits, "monthly_credits");
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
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
        YggRuleConditionOverBudgetVariant that = (YggRuleConditionOverBudgetVariant) o;
        return Objects.equals(monthlyCredits, that.monthlyCredits)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(monthlyCredits, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "YggRuleConditionOverBudgetVariant{"
                + "monthlyCredits="
                + monthlyCredits
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link YggRuleConditionOverBudgetVariant}. */
    public static final class Builder {
        private Long monthlyCredits;
        private String type = "over_budget";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code monthly_credits} property.
         *
         * @param monthlyCredits the value
         * @return this builder
         */
        public Builder monthlyCredits(Long monthlyCredits) {
            this.monthlyCredits = monthlyCredits;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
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
         * The {@code YggRuleConditionOverBudgetVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public YggRuleConditionOverBudgetVariant build() {
            Utils.checkRequired(monthlyCredits, "monthly_credits");
            Utils.checkRequired(type, "type");
            return new YggRuleConditionOverBudgetVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code YggRuleConditionOverBudgetVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static YggRuleConditionOverBudgetVariant fromJson(String json) {
        return Utils.parse(json, YggRuleConditionOverBudgetVariant.class);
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
