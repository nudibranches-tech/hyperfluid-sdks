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
 * Consumption grouped by model, for the credits panel.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreditSpendByModel {
    @JsonProperty("calls")
    private Long calls;

    @JsonProperty("model_id")
    private String modelId;

    @JsonProperty("spent_micro_credits")
    private Long spentMicroCredits;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreditSpendByModel() {}

    private CreditSpendByModel(Builder builder) {
        this.calls = builder.calls;
        this.modelId = builder.modelId;
        this.spentMicroCredits = builder.spentMicroCredits;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreditSpendByModel}.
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
        builder.calls = calls;
        builder.modelId = modelId;
        builder.spentMicroCredits = spentMicroCredits;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code calls} property.
     *
     * @return the value, never null
     */
    public Long calls() {
        return Utils.required(calls, "calls");
    }

    /**
     * The {@code model_id} property.
     *
     * @return the value, never null
     */
    public String modelId() {
        return Utils.required(modelId, "model_id");
    }

    /**
     * The {@code spent_micro_credits} property.
     *
     * @return the value, never null
     */
    public Long spentMicroCredits() {
        return Utils.required(spentMicroCredits, "spent_micro_credits");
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
        CreditSpendByModel that = (CreditSpendByModel) o;
        return Objects.equals(calls, that.calls)
                && Objects.equals(modelId, that.modelId)
                && Objects.equals(spentMicroCredits, that.spentMicroCredits)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(calls, modelId, spentMicroCredits, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreditSpendByModel{"
                + "calls="
                + calls
                + ", modelId="
                + modelId
                + ", spentMicroCredits="
                + spentMicroCredits
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreditSpendByModel}. */
    public static final class Builder {
        private Long calls;
        private String modelId;
        private Long spentMicroCredits;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code calls} property.
         *
         * @param calls the value
         * @return this builder
         */
        public Builder calls(Long calls) {
            this.calls = calls;
            return this;
        }

        /**
         * The {@code model_id} property.
         *
         * @param modelId the value
         * @return this builder
         */
        public Builder modelId(String modelId) {
            this.modelId = modelId;
            return this;
        }

        /**
         * The {@code spent_micro_credits} property.
         *
         * @param spentMicroCredits the value
         * @return this builder
         */
        public Builder spentMicroCredits(Long spentMicroCredits) {
            this.spentMicroCredits = spentMicroCredits;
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
         * The {@code CreditSpendByModel}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreditSpendByModel build() {
            Utils.checkRequired(calls, "calls");
            Utils.checkRequired(modelId, "model_id");
            Utils.checkRequired(spentMicroCredits, "spent_micro_credits");
            return new CreditSpendByModel(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreditSpendByModel}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreditSpendByModel fromJson(String json) {
        return Utils.parse(json, CreditSpendByModel.class);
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
