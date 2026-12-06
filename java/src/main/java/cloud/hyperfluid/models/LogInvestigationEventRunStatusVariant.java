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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LogInvestigationEventRunStatusVariant {
    @JsonProperty("elapsed_ms")
    private Long elapsedMs;

    @JsonProperty("kind")
    private String kind = "run_status";

    @JsonProperty("outcome")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunOutcome> outcome = JsonField.missing();

    @JsonProperty("pause_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PauseReason> pauseReason = JsonField.missing();

    @JsonProperty("status")
    private RunStatus status;

    @JsonProperty("step")
    private Integer step;

    @JsonProperty("steps_max")
    private Integer stepsMax;

    @JsonProperty("tokens_max")
    private Long tokensMax;

    @JsonProperty("tokens_used")
    private Long tokensUsed;

    @JsonProperty("turn")
    private Integer turn;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LogInvestigationEventRunStatusVariant() {}

    private LogInvestigationEventRunStatusVariant(Builder builder) {
        this.elapsedMs = builder.elapsedMs;
        this.kind = builder.kind;
        this.outcome = builder.outcome;
        this.pauseReason = builder.pauseReason;
        this.status = builder.status;
        this.step = builder.step;
        this.stepsMax = builder.stepsMax;
        this.tokensMax = builder.tokensMax;
        this.tokensUsed = builder.tokensUsed;
        this.turn = builder.turn;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LogInvestigationEventRunStatusVariant}.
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
        builder.elapsedMs = elapsedMs;
        builder.kind = kind;
        builder.outcome = outcome;
        builder.pauseReason = pauseReason;
        builder.status = status;
        builder.step = step;
        builder.stepsMax = stepsMax;
        builder.tokensMax = tokensMax;
        builder.tokensUsed = tokensUsed;
        builder.turn = turn;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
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
        LogInvestigationEventRunStatusVariant that = (LogInvestigationEventRunStatusVariant) o;
        return Objects.equals(elapsedMs, that.elapsedMs)
                && Objects.equals(kind, that.kind)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(pauseReason, that.pauseReason)
                && Objects.equals(status, that.status)
                && Objects.equals(step, that.step)
                && Objects.equals(stepsMax, that.stepsMax)
                && Objects.equals(tokensMax, that.tokensMax)
                && Objects.equals(tokensUsed, that.tokensUsed)
                && Objects.equals(turn, that.turn)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                elapsedMs,
                kind,
                outcome,
                pauseReason,
                status,
                step,
                stepsMax,
                tokensMax,
                tokensUsed,
                turn,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "LogInvestigationEventRunStatusVariant{"
                + "elapsedMs="
                + elapsedMs
                + ", kind="
                + kind
                + ", outcome="
                + outcome
                + ", pauseReason="
                + pauseReason
                + ", status="
                + status
                + ", step="
                + step
                + ", stepsMax="
                + stepsMax
                + ", tokensMax="
                + tokensMax
                + ", tokensUsed="
                + tokensUsed
                + ", turn="
                + turn
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LogInvestigationEventRunStatusVariant}. */
    public static final class Builder {
        private Long elapsedMs;
        private String kind = "run_status";
        private JsonField<RunOutcome> outcome = JsonField.missing();
        private JsonField<PauseReason> pauseReason = JsonField.missing();
        private RunStatus status;
        private Integer step;
        private Integer stepsMax;
        private Long tokensMax;
        private Long tokensUsed;
        private Integer turn;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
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
         * The {@code LogInvestigationEventRunStatusVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LogInvestigationEventRunStatusVariant build() {
            Utils.checkRequired(elapsedMs, "elapsed_ms");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(step, "step");
            Utils.checkRequired(stepsMax, "steps_max");
            Utils.checkRequired(tokensMax, "tokens_max");
            Utils.checkRequired(tokensUsed, "tokens_used");
            Utils.checkRequired(turn, "turn");
            return new LogInvestigationEventRunStatusVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code LogInvestigationEventRunStatusVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LogInvestigationEventRunStatusVariant fromJson(String json) {
        return Utils.parse(json, LogInvestigationEventRunStatusVariant.class);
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
