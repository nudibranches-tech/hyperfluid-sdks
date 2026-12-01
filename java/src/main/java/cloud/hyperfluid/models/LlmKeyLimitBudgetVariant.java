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
 * A spend budget of the key over one window.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LlmKeyLimitBudgetVariant {
    @JsonProperty("credits")
    private Long credits;

    @JsonProperty("type")
    private String type = "budget";

    @JsonProperty("window")
    private SpendWindow window;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LlmKeyLimitBudgetVariant() {}

    private LlmKeyLimitBudgetVariant(Builder builder) {
        this.credits = builder.credits;
        this.type = builder.type;
        this.window = builder.window;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LlmKeyLimitBudgetVariant}.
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
        builder.credits = credits;
        builder.type = type;
        builder.window = window;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whole credits, as the budget is typed in the console.
     *
     * @return the value, never null
     */
    public Long credits() {
        return Utils.required(credits, "credits");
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
     * The {@code window} property.
     *
     * @return the value, never null
     */
    public SpendWindow window() {
        return Utils.required(window, "window");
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
        LlmKeyLimitBudgetVariant that = (LlmKeyLimitBudgetVariant) o;
        return Objects.equals(credits, that.credits)
                && Objects.equals(type, that.type)
                && Objects.equals(window, that.window)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(credits, type, window, additionalProperties);
    }

    @Override
    public String toString() {
        return "LlmKeyLimitBudgetVariant{"
                + "credits="
                + credits
                + ", type="
                + type
                + ", window="
                + window
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LlmKeyLimitBudgetVariant}. */
    public static final class Builder {
        private Long credits;
        private String type = "budget";
        private SpendWindow window;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whole credits, as the budget is typed in the console.
         *
         * @param credits the value
         * @return this builder
         */
        public Builder credits(Long credits) {
            this.credits = credits;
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
         * The {@code window} property.
         *
         * @param window the value
         * @return this builder
         */
        public Builder window(SpendWindow window) {
            this.window = window;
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
         * The {@code LlmKeyLimitBudgetVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LlmKeyLimitBudgetVariant build() {
            Utils.checkRequired(credits, "credits");
            Utils.checkRequired(type, "type");
            Utils.checkRequired(window, "window");
            return new LlmKeyLimitBudgetVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code LlmKeyLimitBudgetVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LlmKeyLimitBudgetVariant fromJson(String json) {
        return Utils.parse(json, LlmKeyLimitBudgetVariant.class);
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
