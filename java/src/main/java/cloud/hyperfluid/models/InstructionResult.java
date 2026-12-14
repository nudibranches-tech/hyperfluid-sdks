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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InstructionResult {
    @JsonProperty("answer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> answer = JsonField.missing();

    @JsonProperty("change_id")
    private UUID changeId;

    @JsonProperty("choices")
    private List<InstructionChoice> choices;

    @JsonProperty("outcome")
    private InstructionOutcome outcome;

    @JsonProperty("plan")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PlanView> plan = JsonField.missing();

    @JsonProperty("proposal")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ProposalView> proposal = JsonField.missing();

    @JsonProperty("run")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunView> run = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InstructionResult() {}

    private InstructionResult(Builder builder) {
        this.answer = builder.answer;
        this.changeId = builder.changeId;
        this.choices = Utils.copyList(builder.choices);
        this.outcome = builder.outcome;
        this.plan = builder.plan;
        this.proposal = builder.proposal;
        this.run = builder.run;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InstructionResult}.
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
        builder.answer = answer;
        builder.changeId = changeId;
        builder.choices = Utils.mutableList(choices);
        builder.outcome = outcome;
        builder.plan = plan;
        builder.proposal = proposal;
        builder.run = run;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The Builder's answer to a question (<code>answered</code>); its question, when it asks one
     * with <code>choices</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> answer() {
        return answer.asOptional();
    }

    /**
     * The Change the instruction went into: another one when the person chose a new change.
     *
     * @return the value, never null
     */
    public UUID changeId() {
        return Utils.required(changeId, "change_id");
    }

    /**
     * The ways the Builder offers to go, each with what it would need approved: the person picks
     * one (<code>answered</code>). Empty otherwise.
     *
     * @return the value, never null
     */
    public List<InstructionChoice> choices() {
        return Utils.required(choices, "choices");
    }

    /**
     * The {@code outcome} property.
     *
     * @return the value, never null
     */
    public InstructionOutcome outcome() {
        return Utils.required(outcome, "outcome");
    }

    /**
     * The {@code plan} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PlanView> plan() {
        return plan.asOptional();
    }

    /**
     * The {@code proposal} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ProposalView> proposal() {
        return proposal.asOptional();
    }

    /**
     * The {@code run} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RunView> run() {
        return run.asOptional();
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
        InstructionResult that = (InstructionResult) o;
        return Objects.equals(answer, that.answer)
                && Objects.equals(changeId, that.changeId)
                && Objects.equals(choices, that.choices)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(plan, that.plan)
                && Objects.equals(proposal, that.proposal)
                && Objects.equals(run, that.run)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                answer, changeId, choices, outcome, plan, proposal, run, additionalProperties);
    }

    @Override
    public String toString() {
        return "InstructionResult{"
                + "answer="
                + answer
                + ", changeId="
                + changeId
                + ", choices="
                + choices
                + ", outcome="
                + outcome
                + ", plan="
                + plan
                + ", proposal="
                + proposal
                + ", run="
                + run
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InstructionResult}. */
    public static final class Builder {
        private JsonField<String> answer = JsonField.missing();
        private UUID changeId;
        private List<InstructionChoice> choices;
        private InstructionOutcome outcome;
        private JsonField<PlanView> plan = JsonField.missing();
        private JsonField<ProposalView> proposal = JsonField.missing();
        private JsonField<RunView> run = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The Builder's answer to a question (<code>answered</code>); its question, when it asks
         * one with <code>choices</code>.
         *
         * @param answer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder answer(String answer) {
            this.answer = JsonField.ofNullable(answer);
            return this;
        }

        /**
         * The Change the instruction went into: another one when the person chose a new change.
         *
         * @param changeId the value
         * @return this builder
         */
        public Builder changeId(UUID changeId) {
            this.changeId = changeId;
            return this;
        }

        /**
         * The ways the Builder offers to go, each with what it would need approved: the person
         * picks one (<code>answered</code>). Empty otherwise.
         *
         * @param choices the value
         * @return this builder
         */
        public Builder choices(List<InstructionChoice> choices) {
            this.choices = Utils.mutableList(choices);
            return this;
        }

        /**
         * Adds an item to {@code choices}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChoicesItem(InstructionChoice item) {
            if (this.choices == null) {
                this.choices = new ArrayList<>();
            }
            this.choices.add(item);
            return this;
        }

        /**
         * The {@code outcome} property.
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(InstructionOutcome outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * The {@code plan} property.
         *
         * @param plan the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder plan(PlanView plan) {
            this.plan = JsonField.ofNullable(plan);
            return this;
        }

        /**
         * The {@code proposal} property.
         *
         * @param proposal the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder proposal(ProposalView proposal) {
            this.proposal = JsonField.ofNullable(proposal);
            return this;
        }

        /**
         * The {@code run} property.
         *
         * @param run the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder run(RunView run) {
            this.run = JsonField.ofNullable(run);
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
         * The {@code InstructionResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InstructionResult build() {
            Utils.checkRequired(changeId, "change_id");
            Utils.checkRequired(choices, "choices");
            Utils.checkRequired(outcome, "outcome");
            return new InstructionResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code InstructionResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InstructionResult fromJson(String json) {
        return Utils.parse(json, InstructionResult.class);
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
