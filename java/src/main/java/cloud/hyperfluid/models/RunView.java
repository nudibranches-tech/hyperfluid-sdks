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
 * A run as the Change and the Timeline show it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RunView {
    @JsonProperty("attempt")
    private Integer attempt;

    @JsonProperty("change_id")
    private UUID changeId;

    @JsonProperty("code_session_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> codeSessionId = JsonField.missing();

    @JsonProperty("commits")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunCommits> commits = JsonField.missing();

    @JsonProperty("cost_micros")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> costMicros = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunError> error = JsonField.missing();

    @JsonProperty("eta_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> etaSeconds = JsonField.missing();

    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("model")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> model = JsonField.missing();

    @JsonProperty("note")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> note = JsonField.missing();

    @JsonProperty("nothing_to_change")
    private Boolean nothingToChange;

    @JsonProperty("owner_id")
    private UUID ownerId;

    @JsonProperty("rebased_over")
    private Integer rebasedOver;

    @JsonProperty("session_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sessionId = JsonField.missing();

    @JsonProperty("stage")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunStage> stage = JsonField.missing();

    @JsonProperty("stage_since")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> stageSince = JsonField.missing();

    @JsonProperty("started_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> startedAt = JsonField.missing();

    @JsonProperty("status")
    private YggRunStatus status;

    @JsonProperty("steps")
    private List<RunStep> steps;

    @JsonProperty("summary")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> summary = JsonField.missing();

    @JsonProperty("task_keys")
    private List<String> taskKeys;

    @JsonProperty("tokens_in")
    private Long tokensIn;

    @JsonProperty("tokens_out")
    private Long tokensOut;

    @JsonProperty("transcript")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TranscriptMeta> transcript = JsonField.missing();

    @JsonProperty("waiting")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> waiting = JsonField.missing();

    @JsonProperty("waiting_since")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> waitingSince = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RunView() {}

    private RunView(Builder builder) {
        this.attempt = builder.attempt;
        this.changeId = builder.changeId;
        this.codeSessionId = builder.codeSessionId;
        this.commits = builder.commits;
        this.costMicros = builder.costMicros;
        this.createdAt = builder.createdAt;
        this.error = builder.error;
        this.etaSeconds = builder.etaSeconds;
        this.finishedAt = builder.finishedAt;
        this.id = builder.id;
        this.model = builder.model;
        this.note = builder.note;
        this.nothingToChange = builder.nothingToChange;
        this.ownerId = builder.ownerId;
        this.rebasedOver = builder.rebasedOver;
        this.sessionId = builder.sessionId;
        this.stage = builder.stage;
        this.stageSince = builder.stageSince;
        this.startedAt = builder.startedAt;
        this.status = builder.status;
        this.steps = Utils.copyList(builder.steps);
        this.summary = builder.summary;
        this.taskKeys = Utils.copyList(builder.taskKeys);
        this.tokensIn = builder.tokensIn;
        this.tokensOut = builder.tokensOut;
        this.transcript = builder.transcript;
        this.waiting = builder.waiting;
        this.waitingSince = builder.waitingSince;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RunView}.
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
        builder.attempt = attempt;
        builder.changeId = changeId;
        builder.codeSessionId = codeSessionId;
        builder.commits = commits;
        builder.costMicros = costMicros;
        builder.createdAt = createdAt;
        builder.error = error;
        builder.etaSeconds = etaSeconds;
        builder.finishedAt = finishedAt;
        builder.id = id;
        builder.model = model;
        builder.note = note;
        builder.nothingToChange = nothingToChange;
        builder.ownerId = ownerId;
        builder.rebasedOver = rebasedOver;
        builder.sessionId = sessionId;
        builder.stage = stage;
        builder.stageSince = stageSince;
        builder.startedAt = startedAt;
        builder.status = status;
        builder.steps = Utils.mutableList(steps);
        builder.summary = summary;
        builder.taskKeys = Utils.mutableList(taskKeys);
        builder.tokensIn = tokensIn;
        builder.tokensOut = tokensOut;
        builder.transcript = transcript;
        builder.waiting = waiting;
        builder.waitingSince = waitingSince;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code attempt} property.
     *
     * @return the value, never null
     */
    public Integer attempt() {
        return Utils.required(attempt, "attempt");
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
     * The Hyperfluid Code session the Builder works in (its id is the run's own): every member of
     * the environment who may read Code sessions watches it live, and the run's owner, who owns it,
     * may steer it. Absent before the session starts and once it was deleted; the transcript of a
     * finished run is its stored snapshot (<code>GET …/runs/{id}/transcript</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> codeSessionId() {
        return codeSessionId.asOptional();
    }

    /**
     * The {@code commits} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RunCommits> commits() {
        return commits.asOptional();
    }

    /**
     * What the run cost, in millionths of a US dollar, when the provider says.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> costMicros() {
        return costMicros.asOptional();
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RunError> error() {
        return error.asOptional();
    }

    /**
     * The usual length of the current stage on this product, from its last runs.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> etaSeconds() {
        return etaSeconds.asOptional();
    }

    /**
     * The {@code finished_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> finishedAt() {
        return finishedAt.asOptional();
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
     * The {@code model} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> model() {
        return model.asOptional();
    }

    /**
     * The {@code note} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> note() {
        return note.asOptional();
    }

    /**
     * The run succeeded without sending code: the agent found that the code already does what its
     * Tasks ask, and says why in <code>summary</code>. Its Tasks are done.
     *
     * @return the value, never null
     */
    public Boolean nothingToChange() {
        return Utils.required(nothingToChange, "nothing_to_change");
    }

    /**
     * The person the run acts for, and who pressed Build.
     *
     * @return the value, never null
     */
    public UUID ownerId() {
        return Utils.required(ownerId, "owner_id");
    }

    /**
     * The person's Spec edits the agent rebased over before it pushed.
     *
     * @return the value, never null
     */
    public Integer rebasedOver() {
        return Utils.required(rebasedOver, "rebased_over");
    }

    /**
     * The agent's conversation in that session (opencode's id), while the run is active.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sessionId() {
        return sessionId.asOptional();
    }

    /**
     * The {@code stage} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RunStage> stage() {
        return stage.asOptional();
    }

    /**
     * When the current stage began: the elapsed time of the stage.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> stageSince() {
        return stageSince.asOptional();
    }

    /**
     * The {@code started_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> startedAt() {
        return startedAt.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public YggRunStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * From the agent's own todo list: "Writing code (k of n steps)".
     *
     * @return the value, never null
     */
    public List<RunStep> steps() {
        return Utils.required(steps, "steps");
    }

    /**
     * What the agent says it did, and the assumptions it made instead of asking.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> summary() {
        return summary.asOptional();
    }

    /**
     * The Tasks the run carries, by key.
     *
     * @return the value, never null
     */
    public List<String> taskKeys() {
        return Utils.required(taskKeys, "task_keys");
    }

    /**
     * The {@code tokens_in} property.
     *
     * @return the value, never null
     */
    public Long tokensIn() {
        return Utils.required(tokensIn, "tokens_in");
    }

    /**
     * The {@code tokens_out} property.
     *
     * @return the value, never null
     */
    public Long tokensOut() {
        return Utils.required(tokensOut, "tokens_out");
    }

    /**
     * The {@code transcript} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TranscriptMeta> transcript() {
        return transcript.asOptional();
    }

    /**
     * The run waits for room in this environment: what the scheduler or the owner's cap says, in a
     * few words ("0/3 nodes: Insufficient cpu"). Absent while nothing waits.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> waiting() {
        return waiting.asOptional();
    }

    /**
     * Since when it waits for room.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> waitingSince() {
        return waitingSince.asOptional();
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
        RunView that = (RunView) o;
        return Objects.equals(attempt, that.attempt)
                && Objects.equals(changeId, that.changeId)
                && Objects.equals(codeSessionId, that.codeSessionId)
                && Objects.equals(commits, that.commits)
                && Objects.equals(costMicros, that.costMicros)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(error, that.error)
                && Objects.equals(etaSeconds, that.etaSeconds)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(id, that.id)
                && Objects.equals(model, that.model)
                && Objects.equals(note, that.note)
                && Objects.equals(nothingToChange, that.nothingToChange)
                && Objects.equals(ownerId, that.ownerId)
                && Objects.equals(rebasedOver, that.rebasedOver)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(stage, that.stage)
                && Objects.equals(stageSince, that.stageSince)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(status, that.status)
                && Objects.equals(steps, that.steps)
                && Objects.equals(summary, that.summary)
                && Objects.equals(taskKeys, that.taskKeys)
                && Objects.equals(tokensIn, that.tokensIn)
                && Objects.equals(tokensOut, that.tokensOut)
                && Objects.equals(transcript, that.transcript)
                && Objects.equals(waiting, that.waiting)
                && Objects.equals(waitingSince, that.waitingSince)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                attempt,
                changeId,
                codeSessionId,
                commits,
                costMicros,
                createdAt,
                error,
                etaSeconds,
                finishedAt,
                id,
                model,
                note,
                nothingToChange,
                ownerId,
                rebasedOver,
                sessionId,
                stage,
                stageSince,
                startedAt,
                status,
                steps,
                summary,
                taskKeys,
                tokensIn,
                tokensOut,
                transcript,
                waiting,
                waitingSince,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RunView{"
                + "attempt="
                + attempt
                + ", changeId="
                + changeId
                + ", codeSessionId="
                + codeSessionId
                + ", commits="
                + commits
                + ", costMicros="
                + costMicros
                + ", createdAt="
                + createdAt
                + ", error="
                + error
                + ", etaSeconds="
                + etaSeconds
                + ", finishedAt="
                + finishedAt
                + ", id="
                + id
                + ", model="
                + model
                + ", note="
                + note
                + ", nothingToChange="
                + nothingToChange
                + ", ownerId="
                + ownerId
                + ", rebasedOver="
                + rebasedOver
                + ", sessionId="
                + sessionId
                + ", stage="
                + stage
                + ", stageSince="
                + stageSince
                + ", startedAt="
                + startedAt
                + ", status="
                + status
                + ", steps="
                + steps
                + ", summary="
                + summary
                + ", taskKeys="
                + taskKeys
                + ", tokensIn="
                + tokensIn
                + ", tokensOut="
                + tokensOut
                + ", transcript="
                + transcript
                + ", waiting="
                + waiting
                + ", waitingSince="
                + waitingSince
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RunView}. */
    public static final class Builder {
        private Integer attempt;
        private UUID changeId;
        private JsonField<UUID> codeSessionId = JsonField.missing();
        private JsonField<RunCommits> commits = JsonField.missing();
        private JsonField<Long> costMicros = JsonField.missing();
        private OffsetDateTime createdAt;
        private JsonField<RunError> error = JsonField.missing();
        private JsonField<Long> etaSeconds = JsonField.missing();
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private UUID id;
        private JsonField<String> model = JsonField.missing();
        private JsonField<String> note = JsonField.missing();
        private Boolean nothingToChange;
        private UUID ownerId;
        private Integer rebasedOver;
        private JsonField<String> sessionId = JsonField.missing();
        private JsonField<RunStage> stage = JsonField.missing();
        private JsonField<OffsetDateTime> stageSince = JsonField.missing();
        private JsonField<OffsetDateTime> startedAt = JsonField.missing();
        private YggRunStatus status;
        private List<RunStep> steps;
        private JsonField<String> summary = JsonField.missing();
        private List<String> taskKeys;
        private Long tokensIn;
        private Long tokensOut;
        private JsonField<TranscriptMeta> transcript = JsonField.missing();
        private JsonField<String> waiting = JsonField.missing();
        private JsonField<OffsetDateTime> waitingSince = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code attempt} property.
         *
         * @param attempt the value
         * @return this builder
         */
        public Builder attempt(Integer attempt) {
            this.attempt = attempt;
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
         * The Hyperfluid Code session the Builder works in (its id is the run's own): every member
         * of the environment who may read Code sessions watches it live, and the run's owner, who
         * owns it, may steer it. Absent before the session starts and once it was deleted; the
         * transcript of a finished run is its stored snapshot (<code>GET …/runs/{id}/transcript
         * </code>).
         *
         * @param codeSessionId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder codeSessionId(UUID codeSessionId) {
            this.codeSessionId = JsonField.ofNullable(codeSessionId);
            return this;
        }

        /**
         * The {@code commits} property.
         *
         * @param commits the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder commits(RunCommits commits) {
            this.commits = JsonField.ofNullable(commits);
            return this;
        }

        /**
         * What the run cost, in millionths of a US dollar, when the provider says.
         *
         * @param costMicros the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder costMicros(Long costMicros) {
            this.costMicros = JsonField.ofNullable(costMicros);
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code error} property.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(RunError error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The usual length of the current stage on this product, from its last runs.
         *
         * @param etaSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder etaSeconds(Long etaSeconds) {
            this.etaSeconds = JsonField.ofNullable(etaSeconds);
            return this;
        }

        /**
         * The {@code finished_at} property.
         *
         * @param finishedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder finishedAt(OffsetDateTime finishedAt) {
            this.finishedAt = JsonField.ofNullable(finishedAt);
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
         * The {@code note} property.
         *
         * @param note the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder note(String note) {
            this.note = JsonField.ofNullable(note);
            return this;
        }

        /**
         * The run succeeded without sending code: the agent found that the code already does what
         * its Tasks ask, and says why in <code>summary</code>. Its Tasks are done.
         *
         * @param nothingToChange the value
         * @return this builder
         */
        public Builder nothingToChange(Boolean nothingToChange) {
            this.nothingToChange = nothingToChange;
            return this;
        }

        /**
         * The person the run acts for, and who pressed Build.
         *
         * @param ownerId the value
         * @return this builder
         */
        public Builder ownerId(UUID ownerId) {
            this.ownerId = ownerId;
            return this;
        }

        /**
         * The person's Spec edits the agent rebased over before it pushed.
         *
         * @param rebasedOver the value
         * @return this builder
         */
        public Builder rebasedOver(Integer rebasedOver) {
            this.rebasedOver = rebasedOver;
            return this;
        }

        /**
         * The agent's conversation in that session (opencode's id), while the run is active.
         *
         * @param sessionId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = JsonField.ofNullable(sessionId);
            return this;
        }

        /**
         * The {@code stage} property.
         *
         * @param stage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stage(RunStage stage) {
            this.stage = JsonField.ofNullable(stage);
            return this;
        }

        /**
         * When the current stage began: the elapsed time of the stage.
         *
         * @param stageSince the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stageSince(OffsetDateTime stageSince) {
            this.stageSince = JsonField.ofNullable(stageSince);
            return this;
        }

        /**
         * The {@code started_at} property.
         *
         * @param startedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder startedAt(OffsetDateTime startedAt) {
            this.startedAt = JsonField.ofNullable(startedAt);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(YggRunStatus status) {
            this.status = status;
            return this;
        }

        /**
         * From the agent's own todo list: "Writing code (k of n steps)".
         *
         * @param steps the value
         * @return this builder
         */
        public Builder steps(List<RunStep> steps) {
            this.steps = Utils.mutableList(steps);
            return this;
        }

        /**
         * Adds an item to {@code steps}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addStepsItem(RunStep item) {
            if (this.steps == null) {
                this.steps = new ArrayList<>();
            }
            this.steps.add(item);
            return this;
        }

        /**
         * What the agent says it did, and the assumptions it made instead of asking.
         *
         * @param summary the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder summary(String summary) {
            this.summary = JsonField.ofNullable(summary);
            return this;
        }

        /**
         * The Tasks the run carries, by key.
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
         * The {@code tokens_in} property.
         *
         * @param tokensIn the value
         * @return this builder
         */
        public Builder tokensIn(Long tokensIn) {
            this.tokensIn = tokensIn;
            return this;
        }

        /**
         * The {@code tokens_out} property.
         *
         * @param tokensOut the value
         * @return this builder
         */
        public Builder tokensOut(Long tokensOut) {
            this.tokensOut = tokensOut;
            return this;
        }

        /**
         * The {@code transcript} property.
         *
         * @param transcript the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder transcript(TranscriptMeta transcript) {
            this.transcript = JsonField.ofNullable(transcript);
            return this;
        }

        /**
         * The run waits for room in this environment: what the scheduler or the owner's cap says,
         * in a few words ("0/3 nodes: Insufficient cpu"). Absent while nothing waits.
         *
         * @param waiting the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder waiting(String waiting) {
            this.waiting = JsonField.ofNullable(waiting);
            return this;
        }

        /**
         * Since when it waits for room.
         *
         * @param waitingSince the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder waitingSince(OffsetDateTime waitingSince) {
            this.waitingSince = JsonField.ofNullable(waitingSince);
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
         * The {@code RunView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RunView build() {
            Utils.checkRequired(attempt, "attempt");
            Utils.checkRequired(changeId, "change_id");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(nothingToChange, "nothing_to_change");
            Utils.checkRequired(ownerId, "owner_id");
            Utils.checkRequired(rebasedOver, "rebased_over");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(steps, "steps");
            Utils.checkRequired(taskKeys, "task_keys");
            Utils.checkRequired(tokensIn, "tokens_in");
            Utils.checkRequired(tokensOut, "tokens_out");
            return new RunView(this);
        }
    }

    /**
     * Parse {@code json} as {@code RunView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RunView fromJson(String json) {
        return Utils.parse(json, RunView.class);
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
