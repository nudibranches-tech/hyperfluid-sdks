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

/**
 * The check a release carries for one Example of its Spec version.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CheckPlan {
    @JsonProperty("example")
    private String example;

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("reason_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UnwrittenReason> reasonCode = JsonField.missing();

    @JsonProperty("state")
    private CheckPlanState state;

    @JsonProperty("steps")
    private List<PlannedStep> steps;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CheckPlan() {}

    private CheckPlan(Builder builder) {
        this.example = builder.example;
        this.reason = builder.reason;
        this.reasonCode = builder.reasonCode;
        this.state = builder.state;
        this.steps = Utils.copyList(builder.steps);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CheckPlan}.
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
        builder.example = example;
        builder.reason = reason;
        builder.reasonCode = reasonCode;
        builder.state = state;
        builder.steps = Utils.mutableList(steps);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code example} property.
     *
     * @return the value, never null
     */
    public String example() {
        return Utils.required(example, "example");
    }

    /**
     * What the model or the Spec said, as it said it (an error, the refused fields).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * The {@code reason_code} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UnwrittenReason> reasonCode() {
        return reasonCode.asOptional();
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public CheckPlanState state() {
        return Utils.required(state, "state");
    }

    /**
     * The steps of a written check, in order; empty otherwise.
     *
     * @return the value, never null
     */
    public List<PlannedStep> steps() {
        return Utils.required(steps, "steps");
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
        CheckPlan that = (CheckPlan) o;
        return Objects.equals(example, that.example)
                && Objects.equals(reason, that.reason)
                && Objects.equals(reasonCode, that.reasonCode)
                && Objects.equals(state, that.state)
                && Objects.equals(steps, that.steps)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(example, reason, reasonCode, state, steps, additionalProperties);
    }

    @Override
    public String toString() {
        return "CheckPlan{"
                + "example="
                + example
                + ", reason="
                + reason
                + ", reasonCode="
                + reasonCode
                + ", state="
                + state
                + ", steps="
                + steps
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CheckPlan}. */
    public static final class Builder {
        private String example;
        private JsonField<String> reason = JsonField.missing();
        private JsonField<UnwrittenReason> reasonCode = JsonField.missing();
        private CheckPlanState state;
        private List<PlannedStep> steps;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code example} property.
         *
         * @param example the value
         * @return this builder
         */
        public Builder example(String example) {
            this.example = example;
            return this;
        }

        /**
         * What the model or the Spec said, as it said it (an error, the refused fields).
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * The {@code reason_code} property.
         *
         * @param reasonCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reasonCode(UnwrittenReason reasonCode) {
            this.reasonCode = JsonField.ofNullable(reasonCode);
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(CheckPlanState state) {
            this.state = state;
            return this;
        }

        /**
         * The steps of a written check, in order; empty otherwise.
         *
         * @param steps the value
         * @return this builder
         */
        public Builder steps(List<PlannedStep> steps) {
            this.steps = Utils.mutableList(steps);
            return this;
        }

        /**
         * Adds an item to {@code steps}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addStepsItem(PlannedStep item) {
            if (this.steps == null) {
                this.steps = new ArrayList<>();
            }
            this.steps.add(item);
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
         * The {@code CheckPlan}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CheckPlan build() {
            Utils.checkRequired(example, "example");
            Utils.checkRequired(state, "state");
            Utils.checkRequired(steps, "steps");
            return new CheckPlan(this);
        }
    }

    /**
     * Parse {@code json} as {@code CheckPlan}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CheckPlan fromJson(String json) {
        return Utils.parse(json, CheckPlan.class);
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
