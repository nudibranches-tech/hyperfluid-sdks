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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class HarborBudgetsResponse {
    @JsonProperty("budgets")
    private List<HarborBudgetResponse> budgets;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private HarborBudgetsResponse() {}

    private HarborBudgetsResponse(Builder builder) {
        this.budgets = Utils.copyList(builder.budgets);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code HarborBudgetsResponse}.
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
        builder.budgets = Utils.mutableList(budgets);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code budgets} property.
     *
     * @return the value, never null
     */
    public List<HarborBudgetResponse> budgets() {
        return Utils.required(budgets, "budgets");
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
        HarborBudgetsResponse that = (HarborBudgetsResponse) o;
        return Objects.equals(budgets, that.budgets)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(budgets, additionalProperties);
    }

    @Override
    public String toString() {
        return "HarborBudgetsResponse{"
                + "budgets="
                + budgets
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link HarborBudgetsResponse}. */
    public static final class Builder {
        private List<HarborBudgetResponse> budgets;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code budgets} property.
         *
         * @param budgets the value
         * @return this builder
         */
        public Builder budgets(List<HarborBudgetResponse> budgets) {
            this.budgets = Utils.mutableList(budgets);
            return this;
        }

        /**
         * Adds an item to {@code budgets}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBudgetsItem(HarborBudgetResponse item) {
            if (this.budgets == null) {
                this.budgets = new ArrayList<>();
            }
            this.budgets.add(item);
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
         * The {@code HarborBudgetsResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public HarborBudgetsResponse build() {
            Utils.checkRequired(budgets, "budgets");
            return new HarborBudgetsResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code HarborBudgetsResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static HarborBudgetsResponse fromJson(String json) {
        return Utils.parse(json, HarborBudgetsResponse.class);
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
