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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LogInvestigationResponse {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("elapsed_ms")
    private Long elapsedMs;

    @JsonProperty("events")
    private List<LogInvestigationEvent> events;

    @JsonProperty("feedback_useful")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> feedbackUseful = JsonField.missing();

    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("lines")
    private List<SelectedLogLine> lines;

    @JsonProperty("masked")
    private MaskedCount masked;

    @JsonProperty("model")
    private String model;

    @JsonProperty("outcome")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunOutcome> outcome = JsonField.missing();

    @JsonProperty("pause_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PauseReason> pauseReason = JsonField.missing();

    @JsonProperty("question")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> question = JsonField.missing();

    @JsonProperty("result")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LogInvestigationResult> result = JsonField.missing();

    @JsonProperty("status")
    private RunStatus status;

    @JsonProperty("step")
    private Integer step;

    @JsonProperty("steps_max")
    private Integer stepsMax;

    @JsonProperty("subject")
    private InvestigationSubjectView subject;

    @JsonProperty("tokens_max")
    private Long tokensMax;

    @JsonProperty("tokens_used")
    private Long tokensUsed;

    @JsonProperty("turn")
    private Integer turn;

    @JsonProperty("view")
    private LogView view;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LogInvestigationResponse() {}

    private LogInvestigationResponse(Builder builder) {
        this.createdAt = builder.createdAt;
        this.elapsedMs = builder.elapsedMs;
        this.events = Utils.copyList(builder.events);
        this.feedbackUseful = builder.feedbackUseful;
        this.finishedAt = builder.finishedAt;
        this.id = builder.id;
        this.lines = Utils.copyList(builder.lines);
        this.masked = builder.masked;
        this.model = builder.model;
        this.outcome = builder.outcome;
        this.pauseReason = builder.pauseReason;
        this.question = builder.question;
        this.result = builder.result;
        this.status = builder.status;
        this.step = builder.step;
        this.stepsMax = builder.stepsMax;
        this.subject = builder.subject;
        this.tokensMax = builder.tokensMax;
        this.tokensUsed = builder.tokensUsed;
        this.turn = builder.turn;
        this.view = builder.view;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LogInvestigationResponse}.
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
        builder.createdAt = createdAt;
        builder.elapsedMs = elapsedMs;
        builder.events = Utils.mutableList(events);
        builder.feedbackUseful = feedbackUseful;
        builder.finishedAt = finishedAt;
        builder.id = id;
        builder.lines = Utils.mutableList(lines);
        builder.masked = masked;
        builder.model = model;
        builder.outcome = outcome;
        builder.pauseReason = pauseReason;
        builder.question = question;
        builder.result = result;
        builder.status = status;
        builder.step = step;
        builder.stepsMax = stepsMax;
        builder.subject = subject;
        builder.tokensMax = tokensMax;
        builder.tokensUsed = tokensUsed;
        builder.turn = turn;
        builder.view = view;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code elapsed_ms} property.
     *
     * @return the value, never null
     */
    public Long elapsedMs() {
        return Utils.required(elapsedMs, "elapsed_ms");
    }

    /**
     * The {@code events} property.
     *
     * @return the value, never null
     */
    public List<LogInvestigationEvent> events() {
        return Utils.required(events, "events");
    }

    /**
     * The {@code feedback_useful} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> feedbackUseful() {
        return feedbackUseful.asOptional();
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
     * The lines the run started from, as masked before they reached the model.
     *
     * @return the value, never null
     */
    public List<SelectedLogLine> lines() {
        return Utils.required(lines, "lines");
    }

    /**
     * The {@code masked} property.
     *
     * @return the value, never null
     */
    public MaskedCount masked() {
        return Utils.required(masked, "masked");
    }

    /**
     * The {@code model} property.
     *
     * @return the value, never null
     */
    public String model() {
        return Utils.required(model, "model");
    }

    /**
     * The {@code outcome} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RunOutcome> outcome() {
        return outcome.asOptional();
    }

    /**
     * The {@code pause_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PauseReason> pauseReason() {
        return pauseReason.asOptional();
    }

    /**
     * The {@code question} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> question() {
        return question.asOptional();
    }

    /**
     * The {@code result} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LogInvestigationResult> result() {
        return result.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public RunStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code step} property.
     *
     * @return the value, never null
     */
    public Integer step() {
        return Utils.required(step, "step");
    }

    /**
     * The {@code steps_max} property.
     *
     * @return the value, never null
     */
    public Integer stepsMax() {
        return Utils.required(stepsMax, "steps_max");
    }

    /**
     * The {@code subject} property.
     *
     * @return the value, never null
     */
    public InvestigationSubjectView subject() {
        return Utils.required(subject, "subject");
    }

    /**
     * The {@code tokens_max} property.
     *
     * @return the value, never null
     */
    public Long tokensMax() {
        return Utils.required(tokensMax, "tokens_max");
    }

    /**
     * The {@code tokens_used} property.
     *
     * @return the value, never null
     */
    public Long tokensUsed() {
        return Utils.required(tokensUsed, "tokens_used");
    }

    /**
     * The {@code turn} property.
     *
     * @return the value, never null
     */
    public Integer turn() {
        return Utils.required(turn, "turn");
    }

    /**
     * The {@code view} property.
     *
     * @return the value, never null
     */
    public LogView view() {
        return Utils.required(view, "view");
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
        LogInvestigationResponse that = (LogInvestigationResponse) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(elapsedMs, that.elapsedMs)
                && Objects.equals(events, that.events)
                && Objects.equals(feedbackUseful, that.feedbackUseful)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(id, that.id)
                && Objects.equals(lines, that.lines)
                && Objects.equals(masked, that.masked)
                && Objects.equals(model, that.model)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(pauseReason, that.pauseReason)
                && Objects.equals(question, that.question)
                && Objects.equals(result, that.result)
                && Objects.equals(status, that.status)
                && Objects.equals(step, that.step)
                && Objects.equals(stepsMax, that.stepsMax)
                && Objects.equals(subject, that.subject)
                && Objects.equals(tokensMax, that.tokensMax)
                && Objects.equals(tokensUsed, that.tokensUsed)
                && Objects.equals(turn, that.turn)
                && Objects.equals(view, that.view)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                elapsedMs,
                events,
                feedbackUseful,
                finishedAt,
                id,
                lines,
                masked,
                model,
                outcome,
                pauseReason,
                question,
                result,
                status,
                step,
                stepsMax,
                subject,
                tokensMax,
                tokensUsed,
                turn,
                view,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "LogInvestigationResponse{"
                + "createdAt="
                + createdAt
                + ", elapsedMs="
                + elapsedMs
                + ", events="
                + events
                + ", feedbackUseful="
                + feedbackUseful
                + ", finishedAt="
                + finishedAt
                + ", id="
                + id
                + ", lines="
                + lines
                + ", masked="
                + masked
                + ", model="
                + model
                + ", outcome="
                + outcome
                + ", pauseReason="
                + pauseReason
                + ", question="
                + question
                + ", result="
                + result
                + ", status="
                + status
                + ", step="
                + step
                + ", stepsMax="
                + stepsMax
                + ", subject="
                + subject
                + ", tokensMax="
                + tokensMax
                + ", tokensUsed="
                + tokensUsed
                + ", turn="
                + turn
                + ", view="
                + view
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LogInvestigationResponse}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private Long elapsedMs;
        private List<LogInvestigationEvent> events;
        private JsonField<Boolean> feedbackUseful = JsonField.missing();
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private UUID id;
        private List<SelectedLogLine> lines;
        private MaskedCount masked;
        private String model;
        private JsonField<RunOutcome> outcome = JsonField.missing();
        private JsonField<PauseReason> pauseReason = JsonField.missing();
        private JsonField<String> question = JsonField.missing();
        private JsonField<LogInvestigationResult> result = JsonField.missing();
        private RunStatus status;
        private Integer step;
        private Integer stepsMax;
        private InvestigationSubjectView subject;
        private Long tokensMax;
        private Long tokensUsed;
        private Integer turn;
        private LogView view;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code elapsed_ms} property.
         *
         * @param elapsedMs the value
         * @return this builder
         */
        public Builder elapsedMs(Long elapsedMs) {
            this.elapsedMs = elapsedMs;
            return this;
        }

        /**
         * The {@code events} property.
         *
         * @param events the value
         * @return this builder
         */
        public Builder events(List<LogInvestigationEvent> events) {
            this.events = Utils.mutableList(events);
            return this;
        }

        /**
         * Adds an item to {@code events}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEventsItem(LogInvestigationEvent item) {
            if (this.events == null) {
                this.events = new ArrayList<>();
            }
            this.events.add(item);
            return this;
        }

        /**
         * The {@code feedback_useful} property.
         *
         * @param feedbackUseful the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder feedbackUseful(Boolean feedbackUseful) {
            this.feedbackUseful = JsonField.ofNullable(feedbackUseful);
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
         * The lines the run started from, as masked before they reached the model.
         *
         * @param lines the value
         * @return this builder
         */
        public Builder lines(List<SelectedLogLine> lines) {
            this.lines = Utils.mutableList(lines);
            return this;
        }

        /**
         * Adds an item to {@code lines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinesItem(SelectedLogLine item) {
            if (this.lines == null) {
                this.lines = new ArrayList<>();
            }
            this.lines.add(item);
            return this;
        }

        /**
         * The {@code masked} property.
         *
         * @param masked the value
         * @return this builder
         */
        public Builder masked(MaskedCount masked) {
            this.masked = masked;
            return this;
        }

        /**
         * The {@code model} property.
         *
         * @param model the value
         * @return this builder
         */
        public Builder model(String model) {
            this.model = model;
            return this;
        }

        /**
         * The {@code outcome} property.
         *
         * @param outcome the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder outcome(RunOutcome outcome) {
            this.outcome = JsonField.ofNullable(outcome);
            return this;
        }

        /**
         * The {@code pause_reason} property.
         *
         * @param pauseReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pauseReason(PauseReason pauseReason) {
            this.pauseReason = JsonField.ofNullable(pauseReason);
            return this;
        }

        /**
         * The {@code question} property.
         *
         * @param question the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder question(String question) {
            this.question = JsonField.ofNullable(question);
            return this;
        }

        /**
         * The {@code result} property.
         *
         * @param result the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder result(LogInvestigationResult result) {
            this.result = JsonField.ofNullable(result);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(RunStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code step} property.
         *
         * @param step the value
         * @return this builder
         */
        public Builder step(Integer step) {
            this.step = step;
            return this;
        }

        /**
         * The {@code steps_max} property.
         *
         * @param stepsMax the value
         * @return this builder
         */
        public Builder stepsMax(Integer stepsMax) {
            this.stepsMax = stepsMax;
            return this;
        }

        /**
         * The {@code subject} property.
         *
         * @param subject the value
         * @return this builder
         */
        public Builder subject(InvestigationSubjectView subject) {
            this.subject = subject;
            return this;
        }

        /**
         * The {@code tokens_max} property.
         *
         * @param tokensMax the value
         * @return this builder
         */
        public Builder tokensMax(Long tokensMax) {
            this.tokensMax = tokensMax;
            return this;
        }

        /**
         * The {@code tokens_used} property.
         *
         * @param tokensUsed the value
         * @return this builder
         */
        public Builder tokensUsed(Long tokensUsed) {
            this.tokensUsed = tokensUsed;
            return this;
        }

        /**
         * The {@code turn} property.
         *
         * @param turn the value
         * @return this builder
         */
        public Builder turn(Integer turn) {
            this.turn = turn;
            return this;
        }

        /**
         * The {@code view} property.
         *
         * @param view the value
         * @return this builder
         */
        public Builder view(LogView view) {
            this.view = view;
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
         * The {@code LogInvestigationResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LogInvestigationResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(elapsedMs, "elapsed_ms");
            Utils.checkRequired(events, "events");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(lines, "lines");
            Utils.checkRequired(masked, "masked");
            Utils.checkRequired(model, "model");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(step, "step");
            Utils.checkRequired(stepsMax, "steps_max");
            Utils.checkRequired(subject, "subject");
            Utils.checkRequired(tokensMax, "tokens_max");
            Utils.checkRequired(tokensUsed, "tokens_used");
            Utils.checkRequired(turn, "turn");
            Utils.checkRequired(view, "view");
            return new LogInvestigationResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code LogInvestigationResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LogInvestigationResponse fromJson(String json) {
        return Utils.parse(json, LogInvestigationResponse.class);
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
