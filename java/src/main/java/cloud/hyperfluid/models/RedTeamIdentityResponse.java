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
public final class RedTeamIdentityResponse {
    @JsonProperty("absent_from_last_complete_run")
    private Boolean absentFromLastCompleteRun;

    @JsonProperty("accepted_until")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> acceptedUntil = JsonField.missing();

    @JsonProperty("fingerprint")
    private String fingerprint;

    @JsonProperty("first_seen_run_id")
    private UUID firstSeenRunId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("last_overall_severity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RedTeamSeverity> lastOverallSeverity = JsonField.missing();

    @JsonProperty("last_seen_run_id")
    private UUID lastSeenRunId;

    @JsonProperty("last_verdict")
    private Verdict lastVerdict;

    @JsonProperty("owner_validated_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> ownerValidatedAt = JsonField.missing();

    @JsonProperty("owner_validated_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> ownerValidatedBy = JsonField.missing();

    @JsonProperty("repository_id")
    private UUID repositoryId;

    @JsonProperty("title")
    private String title;

    @JsonProperty("triage_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> triageAt = JsonField.missing();

    @JsonProperty("triage_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> triageBy = JsonField.missing();

    @JsonProperty("triage_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> triageReason = JsonField.missing();

    @JsonProperty("triage_state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RedTeamTriageState> triageState = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamIdentityResponse() {}

    private RedTeamIdentityResponse(Builder builder) {
        this.absentFromLastCompleteRun = builder.absentFromLastCompleteRun;
        this.acceptedUntil = builder.acceptedUntil;
        this.fingerprint = builder.fingerprint;
        this.firstSeenRunId = builder.firstSeenRunId;
        this.id = builder.id;
        this.lastOverallSeverity = builder.lastOverallSeverity;
        this.lastSeenRunId = builder.lastSeenRunId;
        this.lastVerdict = builder.lastVerdict;
        this.ownerValidatedAt = builder.ownerValidatedAt;
        this.ownerValidatedBy = builder.ownerValidatedBy;
        this.repositoryId = builder.repositoryId;
        this.title = builder.title;
        this.triageAt = builder.triageAt;
        this.triageBy = builder.triageBy;
        this.triageReason = builder.triageReason;
        this.triageState = builder.triageState;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamIdentityResponse}.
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
        builder.absentFromLastCompleteRun = absentFromLastCompleteRun;
        builder.acceptedUntil = acceptedUntil;
        builder.fingerprint = fingerprint;
        builder.firstSeenRunId = firstSeenRunId;
        builder.id = id;
        builder.lastOverallSeverity = lastOverallSeverity;
        builder.lastSeenRunId = lastSeenRunId;
        builder.lastVerdict = lastVerdict;
        builder.ownerValidatedAt = ownerValidatedAt;
        builder.ownerValidatedBy = ownerValidatedBy;
        builder.repositoryId = repositoryId;
        builder.title = title;
        builder.triageAt = triageAt;
        builder.triageBy = triageBy;
        builder.triageReason = triageReason;
        builder.triageState = triageState;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The latest complete, unscoped tracked run of the repository did not report this finding.
     * Absence is never "fixed": only a member closes a finding (D9).
     *
     * @return the value, never null
     */
    public Boolean absentFromLastCompleteRun() {
        return Utils.required(absentFromLastCompleteRun, "absent_from_last_complete_run");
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
     * The {@code fingerprint} property.
     *
     * @return the value, never null
     */
    public String fingerprint() {
        return Utils.required(fingerprint, "fingerprint");
    }

    /**
     * The {@code first_seen_run_id} property.
     *
     * @return the value, never null
     */
    public UUID firstSeenRunId() {
        return Utils.required(firstSeenRunId, "first_seen_run_id");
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
     * The {@code last_overall_severity} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RedTeamSeverity> lastOverallSeverity() {
        return lastOverallSeverity.asOptional();
    }

    /**
     * The {@code last_seen_run_id} property.
     *
     * @return the value, never null
     */
    public UUID lastSeenRunId() {
        return Utils.required(lastSeenRunId, "last_seen_run_id");
    }

    /**
     * The {@code last_verdict} property.
     *
     * @return the value, never null
     */
    public Verdict lastVerdict() {
        return Utils.required(lastVerdict, "last_verdict");
    }

    /**
     * The {@code owner_validated_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> ownerValidatedAt() {
        return ownerValidatedAt.asOptional();
    }

    /**
     * A member validated this <code>needs_validation</code> lead by following its plan. The verdict
     * the audit produced is unchanged.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> ownerValidatedBy() {
        return ownerValidatedBy.asOptional();
    }

    /**
     * The {@code repository_id} property.
     *
     * @return the value, never null
     */
    public UUID repositoryId() {
        return Utils.required(repositoryId, "repository_id");
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
    }

    /**
     * The {@code triage_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> triageAt() {
        return triageAt.asOptional();
    }

    /**
     * The {@code triage_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> triageBy() {
        return triageBy.asOptional();
    }

    /**
     * The reason of the last triage change, as the member wrote it (scrubbed). The full trail is
     * <code>GET /findings/{identity_id}/events</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> triageReason() {
        return triageReason.asOptional();
    }

    /**
     * The {@code triage_state} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RedTeamTriageState> triageState() {
        return triageState.asOptional();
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
        RedTeamIdentityResponse that = (RedTeamIdentityResponse) o;
        return Objects.equals(absentFromLastCompleteRun, that.absentFromLastCompleteRun)
                && Objects.equals(acceptedUntil, that.acceptedUntil)
                && Objects.equals(fingerprint, that.fingerprint)
                && Objects.equals(firstSeenRunId, that.firstSeenRunId)
                && Objects.equals(id, that.id)
                && Objects.equals(lastOverallSeverity, that.lastOverallSeverity)
                && Objects.equals(lastSeenRunId, that.lastSeenRunId)
                && Objects.equals(lastVerdict, that.lastVerdict)
                && Objects.equals(ownerValidatedAt, that.ownerValidatedAt)
                && Objects.equals(ownerValidatedBy, that.ownerValidatedBy)
                && Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(title, that.title)
                && Objects.equals(triageAt, that.triageAt)
                && Objects.equals(triageBy, that.triageBy)
                && Objects.equals(triageReason, that.triageReason)
                && Objects.equals(triageState, that.triageState)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                absentFromLastCompleteRun,
                acceptedUntil,
                fingerprint,
                firstSeenRunId,
                id,
                lastOverallSeverity,
                lastSeenRunId,
                lastVerdict,
                ownerValidatedAt,
                ownerValidatedBy,
                repositoryId,
                title,
                triageAt,
                triageBy,
                triageReason,
                triageState,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamIdentityResponse{"
                + "absentFromLastCompleteRun="
                + absentFromLastCompleteRun
                + ", acceptedUntil="
                + acceptedUntil
                + ", fingerprint="
                + fingerprint
                + ", firstSeenRunId="
                + firstSeenRunId
                + ", id="
                + id
                + ", lastOverallSeverity="
                + lastOverallSeverity
                + ", lastSeenRunId="
                + lastSeenRunId
                + ", lastVerdict="
                + lastVerdict
                + ", ownerValidatedAt="
                + ownerValidatedAt
                + ", ownerValidatedBy="
                + ownerValidatedBy
                + ", repositoryId="
                + repositoryId
                + ", title="
                + title
                + ", triageAt="
                + triageAt
                + ", triageBy="
                + triageBy
                + ", triageReason="
                + triageReason
                + ", triageState="
                + triageState
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamIdentityResponse}. */
    public static final class Builder {
        private Boolean absentFromLastCompleteRun;
        private JsonField<OffsetDateTime> acceptedUntil = JsonField.missing();
        private String fingerprint;
        private UUID firstSeenRunId;
        private UUID id;
        private JsonField<RedTeamSeverity> lastOverallSeverity = JsonField.missing();
        private UUID lastSeenRunId;
        private Verdict lastVerdict;
        private JsonField<OffsetDateTime> ownerValidatedAt = JsonField.missing();
        private JsonField<UUID> ownerValidatedBy = JsonField.missing();
        private UUID repositoryId;
        private String title;
        private JsonField<OffsetDateTime> triageAt = JsonField.missing();
        private JsonField<UUID> triageBy = JsonField.missing();
        private JsonField<String> triageReason = JsonField.missing();
        private JsonField<RedTeamTriageState> triageState = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The latest complete, unscoped tracked run of the repository did not report this finding.
         * Absence is never "fixed": only a member closes a finding (D9).
         *
         * @param absentFromLastCompleteRun the value
         * @return this builder
         */
        public Builder absentFromLastCompleteRun(Boolean absentFromLastCompleteRun) {
            this.absentFromLastCompleteRun = absentFromLastCompleteRun;
            return this;
        }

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
         * The {@code fingerprint} property.
         *
         * @param fingerprint the value
         * @return this builder
         */
        public Builder fingerprint(String fingerprint) {
            this.fingerprint = fingerprint;
            return this;
        }

        /**
         * The {@code first_seen_run_id} property.
         *
         * @param firstSeenRunId the value
         * @return this builder
         */
        public Builder firstSeenRunId(UUID firstSeenRunId) {
            this.firstSeenRunId = firstSeenRunId;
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
         * The {@code last_overall_severity} property.
         *
         * @param lastOverallSeverity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastOverallSeverity(RedTeamSeverity lastOverallSeverity) {
            this.lastOverallSeverity = JsonField.ofNullable(lastOverallSeverity);
            return this;
        }

        /**
         * The {@code last_seen_run_id} property.
         *
         * @param lastSeenRunId the value
         * @return this builder
         */
        public Builder lastSeenRunId(UUID lastSeenRunId) {
            this.lastSeenRunId = lastSeenRunId;
            return this;
        }

        /**
         * The {@code last_verdict} property.
         *
         * @param lastVerdict the value
         * @return this builder
         */
        public Builder lastVerdict(Verdict lastVerdict) {
            this.lastVerdict = lastVerdict;
            return this;
        }

        /**
         * The {@code owner_validated_at} property.
         *
         * @param ownerValidatedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ownerValidatedAt(OffsetDateTime ownerValidatedAt) {
            this.ownerValidatedAt = JsonField.ofNullable(ownerValidatedAt);
            return this;
        }

        /**
         * A member validated this <code>needs_validation</code> lead by following its plan. The
         * verdict the audit produced is unchanged.
         *
         * @param ownerValidatedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ownerValidatedBy(UUID ownerValidatedBy) {
            this.ownerValidatedBy = JsonField.ofNullable(ownerValidatedBy);
            return this;
        }

        /**
         * The {@code repository_id} property.
         *
         * @param repositoryId the value
         * @return this builder
         */
        public Builder repositoryId(UUID repositoryId) {
            this.repositoryId = repositoryId;
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * The {@code triage_at} property.
         *
         * @param triageAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder triageAt(OffsetDateTime triageAt) {
            this.triageAt = JsonField.ofNullable(triageAt);
            return this;
        }

        /**
         * The {@code triage_by} property.
         *
         * @param triageBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder triageBy(UUID triageBy) {
            this.triageBy = JsonField.ofNullable(triageBy);
            return this;
        }

        /**
         * The reason of the last triage change, as the member wrote it (scrubbed). The full trail
         * is <code>GET /findings/{identity_id}/events</code>.
         *
         * @param triageReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder triageReason(String triageReason) {
            this.triageReason = JsonField.ofNullable(triageReason);
            return this;
        }

        /**
         * The {@code triage_state} property.
         *
         * @param triageState the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder triageState(RedTeamTriageState triageState) {
            this.triageState = JsonField.ofNullable(triageState);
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
         * The {@code RedTeamIdentityResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamIdentityResponse build() {
            Utils.checkRequired(absentFromLastCompleteRun, "absent_from_last_complete_run");
            Utils.checkRequired(fingerprint, "fingerprint");
            Utils.checkRequired(firstSeenRunId, "first_seen_run_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(lastSeenRunId, "last_seen_run_id");
            Utils.checkRequired(lastVerdict, "last_verdict");
            Utils.checkRequired(repositoryId, "repository_id");
            Utils.checkRequired(title, "title");
            return new RedTeamIdentityResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamIdentityResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamIdentityResponse fromJson(String json) {
        return Utils.parse(json, RedTeamIdentityResponse.class);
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
