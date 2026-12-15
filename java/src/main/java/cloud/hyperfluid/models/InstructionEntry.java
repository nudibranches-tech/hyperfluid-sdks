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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * One instruction to the Builder and what came of it, the oldest first.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InstructionEntry {
    @JsonProperty("answer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> answer = JsonField.missing();

    @JsonProperty("at")
    private OffsetDateTime at;

    @JsonProperty("by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> by = JsonField.missing();

    @JsonProperty("choices")
    private List<InstructionChoice> choices;

    @JsonProperty("chosen")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> chosen = JsonField.missing();

    @JsonProperty("dropped")
    private Integer dropped;

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<InstructionRefusal> error = JsonField.missing();

    @JsonProperty("from_run")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> fromRun = JsonField.missing();

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> id = JsonField.missing();

    @JsonProperty("kept")
    private List<String> kept;

    @JsonProperty("moved_to")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> movedTo = JsonField.missing();

    @JsonProperty("pending")
    private Boolean pending;

    @JsonProperty("proposal_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ProposalKind> proposalKind = JsonField.missing();

    @JsonProperty("proposed")
    private List<ProposedItemRef> proposed;

    @JsonProperty("run")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<InstructionRun> run = JsonField.missing();

    @JsonProperty("state")
    private InstructionState state;

    @JsonProperty("target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<InstructTarget> target = JsonField.missing();

    @JsonProperty("text")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> text = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InstructionEntry() {}

    private InstructionEntry(Builder builder) {
        this.answer = builder.answer;
        this.at = builder.at;
        this.by = builder.by;
        this.choices = Utils.copyList(builder.choices);
        this.chosen = builder.chosen;
        this.dropped = builder.dropped;
        this.error = builder.error;
        this.fromRun = builder.fromRun;
        this.id = builder.id;
        this.kept = Utils.copyList(builder.kept);
        this.movedTo = builder.movedTo;
        this.pending = builder.pending;
        this.proposalKind = builder.proposalKind;
        this.proposed = Utils.copyList(builder.proposed);
        this.run = builder.run;
        this.state = builder.state;
        this.target = builder.target;
        this.text = builder.text;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InstructionEntry}.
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
        builder.at = at;
        builder.by = by;
        builder.choices = Utils.mutableList(choices);
        builder.chosen = chosen;
        builder.dropped = dropped;
        builder.error = error;
        builder.fromRun = fromRun;
        builder.id = id;
        builder.kept = Utils.mutableList(kept);
        builder.movedTo = movedTo;
        builder.pending = pending;
        builder.proposalKind = proposalKind;
        builder.proposed = Utils.mutableList(proposed);
        builder.run = run;
        builder.state = state;
        builder.target = target;
        builder.text = text;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The Builder's answer, when it was a question (<code>answered</code>); its question when it
     * offers <code>choices</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> answer() {
        return answer.asOptional();
    }

    /**
     * When it was given.
     *
     * @return the value, never null
     */
    public OffsetDateTime at() {
        return Utils.required(at, "at");
    }

    /**
     * Who gave it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> by() {
        return by.asOptional();
    }

    /**
     * The ways the Builder offers to go, each with what it would need approved; the person picks
     * one (<code>POST …/instructions/{id}/choose</code>).
     *
     * @return the value, never null
     */
    public List<InstructionChoice> choices() {
        return Utils.required(choices, "choices");
    }

    /**
     * The choice the person picked, 0-based.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> chosen() {
        return chosen.asOptional();
    }

    /**
     * How many proposed edits were dropped.
     *
     * @return the value, never null
     */
    public Integer dropped() {
        return Utils.required(dropped, "dropped");
    }

    /**
     * The {@code error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<InstructionRefusal> error() {
        return error.asOptional();
    }

    /**
     * The run whose gaps these Spec edits are: no person gave this instruction, the Builder
     * proposed what the Spec lacked for that run's Tasks.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> fromRun() {
        return fromRun.asOptional();
    }

    /**
     * The kept instruction (W4-E1); absent for one given before instructions were kept, or for a
     * run started without one.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> id() {
        return id.asOptional();
    }

    /**
     * The items written to the branch for it, by key.
     *
     * @return the value, never null
     */
    public List<String> kept() {
        return Utils.required(kept, "kept");
    }

    /**
     * The new Change its edits went into, when the person chose a new change.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> movedTo() {
        return movedTo.asOptional();
    }

    /**
     * It is the proposal that waits on the Change now.
     *
     * @return the value, never null
     */
    public Boolean pending() {
        return Utils.required(pending, "pending");
    }

    /**
     * The {@code proposal_kind} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ProposalKind> proposalKind() {
        return proposalKind.asOptional();
    }

    /**
     * The Spec edits the Builder proposed for it.
     *
     * @return the value, never null
     */
    public List<ProposedItemRef> proposed() {
        return Utils.required(proposed, "proposed");
    }

    /**
     * The {@code run} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<InstructionRun> run() {
        return run.asOptional();
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public InstructionState state() {
        return Utils.required(state, "state");
    }

    /**
     * The {@code target} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<InstructTarget> target() {
        return target.asOptional();
    }

    /**
     * The person's words; absent for a run started without one (Build it).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> text() {
        return text.asOptional();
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
        InstructionEntry that = (InstructionEntry) o;
        return Objects.equals(answer, that.answer)
                && Objects.equals(at, that.at)
                && Objects.equals(by, that.by)
                && Objects.equals(choices, that.choices)
                && Objects.equals(chosen, that.chosen)
                && Objects.equals(dropped, that.dropped)
                && Objects.equals(error, that.error)
                && Objects.equals(fromRun, that.fromRun)
                && Objects.equals(id, that.id)
                && Objects.equals(kept, that.kept)
                && Objects.equals(movedTo, that.movedTo)
                && Objects.equals(pending, that.pending)
                && Objects.equals(proposalKind, that.proposalKind)
                && Objects.equals(proposed, that.proposed)
                && Objects.equals(run, that.run)
                && Objects.equals(state, that.state)
                && Objects.equals(target, that.target)
                && Objects.equals(text, that.text)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                answer,
                at,
                by,
                choices,
                chosen,
                dropped,
                error,
                fromRun,
                id,
                kept,
                movedTo,
                pending,
                proposalKind,
                proposed,
                run,
                state,
                target,
                text,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "InstructionEntry{"
                + "answer="
                + answer
                + ", at="
                + at
                + ", by="
                + by
                + ", choices="
                + choices
                + ", chosen="
                + chosen
                + ", dropped="
                + dropped
                + ", error="
                + error
                + ", fromRun="
                + fromRun
                + ", id="
                + id
                + ", kept="
                + kept
                + ", movedTo="
                + movedTo
                + ", pending="
                + pending
                + ", proposalKind="
                + proposalKind
                + ", proposed="
                + proposed
                + ", run="
                + run
                + ", state="
                + state
                + ", target="
                + target
                + ", text="
                + text
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InstructionEntry}. */
    public static final class Builder {
        private JsonField<String> answer = JsonField.missing();
        private OffsetDateTime at;
        private JsonField<UUID> by = JsonField.missing();
        private List<InstructionChoice> choices;
        private JsonField<Integer> chosen = JsonField.missing();
        private Integer dropped;
        private JsonField<InstructionRefusal> error = JsonField.missing();
        private JsonField<UUID> fromRun = JsonField.missing();
        private JsonField<UUID> id = JsonField.missing();
        private List<String> kept;
        private JsonField<UUID> movedTo = JsonField.missing();
        private Boolean pending;
        private JsonField<ProposalKind> proposalKind = JsonField.missing();
        private List<ProposedItemRef> proposed;
        private JsonField<InstructionRun> run = JsonField.missing();
        private InstructionState state;
        private JsonField<InstructTarget> target = JsonField.missing();
        private JsonField<String> text = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The Builder's answer, when it was a question (<code>answered</code>); its question when
         * it offers <code>choices</code>.
         *
         * @param answer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder answer(String answer) {
            this.answer = JsonField.ofNullable(answer);
            return this;
        }

        /**
         * When it was given.
         *
         * @param at the value
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = at;
            return this;
        }

        /**
         * Who gave it.
         *
         * @param by the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder by(UUID by) {
            this.by = JsonField.ofNullable(by);
            return this;
        }

        /**
         * The ways the Builder offers to go, each with what it would need approved; the person
         * picks one (<code>POST …/instructions/{id}/choose</code>).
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
         * The choice the person picked, 0-based.
         *
         * @param chosen the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder chosen(Integer chosen) {
            this.chosen = JsonField.ofNullable(chosen);
            return this;
        }

        /**
         * How many proposed edits were dropped.
         *
         * @param dropped the value
         * @return this builder
         */
        public Builder dropped(Integer dropped) {
            this.dropped = dropped;
            return this;
        }

        /**
         * The {@code error} property.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(InstructionRefusal error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The run whose gaps these Spec edits are: no person gave this instruction, the Builder
         * proposed what the Spec lacked for that run's Tasks.
         *
         * @param fromRun the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fromRun(UUID fromRun) {
            this.fromRun = JsonField.ofNullable(fromRun);
            return this;
        }

        /**
         * The kept instruction (W4-E1); absent for one given before instructions were kept, or for
         * a run started without one.
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * The items written to the branch for it, by key.
         *
         * @param kept the value
         * @return this builder
         */
        public Builder kept(List<String> kept) {
            this.kept = Utils.mutableList(kept);
            return this;
        }

        /**
         * Adds an item to {@code kept}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addKeptItem(String item) {
            if (this.kept == null) {
                this.kept = new ArrayList<>();
            }
            this.kept.add(item);
            return this;
        }

        /**
         * The new Change its edits went into, when the person chose a new change.
         *
         * @param movedTo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder movedTo(UUID movedTo) {
            this.movedTo = JsonField.ofNullable(movedTo);
            return this;
        }

        /**
         * It is the proposal that waits on the Change now.
         *
         * @param pending the value
         * @return this builder
         */
        public Builder pending(Boolean pending) {
            this.pending = pending;
            return this;
        }

        /**
         * The {@code proposal_kind} property.
         *
         * @param proposalKind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder proposalKind(ProposalKind proposalKind) {
            this.proposalKind = JsonField.ofNullable(proposalKind);
            return this;
        }

        /**
         * The Spec edits the Builder proposed for it.
         *
         * @param proposed the value
         * @return this builder
         */
        public Builder proposed(List<ProposedItemRef> proposed) {
            this.proposed = Utils.mutableList(proposed);
            return this;
        }

        /**
         * Adds an item to {@code proposed}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addProposedItem(ProposedItemRef item) {
            if (this.proposed == null) {
                this.proposed = new ArrayList<>();
            }
            this.proposed.add(item);
            return this;
        }

        /**
         * The {@code run} property.
         *
         * @param run the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder run(InstructionRun run) {
            this.run = JsonField.ofNullable(run);
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(InstructionState state) {
            this.state = state;
            return this;
        }

        /**
         * The {@code target} property.
         *
         * @param target the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder target(InstructTarget target) {
            this.target = JsonField.ofNullable(target);
            return this;
        }

        /**
         * The person's words; absent for a run started without one (Build it).
         *
         * @param text the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder text(String text) {
            this.text = JsonField.ofNullable(text);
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
         * The {@code InstructionEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InstructionEntry build() {
            Utils.checkRequired(at, "at");
            Utils.checkRequired(choices, "choices");
            Utils.checkRequired(dropped, "dropped");
            Utils.checkRequired(kept, "kept");
            Utils.checkRequired(pending, "pending");
            Utils.checkRequired(proposed, "proposed");
            Utils.checkRequired(state, "state");
            return new InstructionEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code InstructionEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InstructionEntry fromJson(String json) {
        return Utils.parse(json, InstructionEntry.class);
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
