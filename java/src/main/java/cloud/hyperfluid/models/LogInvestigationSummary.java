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
import java.util.Collections;
import java.util.LinkedHashMap;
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
public final class LogInvestigationSummary {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("feedback_useful")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> feedbackUseful = JsonField.missing();

    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("outcome")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RunOutcome> outcome = JsonField.missing();

    @JsonProperty("question")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> question = JsonField.missing();

    @JsonProperty("status")
    private RunStatus status;

    @JsonProperty("steps_total")
    private Integer stepsTotal;

    @JsonProperty("subject")
    private InvestigationSubjectView subject;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LogInvestigationSummary() {}

    private LogInvestigationSummary(Builder builder) {
        this.createdAt = builder.createdAt;
        this.feedbackUseful = builder.feedbackUseful;
        this.finishedAt = builder.finishedAt;
        this.id = builder.id;
        this.outcome = builder.outcome;
        this.question = builder.question;
        this.status = builder.status;
        this.stepsTotal = builder.stepsTotal;
        this.subject = builder.subject;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LogInvestigationSummary}.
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
        builder.feedbackUseful = feedbackUseful;
        builder.finishedAt = finishedAt;
        builder.id = id;
        builder.outcome = outcome;
        builder.question = question;
        builder.status = status;
        builder.stepsTotal = stepsTotal;
        builder.subject = subject;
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
     * The {@code outcome} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RunOutcome> outcome() {
        return outcome.asOptional();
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
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public RunStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code steps_total} property.
     *
     * @return the value, never null
     */
    public Integer stepsTotal() {
        return Utils.required(stepsTotal, "steps_total");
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
        LogInvestigationSummary that = (LogInvestigationSummary) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(feedbackUseful, that.feedbackUseful)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(id, that.id)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(question, that.question)
                && Objects.equals(status, that.status)
                && Objects.equals(stepsTotal, that.stepsTotal)
                && Objects.equals(subject, that.subject)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                feedbackUseful,
                finishedAt,
                id,
                outcome,
                question,
                status,
                stepsTotal,
                subject,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "LogInvestigationSummary{"
                + "createdAt="
                + createdAt
                + ", feedbackUseful="
                + feedbackUseful
                + ", finishedAt="
                + finishedAt
                + ", id="
                + id
                + ", outcome="
                + outcome
                + ", question="
                + question
                + ", status="
                + status
                + ", stepsTotal="
                + stepsTotal
                + ", subject="
                + subject
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LogInvestigationSummary}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private JsonField<Boolean> feedbackUseful = JsonField.missing();
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private UUID id;
        private JsonField<RunOutcome> outcome = JsonField.missing();
        private JsonField<String> question = JsonField.missing();
        private RunStatus status;
        private Integer stepsTotal;
        private InvestigationSubjectView subject;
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
         * The {@code steps_total} property.
         *
         * @param stepsTotal the value
         * @return this builder
         */
        public Builder stepsTotal(Integer stepsTotal) {
            this.stepsTotal = stepsTotal;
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
         * The {@code LogInvestigationSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LogInvestigationSummary build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(stepsTotal, "steps_total");
            Utils.checkRequired(subject, "subject");
            return new LogInvestigationSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code LogInvestigationSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static LogInvestigationSummary fromJson(String json) {
        return Utils.parse(json, LogInvestigationSummary.class);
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
