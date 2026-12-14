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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CheckResult {
    @JsonProperty("detail")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> detail = JsonField.missing();

    @JsonProperty("example")
    private String example;

    @JsonProperty("outcome")
    private Outcome outcome;

    @JsonProperty("step")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> step = JsonField.missing();

    @JsonProperty("steps")
    private List<CheckStep> steps;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CheckResult() {}

    private CheckResult(Builder builder) {
        this.detail = builder.detail;
        this.example = builder.example;
        this.outcome = builder.outcome;
        this.step = builder.step;
        this.steps = Utils.copyList(builder.steps);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CheckResult}.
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
        builder.detail = detail;
        builder.example = example;
        builder.outcome = outcome;
        builder.step = step;
        builder.steps = Utils.mutableList(steps);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code detail} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> detail() {
        return detail.asOptional();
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
     * The {@code outcome} property.
     *
     * @return the value, never null
     */
    public Outcome outcome() {
        return Utils.required(outcome, "outcome");
    }

    /**
     * The step (from 1) that did not pass.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> step() {
        return step.asOptional();
    }

    /**
     * Every step that ran, in order, with its request and answer; empty on a run recorded before
     * steps were kept, or on a check that could not start.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CheckStep>> steps() {
        return Optional.ofNullable(steps);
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
        CheckResult that = (CheckResult) o;
        return Objects.equals(detail, that.detail)
                && Objects.equals(example, that.example)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(step, that.step)
                && Objects.equals(steps, that.steps)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(detail, example, outcome, step, steps, additionalProperties);
    }

    @Override
    public String toString() {
        return "CheckResult{"
                + "detail="
                + detail
                + ", example="
                + example
                + ", outcome="
                + outcome
                + ", step="
                + step
                + ", steps="
                + steps
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CheckResult}. */
    public static final class Builder {
        private JsonField<String> detail = JsonField.missing();
        private String example;
        private Outcome outcome;
        private JsonField<Integer> step = JsonField.missing();
        private List<CheckStep> steps;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code detail} property.
         *
         * @param detail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder detail(String detail) {
            this.detail = JsonField.ofNullable(detail);
            return this;
        }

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
         * The {@code outcome} property.
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(Outcome outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * The step (from 1) that did not pass.
         *
         * @param step the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder step(Integer step) {
            this.step = JsonField.ofNullable(step);
            return this;
        }

        /**
         * Every step that ran, in order, with its request and answer; empty on a run recorded
         * before steps were kept, or on a check that could not start.
         *
         * @param steps the value
         * @return this builder
         */
        public Builder steps(List<CheckStep> steps) {
            this.steps = Utils.mutableList(steps);
            return this;
        }

        /**
         * Adds an item to {@code steps}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addStepsItem(CheckStep item) {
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
         * The {@code CheckResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CheckResult build() {
            Utils.checkRequired(example, "example");
            Utils.checkRequired(outcome, "outcome");
            return new CheckResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code CheckResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CheckResult fromJson(String json) {
        return Utils.parse(json, CheckResult.class);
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
