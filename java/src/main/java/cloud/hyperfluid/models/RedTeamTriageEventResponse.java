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
 * One event of an identity's triage trail.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamTriageEventResponse {
    @JsonProperty("accepted_until")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> acceptedUntil = JsonField.missing();

    @JsonProperty("actor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> actorId = JsonField.missing();

    @JsonProperty("actor_kind")
    private RedTeamTriageActorKind actorKind;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("from_state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RedTeamTriageState> fromState = JsonField.missing();

    @JsonProperty("from_verdict")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Verdict> fromVerdict = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("identity_id")
    private UUID identityId;

    @JsonProperty("kind")
    private RedTeamTriageEventKind kind;

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("run_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> runId = JsonField.missing();

    @JsonProperty("to_state")
    private RedTeamTriageState toState;

    @JsonProperty("to_verdict")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Verdict> toVerdict = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamTriageEventResponse() {}

    private RedTeamTriageEventResponse(Builder builder) {
        this.acceptedUntil = builder.acceptedUntil;
        this.actorId = builder.actorId;
        this.actorKind = builder.actorKind;
        this.createdAt = builder.createdAt;
        this.fromState = builder.fromState;
        this.fromVerdict = builder.fromVerdict;
        this.id = builder.id;
        this.identityId = builder.identityId;
        this.kind = builder.kind;
        this.reason = builder.reason;
        this.runId = builder.runId;
        this.toState = builder.toState;
        this.toVerdict = builder.toVerdict;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamTriageEventResponse}.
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
        builder.acceptedUntil = acceptedUntil;
        builder.actorId = actorId;
        builder.actorKind = actorKind;
        builder.createdAt = createdAt;
        builder.fromState = fromState;
        builder.fromVerdict = fromVerdict;
        builder.id = id;
        builder.identityId = identityId;
        builder.kind = kind;
        builder.reason = reason;
        builder.runId = runId;
        builder.toState = toState;
        builder.toVerdict = toVerdict;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code accepted_until} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> acceptedUntil() {
        return acceptedUntil.asOptional();
    }

    /**
     * The member, for <code>user</code> and <code>service_account</code>; absent for a run or the
     * sweep.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> actorId() {
        return actorId.asOptional();
    }

    /**
     * The {@code actor_kind} property.
     *
     * @return the value, never null
     */
    public RedTeamTriageActorKind actorKind() {
        return Utils.required(actorKind, "actor_kind");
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
     * The {@code from_state} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RedTeamTriageState> fromState() {
        return fromState.asOptional();
    }

    /**
     * The {@code from_verdict} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Verdict> fromVerdict() {
        return fromVerdict.asOptional();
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
     * The {@code identity_id} property.
     *
     * @return the value, never null
     */
    public UUID identityId() {
        return Utils.required(identityId, "identity_id");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public RedTeamTriageEventKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * The run, for <code>reopen</code> and <code>verdict_change</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> runId() {
        return runId.asOptional();
    }

    /**
     * The {@code to_state} property.
     *
     * @return the value, never null
     */
    public RedTeamTriageState toState() {
        return Utils.required(toState, "to_state");
    }

    /**
     * The {@code to_verdict} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Verdict> toVerdict() {
        return toVerdict.asOptional();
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
        RedTeamTriageEventResponse that = (RedTeamTriageEventResponse) o;
        return Objects.equals(acceptedUntil, that.acceptedUntil)
                && Objects.equals(actorId, that.actorId)
                && Objects.equals(actorKind, that.actorKind)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(fromState, that.fromState)
                && Objects.equals(fromVerdict, that.fromVerdict)
                && Objects.equals(id, that.id)
                && Objects.equals(identityId, that.identityId)
                && Objects.equals(kind, that.kind)
                && Objects.equals(reason, that.reason)
                && Objects.equals(runId, that.runId)
                && Objects.equals(toState, that.toState)
                && Objects.equals(toVerdict, that.toVerdict)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                acceptedUntil,
                actorId,
                actorKind,
                createdAt,
                fromState,
                fromVerdict,
                id,
                identityId,
                kind,
                reason,
                runId,
                toState,
                toVerdict,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamTriageEventResponse{"
                + "acceptedUntil="
                + acceptedUntil
                + ", actorId="
                + actorId
                + ", actorKind="
                + actorKind
                + ", createdAt="
                + createdAt
                + ", fromState="
                + fromState
                + ", fromVerdict="
                + fromVerdict
                + ", id="
                + id
                + ", identityId="
                + identityId
                + ", kind="
                + kind
                + ", reason="
                + reason
                + ", runId="
                + runId
                + ", toState="
                + toState
                + ", toVerdict="
                + toVerdict
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamTriageEventResponse}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> acceptedUntil = JsonField.missing();
        private JsonField<UUID> actorId = JsonField.missing();
        private RedTeamTriageActorKind actorKind;
        private OffsetDateTime createdAt;
        private JsonField<RedTeamTriageState> fromState = JsonField.missing();
        private JsonField<Verdict> fromVerdict = JsonField.missing();
        private UUID id;
        private UUID identityId;
        private RedTeamTriageEventKind kind;
        private JsonField<String> reason = JsonField.missing();
        private JsonField<UUID> runId = JsonField.missing();
        private RedTeamTriageState toState;
        private JsonField<Verdict> toVerdict = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code accepted_until} property.
         *
         * @param acceptedUntil the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder acceptedUntil(OffsetDateTime acceptedUntil) {
            this.acceptedUntil = JsonField.ofNullable(acceptedUntil);
            return this;
        }

        /**
         * The member, for <code>user</code> and <code>service_account</code>; absent for a run or
         * the sweep.
         *
         * @param actorId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder actorId(UUID actorId) {
            this.actorId = JsonField.ofNullable(actorId);
            return this;
        }

        /**
         * The {@code actor_kind} property.
         *
         * @param actorKind the value
         * @return this builder
         */
        public Builder actorKind(RedTeamTriageActorKind actorKind) {
            this.actorKind = actorKind;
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
         * The {@code from_state} property.
         *
         * @param fromState the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fromState(RedTeamTriageState fromState) {
            this.fromState = JsonField.ofNullable(fromState);
            return this;
        }

        /**
         * The {@code from_verdict} property.
         *
         * @param fromVerdict the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fromVerdict(Verdict fromVerdict) {
            this.fromVerdict = JsonField.ofNullable(fromVerdict);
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
         * The {@code identity_id} property.
         *
         * @param identityId the value
         * @return this builder
         */
        public Builder identityId(UUID identityId) {
            this.identityId = identityId;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(RedTeamTriageEventKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * The run, for <code>reopen</code> and <code>verdict_change</code>.
         *
         * @param runId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder runId(UUID runId) {
            this.runId = JsonField.ofNullable(runId);
            return this;
        }

        /**
         * The {@code to_state} property.
         *
         * @param toState the value
         * @return this builder
         */
        public Builder toState(RedTeamTriageState toState) {
            this.toState = toState;
            return this;
        }

        /**
         * The {@code to_verdict} property.
         *
         * @param toVerdict the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder toVerdict(Verdict toVerdict) {
            this.toVerdict = JsonField.ofNullable(toVerdict);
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
         * The {@code RedTeamTriageEventResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamTriageEventResponse build() {
            Utils.checkRequired(actorKind, "actor_kind");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(identityId, "identity_id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(toState, "to_state");
            return new RedTeamTriageEventResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamTriageEventResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamTriageEventResponse fromJson(String json) {
        return Utils.parse(json, RedTeamTriageEventResponse.class);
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
