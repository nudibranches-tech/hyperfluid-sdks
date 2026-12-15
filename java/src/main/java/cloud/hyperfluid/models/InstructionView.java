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
 * <code>POST …/instructions</code> (202): the instruction, kept, in <code>reading</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InstructionView {
    @JsonProperty("answer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> answer = JsonField.missing();

    @JsonProperty("at")
    private OffsetDateTime at;

    @JsonProperty("by")
    private UUID by;

    @JsonProperty("change_id")
    private UUID changeId;

    @JsonProperty("choices")
    private List<InstructionChoice> choices;

    @JsonProperty("chosen")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> chosen = JsonField.missing();

    @JsonProperty("edits")
    private Integer edits;

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<InstructionRefusal> error = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<InstructionKind> kind = JsonField.missing();

    @JsonProperty("moved_to")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> movedTo = JsonField.missing();

    @JsonProperty("run_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> runId = JsonField.missing();

    @JsonProperty("state")
    private InstructionRowState state;

    @JsonProperty("target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<InstructTarget> target = JsonField.missing();

    @JsonProperty("task_keys")
    private List<String> taskKeys;

    @JsonProperty("text")
    private String text;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InstructionView() {}

    private InstructionView(Builder builder) {
        this.answer = builder.answer;
        this.at = builder.at;
        this.by = builder.by;
        this.changeId = builder.changeId;
        this.choices = Utils.copyList(builder.choices);
        this.chosen = builder.chosen;
        this.edits = builder.edits;
        this.error = builder.error;
        this.id = builder.id;
        this.kind = builder.kind;
        this.movedTo = builder.movedTo;
        this.runId = builder.runId;
        this.state = builder.state;
        this.target = builder.target;
        this.taskKeys = Utils.copyList(builder.taskKeys);
        this.text = builder.text;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InstructionView}.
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
        builder.changeId = changeId;
        builder.choices = Utils.mutableList(choices);
        builder.chosen = chosen;
        builder.edits = edits;
        builder.error = error;
        builder.id = id;
        builder.kind = kind;
        builder.movedTo = movedTo;
        builder.runId = runId;
        builder.state = state;
        builder.target = target;
        builder.taskKeys = Utils.mutableList(taskKeys);
        builder.text = text;
        builder.updatedAt = updatedAt;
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
     * The {@code at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime at() {
        return Utils.required(at, "at");
    }

    /**
     * Who gave it.
     *
     * @return the value, never null
     */
    public UUID by() {
        return Utils.required(by, "by");
    }

    /**
     * The {@code change_id} property.
     *
     * @return the value, never null
     */
    public UUID changeId() {
        return Utils.required(changeId, "change_id");
    }

    /**
     * The ways the Builder offers to go, each with what it would need approved.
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
     * How many edits wait for the person (<code>proposed</code>, <code>needs_choice</code>).
     *
     * @return the value, never null
     */
    public Integer edits() {
        return Utils.required(edits, "edits");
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<InstructionKind> kind() {
        return kind.asOptional();
    }

    /**
     * The new Change the edits went into, when the person chose a new change.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> movedTo() {
        return movedTo.asOptional();
    }

    /**
     * The run it started (<code>building</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> runId() {
        return runId.asOptional();
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public InstructionRowState state() {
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
     * The Tasks of that run, by key (<code>t1</code>).
     *
     * @return the value, never null
     */
    public List<String> taskKeys() {
        return Utils.required(taskKeys, "task_keys");
    }

    /**
     * The {@code text} property.
     *
     * @return the value, never null
     */
    public String text() {
        return Utils.required(text, "text");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        InstructionView that = (InstructionView) o;
        return Objects.equals(answer, that.answer)
                && Objects.equals(at, that.at)
                && Objects.equals(by, that.by)
                && Objects.equals(changeId, that.changeId)
                && Objects.equals(choices, that.choices)
                && Objects.equals(chosen, that.chosen)
                && Objects.equals(edits, that.edits)
                && Objects.equals(error, that.error)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(movedTo, that.movedTo)
                && Objects.equals(runId, that.runId)
                && Objects.equals(state, that.state)
                && Objects.equals(target, that.target)
                && Objects.equals(taskKeys, that.taskKeys)
                && Objects.equals(text, that.text)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                answer,
                at,
                by,
                changeId,
                choices,
                chosen,
                edits,
                error,
                id,
                kind,
                movedTo,
                runId,
                state,
                target,
                taskKeys,
                text,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "InstructionView{"
                + "answer="
                + answer
                + ", at="
                + at
                + ", by="
                + by
                + ", changeId="
                + changeId
                + ", choices="
                + choices
                + ", chosen="
                + chosen
                + ", edits="
                + edits
                + ", error="
                + error
                + ", id="
                + id
                + ", kind="
                + kind
                + ", movedTo="
                + movedTo
                + ", runId="
                + runId
                + ", state="
                + state
                + ", target="
                + target
                + ", taskKeys="
                + taskKeys
                + ", text="
                + text
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InstructionView}. */
    public static final class Builder {
        private JsonField<String> answer = JsonField.missing();
        private OffsetDateTime at;
        private UUID by;
        private UUID changeId;
        private List<InstructionChoice> choices;
        private JsonField<Integer> chosen = JsonField.missing();
        private Integer edits;
        private JsonField<InstructionRefusal> error = JsonField.missing();
        private UUID id;
        private JsonField<InstructionKind> kind = JsonField.missing();
        private JsonField<UUID> movedTo = JsonField.missing();
        private JsonField<UUID> runId = JsonField.missing();
        private InstructionRowState state;
        private JsonField<InstructTarget> target = JsonField.missing();
        private List<String> taskKeys;
        private String text;
        private OffsetDateTime updatedAt;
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
         * The {@code at} property.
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
         * @param by the value
         * @return this builder
         */
        public Builder by(UUID by) {
            this.by = by;
            return this;
        }

        /**
         * The {@code change_id} property.
         *
         * @param changeId the value
         * @return this builder
         */
        public Builder changeId(UUID changeId) {
            this.changeId = changeId;
            return this;
        }

        /**
         * The ways the Builder offers to go, each with what it would need approved.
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
         * How many edits wait for the person (<code>proposed</code>, <code>needs_choice</code>).
         *
         * @param edits the value
         * @return this builder
         */
        public Builder edits(Integer edits) {
            this.edits = edits;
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
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder kind(InstructionKind kind) {
            this.kind = JsonField.ofNullable(kind);
            return this;
        }

        /**
         * The new Change the edits went into, when the person chose a new change.
         *
         * @param movedTo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder movedTo(UUID movedTo) {
            this.movedTo = JsonField.ofNullable(movedTo);
            return this;
        }

        /**
         * The run it started (<code>building</code>).
         *
         * @param runId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runId(UUID runId) {
            this.runId = JsonField.ofNullable(runId);
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(InstructionRowState state) {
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
         * The Tasks of that run, by key (<code>t1</code>).
         *
         * @param taskKeys the value
         * @return this builder
         */
        public Builder taskKeys(List<String> taskKeys) {
            this.taskKeys = Utils.mutableList(taskKeys);
            return this;
        }

        /**
         * Adds an item to {@code task_keys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTaskKeysItem(String item) {
            if (this.taskKeys == null) {
                this.taskKeys = new ArrayList<>();
            }
            this.taskKeys.add(item);
            return this;
        }

        /**
         * The {@code text} property.
         *
         * @param text the value
         * @return this builder
         */
        public Builder text(String text) {
            this.text = text;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code InstructionView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InstructionView build() {
            Utils.checkRequired(at, "at");
            Utils.checkRequired(by, "by");
            Utils.checkRequired(changeId, "change_id");
            Utils.checkRequired(choices, "choices");
            Utils.checkRequired(edits, "edits");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(state, "state");
            Utils.checkRequired(taskKeys, "task_keys");
            Utils.checkRequired(text, "text");
            Utils.checkRequired(updatedAt, "updated_at");
            return new InstructionView(this);
        }
    }

    /**
     * Parse {@code json} as {@code InstructionView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static InstructionView fromJson(String json) {
        return Utils.parse(json, InstructionView.class);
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
