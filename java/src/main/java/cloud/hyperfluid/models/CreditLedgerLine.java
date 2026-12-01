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

/**
 * One line of the statement.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreditLedgerLine {
    @JsonProperty("actor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> actor = JsonField.missing();

    @JsonProperty("amount_micro_credits")
    private Long amountMicroCredits;

    @JsonProperty("audio_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> audioSeconds = JsonField.missing();

    @JsonProperty("balance_after_micro_credits")
    private Long balanceAfterMicroCredits;

    @JsonProperty("completion_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> completionTokens = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("decisions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> decisions = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("model_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> modelId = JsonField.missing();

    @JsonProperty("note")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> note = JsonField.missing();

    @JsonProperty("principal_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> principalId = JsonField.missing();

    @JsonProperty("principal_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> principalType = JsonField.missing();

    @JsonProperty("prompt_tokens")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> promptTokens = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreditLedgerLine() {}

    private CreditLedgerLine(Builder builder) {
        this.actor = builder.actor;
        this.amountMicroCredits = builder.amountMicroCredits;
        this.audioSeconds = builder.audioSeconds;
        this.balanceAfterMicroCredits = builder.balanceAfterMicroCredits;
        this.completionTokens = builder.completionTokens;
        this.createdAt = builder.createdAt;
        this.decisions = builder.decisions;
        this.id = builder.id;
        this.kind = builder.kind;
        this.modelId = builder.modelId;
        this.note = builder.note;
        this.principalId = builder.principalId;
        this.principalType = builder.principalType;
        this.promptTokens = builder.promptTokens;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreditLedgerLine}.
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
        builder.actor = actor;
        builder.amountMicroCredits = amountMicroCredits;
        builder.audioSeconds = audioSeconds;
        builder.balanceAfterMicroCredits = balanceAfterMicroCredits;
        builder.completionTokens = completionTokens;
        builder.createdAt = createdAt;
        builder.decisions = decisions;
        builder.id = id;
        builder.kind = kind;
        builder.modelId = modelId;
        builder.note = note;
        builder.principalId = principalId;
        builder.principalType = principalType;
        builder.promptTokens = promptTokens;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Who authorised it. <code>None</code> for machine-written spend lines, which are attributed by
     * principal instead.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> actor() {
        return actor.asOptional();
    }

    /**
     * The {@code amount_micro_credits} property.
     *
     * @return the value, never null
     */
    public Long amountMicroCredits() {
        return Utils.required(amountMicroCredits, "amount_micro_credits");
    }

    /**
     * Seconds of audio a transcription debit paid for (ADR-0075). <code>None</code> on every other
     * line.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> audioSeconds() {
        return audioSeconds.asOptional();
    }

    /**
     * The {@code balance_after_micro_credits} property.
     *
     * @return the value, never null
     */
    public Long balanceAfterMicroCredits() {
        return Utils.required(balanceAfterMicroCredits, "balance_after_micro_credits");
    }

    /**
     * The {@code completion_tokens} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> completionTokens() {
        return completionTokens.asOptional();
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
     * Decisions a decision-model debit paid for (decision-models.md section 7). <code>None</code>
     * on every other line.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> decisions() {
        return decisions.asOptional();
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
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code model_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> modelId() {
        return modelId.asOptional();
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
     * The {@code principal_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> principalId() {
        return principalId.asOptional();
    }

    /**
     * The {@code principal_type} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> principalType() {
        return principalType.asOptional();
    }

    /**
     * The {@code prompt_tokens} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> promptTokens() {
        return promptTokens.asOptional();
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
        CreditLedgerLine that = (CreditLedgerLine) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(amountMicroCredits, that.amountMicroCredits)
                && Objects.equals(audioSeconds, that.audioSeconds)
                && Objects.equals(balanceAfterMicroCredits, that.balanceAfterMicroCredits)
                && Objects.equals(completionTokens, that.completionTokens)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(decisions, that.decisions)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(modelId, that.modelId)
                && Objects.equals(note, that.note)
                && Objects.equals(principalId, that.principalId)
                && Objects.equals(principalType, that.principalType)
                && Objects.equals(promptTokens, that.promptTokens)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actor,
                amountMicroCredits,
                audioSeconds,
                balanceAfterMicroCredits,
                completionTokens,
                createdAt,
                decisions,
                id,
                kind,
                modelId,
                note,
                principalId,
                principalType,
                promptTokens,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreditLedgerLine{"
                + "actor="
                + actor
                + ", amountMicroCredits="
                + amountMicroCredits
                + ", audioSeconds="
                + audioSeconds
                + ", balanceAfterMicroCredits="
                + balanceAfterMicroCredits
                + ", completionTokens="
                + completionTokens
                + ", createdAt="
                + createdAt
                + ", decisions="
                + decisions
                + ", id="
                + id
                + ", kind="
                + kind
                + ", modelId="
                + modelId
                + ", note="
                + note
                + ", principalId="
                + principalId
                + ", principalType="
                + principalType
                + ", promptTokens="
                + promptTokens
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreditLedgerLine}. */
    public static final class Builder {
        private JsonField<String> actor = JsonField.missing();
        private Long amountMicroCredits;
        private JsonField<Long> audioSeconds = JsonField.missing();
        private Long balanceAfterMicroCredits;
        private JsonField<Long> completionTokens = JsonField.missing();
        private OffsetDateTime createdAt;
        private JsonField<Long> decisions = JsonField.missing();
        private UUID id;
        private String kind;
        private JsonField<String> modelId = JsonField.missing();
        private JsonField<String> note = JsonField.missing();
        private JsonField<String> principalId = JsonField.missing();
        private JsonField<String> principalType = JsonField.missing();
        private JsonField<Long> promptTokens = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Who authorised it. <code>None</code> for machine-written spend lines, which are
         * attributed by principal instead.
         *
         * @param actor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder actor(String actor) {
            this.actor = JsonField.ofNullable(actor);
            return this;
        }

        /**
         * The {@code amount_micro_credits} property.
         *
         * @param amountMicroCredits the value
         * @return this builder
         */
        public Builder amountMicroCredits(Long amountMicroCredits) {
            this.amountMicroCredits = amountMicroCredits;
            return this;
        }

        /**
         * Seconds of audio a transcription debit paid for (ADR-0075). <code>None</code> on every
         * other line.
         *
         * @param audioSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder audioSeconds(Long audioSeconds) {
            this.audioSeconds = JsonField.ofNullable(audioSeconds);
            return this;
        }

        /**
         * The {@code balance_after_micro_credits} property.
         *
         * @param balanceAfterMicroCredits the value
         * @return this builder
         */
        public Builder balanceAfterMicroCredits(Long balanceAfterMicroCredits) {
            this.balanceAfterMicroCredits = balanceAfterMicroCredits;
            return this;
        }

        /**
         * The {@code completion_tokens} property.
         *
         * @param completionTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder completionTokens(Long completionTokens) {
            this.completionTokens = JsonField.ofNullable(completionTokens);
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
         * Decisions a decision-model debit paid for (decision-models.md section 7). <code>None
         * </code> on every other line.
         *
         * @param decisions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decisions(Long decisions) {
            this.decisions = JsonField.ofNullable(decisions);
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
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code model_id} property.
         *
         * @param modelId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder modelId(String modelId) {
            this.modelId = JsonField.ofNullable(modelId);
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
         * The {@code principal_id} property.
         *
         * @param principalId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder principalId(String principalId) {
            this.principalId = JsonField.ofNullable(principalId);
            return this;
        }

        /**
         * The {@code principal_type} property.
         *
         * @param principalType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder principalType(String principalType) {
            this.principalType = JsonField.ofNullable(principalType);
            return this;
        }

        /**
         * The {@code prompt_tokens} property.
         *
         * @param promptTokens the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder promptTokens(Long promptTokens) {
            this.promptTokens = JsonField.ofNullable(promptTokens);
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
         * The {@code CreditLedgerLine}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreditLedgerLine build() {
            Utils.checkRequired(amountMicroCredits, "amount_micro_credits");
            Utils.checkRequired(balanceAfterMicroCredits, "balance_after_micro_credits");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            return new CreditLedgerLine(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreditLedgerLine}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreditLedgerLine fromJson(String json) {
        return Utils.parse(json, CreditLedgerLine.class);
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
