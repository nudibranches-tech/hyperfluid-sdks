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
 * What a place's model key is: its purpose, its model, its budget (in credits) and what it spent
 * this month when the gateway says it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlaceModelView {
    @JsonProperty("budget_credits")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> budgetCredits = JsonField.missing();

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("purpose")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> purpose = JsonField.missing();

    @JsonProperty("spent_credits")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Double> spentCredits = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlaceModelView() {}

    private PlaceModelView(Builder builder) {
        this.budgetCredits = builder.budgetCredits;
        this.model = builder.model;
        this.purpose = builder.purpose;
        this.spentCredits = builder.spentCredits;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlaceModelView}.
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
        builder.budgetCredits = budgetCredits;
        builder.model = model;
        builder.purpose = purpose;
        builder.spentCredits = spentCredits;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The monthly ceiling, in platform credits (1 credit = 1 USD of upstream cost).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> budgetCredits() {
        return budgetCredits.asOptional();
    }

    /**
     * The {@code model} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * The {@code purpose} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> purpose() {
        return purpose.asOptional();
    }

    /**
     * Spent this month, in credits, as the gateway last said; absent when unread.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Double> spentCredits() {
        return spentCredits.asOptional();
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
        PlaceModelView that = (PlaceModelView) o;
        return Objects.equals(budgetCredits, that.budgetCredits)
                && Objects.equals(model, that.model)
                && Objects.equals(purpose, that.purpose)
                && Objects.equals(spentCredits, that.spentCredits)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(budgetCredits, model, purpose, spentCredits, additionalProperties);
    }

    @Override
    public String toString() {
        return "PlaceModelView{"
                + "budgetCredits="
                + budgetCredits
                + ", model="
                + model
                + ", purpose="
                + purpose
                + ", spentCredits="
                + spentCredits
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PlaceModelView}. */
    public static final class Builder {
        private JsonField<Double> budgetCredits = JsonField.missing();
        private JsonField<String> model = JsonField.missing();
        private JsonField<String> purpose = JsonField.missing();
        private JsonField<Double> spentCredits = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The monthly ceiling, in platform credits (1 credit = 1 USD of upstream cost).
         *
         * @param budgetCredits the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder budgetCredits(Double budgetCredits) {
            this.budgetCredits = JsonField.ofNullable(budgetCredits);
            return this;
        }

        /**
         * The {@code model} property.
         *
         * @param model the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder model(String model) {
            this.model = JsonField.ofNullable(model);
            return this;
        }

        /**
         * The {@code purpose} property.
         *
         * @param purpose the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder purpose(String purpose) {
            this.purpose = JsonField.ofNullable(purpose);
            return this;
        }

        /**
         * Spent this month, in credits, as the gateway last said; absent when unread.
         *
         * @param spentCredits the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder spentCredits(Double spentCredits) {
            this.spentCredits = JsonField.ofNullable(spentCredits);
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
         * The {@code PlaceModelView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlaceModelView build() {
            return new PlaceModelView(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlaceModelView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PlaceModelView fromJson(String json) {
        return Utils.parse(json, PlaceModelView.class);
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
