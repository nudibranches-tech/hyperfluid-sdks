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
 * One run, as <code>red_team:read</code> sees it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RedTeamRunResponse {
    @JsonProperty("activity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RedTeamRunActivityResponse> activity = JsonField.missing();

    @JsonProperty("agents_spent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> agentsSpent = JsonField.missing();

    @JsonProperty("budget_requested")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> budgetRequested = JsonField.missing();

    @JsonProperty("budget_resolved")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> budgetResolved = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("deadline_at")
    private OffsetDateTime deadlineAt;

    @JsonProperty("failure_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RedTeamRunFailure> failureReason = JsonField.missing();

    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("image_resolved")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> imageResolved = JsonField.missing();

    @JsonProperty("incomplete_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RedTeamIncompleteReason> incompleteReason = JsonField.missing();

    @JsonProperty("key_revoked")
    private Boolean keyRevoked;

    @JsonProperty("lineage")
    private RedTeamLineage lineage;

    @JsonProperty("model_requested")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> modelRequested = JsonField.missing();

    @JsonProperty("model_resolved")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> modelResolved = JsonField.missing();

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("prior_context")
    private RedTeamPriorContext priorContext;

    @JsonProperty("profile")
    private RedTeamProfile profile;

    @JsonProperty("progress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RedTeamRunProgressResponse> progress = JsonField.missing();

    @JsonProperty("ref")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ref = JsonField.missing();

    @JsonProperty("repository_id")
    private UUID repositoryId;

    @JsonProperty("requested_by")
    private UUID requestedBy;

    @JsonProperty("requested_by_kind")
    private RedTeamPrincipalKind requestedByKind;

    @JsonProperty("scope_diff_base")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scopeDiffBase = JsonField.missing();

    @JsonProperty("scope_paths")
    private List<String> scopePaths;

    @JsonProperty("skill_commit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> skillCommit = JsonField.missing();

    @JsonProperty("skill_commit_mismatch")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> skillCommitMismatch = JsonField.missing();

    @JsonProperty("source_commit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sourceCommit = JsonField.missing();

    @JsonProperty("started_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> startedAt = JsonField.missing();

    @JsonProperty("status")
    private RedTeamRunState status;

    @JsonProperty("summary")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RedTeamRunSummary> summary = JsonField.missing();

    @JsonProperty("trigger")
    private RedTeamRunTrigger trigger;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RedTeamRunResponse() {}

    private RedTeamRunResponse(Builder builder) {
        this.activity = builder.activity;
        this.agentsSpent = builder.agentsSpent;
        this.budgetRequested = builder.budgetRequested;
        this.budgetResolved = builder.budgetResolved;
        this.createdAt = builder.createdAt;
        this.deadlineAt = builder.deadlineAt;
        this.failureReason = builder.failureReason;
        this.finishedAt = builder.finishedAt;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.imageResolved = builder.imageResolved;
        this.incompleteReason = builder.incompleteReason;
        this.keyRevoked = builder.keyRevoked;
        this.lineage = builder.lineage;
        this.modelRequested = builder.modelRequested;
        this.modelResolved = builder.modelResolved;
        this.organizationId = builder.organizationId;
        this.priorContext = builder.priorContext;
        this.profile = builder.profile;
        this.progress = builder.progress;
        this.ref = builder.ref;
        this.repositoryId = builder.repositoryId;
        this.requestedBy = builder.requestedBy;
        this.requestedByKind = builder.requestedByKind;
        this.scopeDiffBase = builder.scopeDiffBase;
        this.scopePaths = Utils.copyList(builder.scopePaths);
        this.skillCommit = builder.skillCommit;
        this.skillCommitMismatch = builder.skillCommitMismatch;
        this.sourceCommit = builder.sourceCommit;
        this.startedAt = builder.startedAt;
        this.status = builder.status;
        this.summary = builder.summary;
        this.trigger = builder.trigger;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RedTeamRunResponse}.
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
        builder.activity = activity;
        builder.agentsSpent = agentsSpent;
        builder.budgetRequested = budgetRequested;
        builder.budgetResolved = budgetResolved;
        builder.createdAt = createdAt;
        builder.deadlineAt = deadlineAt;
        builder.failureReason = failureReason;
        builder.finishedAt = finishedAt;
        builder.harborId = harborId;
        builder.id = id;
        builder.imageResolved = imageResolved;
        builder.incompleteReason = incompleteReason;
        builder.keyRevoked = keyRevoked;
        builder.lineage = lineage;
        builder.modelRequested = modelRequested;
        builder.modelResolved = modelResolved;
        builder.organizationId = organizationId;
        builder.priorContext = priorContext;
        builder.profile = profile;
        builder.progress = progress;
        builder.ref = ref;
        builder.repositoryId = repositoryId;
        builder.requestedBy = requestedBy;
        builder.requestedByKind = requestedByKind;
        builder.scopeDiffBase = scopeDiffBase;
        builder.scopePaths = Utils.mutableList(scopePaths);
        builder.skillCommit = skillCommit;
        builder.skillCommitMismatch = skillCommitMismatch;
        builder.sourceCommit = sourceCommit;
        builder.startedAt = startedAt;
        builder.status = status;
        builder.summary = summary;
        builder.trigger = trigger;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code activity} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RedTeamRunActivityResponse> activity() {
        return activity.asOptional();
    }

    /**
     * The {@code agents_spent} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> agentsSpent() {
        return agentsSpent.asOptional();
    }

    /**
     * The {@code budget_requested} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> budgetRequested() {
        return budgetRequested.asOptional();
    }

    /**
     * The {@code budget_resolved} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> budgetResolved() {
        return budgetResolved.asOptional();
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
     * The {@code deadline_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime deadlineAt() {
        return Utils.required(deadlineAt, "deadline_at");
    }

    /**
     * The {@code failure_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RedTeamRunFailure> failureReason() {
        return failureReason.asOptional();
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
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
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
     * The {@code image_resolved} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imageResolved() {
        return imageResolved.asOptional();
    }

    /**
     * The {@code incomplete_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RedTeamIncompleteReason> incompleteReason() {
        return incompleteReason.asOptional();
    }

    /**
     * The {@code key_revoked} property.
     *
     * @return the value, never null
     */
    public Boolean keyRevoked() {
        return Utils.required(keyRevoked, "key_revoked");
    }

    /**
     * The {@code lineage} property.
     *
     * @return the value, never null
     */
    public RedTeamLineage lineage() {
        return Utils.required(lineage, "lineage");
    }

    /**
     * The {@code model_requested} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> modelRequested() {
        return modelRequested.asOptional();
    }

    /**
     * The {@code model_resolved} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> modelResolved() {
        return modelResolved.asOptional();
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code prior_context} property.
     *
     * @return the value, never null
     */
    public RedTeamPriorContext priorContext() {
        return Utils.required(priorContext, "prior_context");
    }

    /**
     * The {@code profile} property.
     *
     * @return the value, never null
     */
    public RedTeamProfile profile() {
        return Utils.required(profile, "profile");
    }

    /**
     * The {@code progress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RedTeamRunProgressResponse> progress() {
        return progress.asOptional();
    }

    /**
     * Absent: the repository's tracked ref.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ref() {
        return ref.asOptional();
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
     * The {@code requested_by} property.
     *
     * @return the value, never null
     */
    public UUID requestedBy() {
        return Utils.required(requestedBy, "requested_by");
    }

    /**
     * The {@code requested_by_kind} property.
     *
     * @return the value, never null
     */
    public RedTeamPrincipalKind requestedByKind() {
        return Utils.required(requestedByKind, "requested_by_kind");
    }

    /**
     * The {@code scope_diff_base} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> scopeDiffBase() {
        return scopeDiffBase.asOptional();
    }

    /**
     * Empty on a re-test: its scope is the file paths of a finding record, which only <code>
     * red_team:findings_read</code> reads.
     *
     * @return the value, never null
     */
    public List<String> scopePaths() {
        return Utils.required(scopePaths, "scope_paths");
    }

    /**
     * The {@code skill_commit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> skillCommit() {
        return skillCommit.asOptional();
    }

    /**
     * The {@code skill_commit_mismatch} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> skillCommitMismatch() {
        return skillCommitMismatch.asOptional();
    }

    /**
     * The commit the clone step reported (hex).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sourceCommit() {
        return sourceCommit.asOptional();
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
    public RedTeamRunState status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code summary} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RedTeamRunSummary> summary() {
        return summary.asOptional();
    }

    /**
     * The {@code trigger} property.
     *
     * @return the value, never null
     */
    public RedTeamRunTrigger trigger() {
        return Utils.required(trigger, "trigger");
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
        RedTeamRunResponse that = (RedTeamRunResponse) o;
        return Objects.equals(activity, that.activity)
                && Objects.equals(agentsSpent, that.agentsSpent)
                && Objects.equals(budgetRequested, that.budgetRequested)
                && Objects.equals(budgetResolved, that.budgetResolved)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(deadlineAt, that.deadlineAt)
                && Objects.equals(failureReason, that.failureReason)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(imageResolved, that.imageResolved)
                && Objects.equals(incompleteReason, that.incompleteReason)
                && Objects.equals(keyRevoked, that.keyRevoked)
                && Objects.equals(lineage, that.lineage)
                && Objects.equals(modelRequested, that.modelRequested)
                && Objects.equals(modelResolved, that.modelResolved)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(priorContext, that.priorContext)
                && Objects.equals(profile, that.profile)
                && Objects.equals(progress, that.progress)
                && Objects.equals(ref, that.ref)
                && Objects.equals(repositoryId, that.repositoryId)
                && Objects.equals(requestedBy, that.requestedBy)
                && Objects.equals(requestedByKind, that.requestedByKind)
                && Objects.equals(scopeDiffBase, that.scopeDiffBase)
                && Objects.equals(scopePaths, that.scopePaths)
                && Objects.equals(skillCommit, that.skillCommit)
                && Objects.equals(skillCommitMismatch, that.skillCommitMismatch)
                && Objects.equals(sourceCommit, that.sourceCommit)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(status, that.status)
                && Objects.equals(summary, that.summary)
                && Objects.equals(trigger, that.trigger)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activity,
                agentsSpent,
                budgetRequested,
                budgetResolved,
                createdAt,
                deadlineAt,
                failureReason,
                finishedAt,
                harborId,
                id,
                imageResolved,
                incompleteReason,
                keyRevoked,
                lineage,
                modelRequested,
                modelResolved,
                organizationId,
                priorContext,
                profile,
                progress,
                ref,
                repositoryId,
                requestedBy,
                requestedByKind,
                scopeDiffBase,
                scopePaths,
                skillCommit,
                skillCommitMismatch,
                sourceCommit,
                startedAt,
                status,
                summary,
                trigger,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RedTeamRunResponse{"
                + "activity="
                + activity
                + ", agentsSpent="
                + agentsSpent
                + ", budgetRequested="
                + budgetRequested
                + ", budgetResolved="
                + budgetResolved
                + ", createdAt="
                + createdAt
                + ", deadlineAt="
                + deadlineAt
                + ", failureReason="
                + failureReason
                + ", finishedAt="
                + finishedAt
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", imageResolved="
                + imageResolved
                + ", incompleteReason="
                + incompleteReason
                + ", keyRevoked="
                + keyRevoked
                + ", lineage="
                + lineage
                + ", modelRequested="
                + modelRequested
                + ", modelResolved="
                + modelResolved
                + ", organizationId="
                + organizationId
                + ", priorContext="
                + priorContext
                + ", profile="
                + profile
                + ", progress="
                + progress
                + ", ref="
                + ref
                + ", repositoryId="
                + repositoryId
                + ", requestedBy="
                + requestedBy
                + ", requestedByKind="
                + requestedByKind
                + ", scopeDiffBase="
                + scopeDiffBase
                + ", scopePaths="
                + scopePaths
                + ", skillCommit="
                + skillCommit
                + ", skillCommitMismatch="
                + skillCommitMismatch
                + ", sourceCommit="
                + sourceCommit
                + ", startedAt="
                + startedAt
                + ", status="
                + status
                + ", summary="
                + summary
                + ", trigger="
                + trigger
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RedTeamRunResponse}. */
    public static final class Builder {
        private JsonField<RedTeamRunActivityResponse> activity = JsonField.missing();
        private JsonField<Integer> agentsSpent = JsonField.missing();
        private JsonField<Integer> budgetRequested = JsonField.missing();
        private JsonField<Integer> budgetResolved = JsonField.missing();
        private OffsetDateTime createdAt;
        private OffsetDateTime deadlineAt;
        private JsonField<RedTeamRunFailure> failureReason = JsonField.missing();
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private UUID harborId;
        private UUID id;
        private JsonField<String> imageResolved = JsonField.missing();
        private JsonField<RedTeamIncompleteReason> incompleteReason = JsonField.missing();
        private Boolean keyRevoked;
        private RedTeamLineage lineage;
        private JsonField<String> modelRequested = JsonField.missing();
        private JsonField<String> modelResolved = JsonField.missing();
        private UUID organizationId;
        private RedTeamPriorContext priorContext;
        private RedTeamProfile profile;
        private JsonField<RedTeamRunProgressResponse> progress = JsonField.missing();
        private JsonField<String> ref = JsonField.missing();
        private UUID repositoryId;
        private UUID requestedBy;
        private RedTeamPrincipalKind requestedByKind;
        private JsonField<String> scopeDiffBase = JsonField.missing();
        private List<String> scopePaths;
        private JsonField<String> skillCommit = JsonField.missing();
        private JsonField<Boolean> skillCommitMismatch = JsonField.missing();
        private JsonField<String> sourceCommit = JsonField.missing();
        private JsonField<OffsetDateTime> startedAt = JsonField.missing();
        private RedTeamRunState status;
        private JsonField<RedTeamRunSummary> summary = JsonField.missing();
        private RedTeamRunTrigger trigger;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code activity} property.
         *
         * @param activity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder activity(RedTeamRunActivityResponse activity) {
            this.activity = JsonField.ofNullable(activity);
            return this;
        }

        /**
         * The {@code agents_spent} property.
         *
         * @param agentsSpent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder agentsSpent(Integer agentsSpent) {
            this.agentsSpent = JsonField.ofNullable(agentsSpent);
            return this;
        }

        /**
         * The {@code budget_requested} property.
         *
         * @param budgetRequested the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder budgetRequested(Integer budgetRequested) {
            this.budgetRequested = JsonField.ofNullable(budgetRequested);
            return this;
        }

        /**
         * The {@code budget_resolved} property.
         *
         * @param budgetResolved the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder budgetResolved(Integer budgetResolved) {
            this.budgetResolved = JsonField.ofNullable(budgetResolved);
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
         * The {@code deadline_at} property.
         *
         * @param deadlineAt the value
         * @return this builder
         */
        public Builder deadlineAt(OffsetDateTime deadlineAt) {
            this.deadlineAt = deadlineAt;
            return this;
        }

        /**
         * The {@code failure_reason} property.
         *
         * @param failureReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder failureReason(RedTeamRunFailure failureReason) {
            this.failureReason = JsonField.ofNullable(failureReason);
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
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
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
         * The {@code image_resolved} property.
         *
         * @param imageResolved the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageResolved(String imageResolved) {
            this.imageResolved = JsonField.ofNullable(imageResolved);
            return this;
        }

        /**
         * The {@code incomplete_reason} property.
         *
         * @param incompleteReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder incompleteReason(RedTeamIncompleteReason incompleteReason) {
            this.incompleteReason = JsonField.ofNullable(incompleteReason);
            return this;
        }

        /**
         * The {@code key_revoked} property.
         *
         * @param keyRevoked the value
         * @return this builder
         */
        public Builder keyRevoked(Boolean keyRevoked) {
            this.keyRevoked = keyRevoked;
            return this;
        }

        /**
         * The {@code lineage} property.
         *
         * @param lineage the value
         * @return this builder
         */
        public Builder lineage(RedTeamLineage lineage) {
            this.lineage = lineage;
            return this;
        }

        /**
         * The {@code model_requested} property.
         *
         * @param modelRequested the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder modelRequested(String modelRequested) {
            this.modelRequested = JsonField.ofNullable(modelRequested);
            return this;
        }

        /**
         * The {@code model_resolved} property.
         *
         * @param modelResolved the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder modelResolved(String modelResolved) {
            this.modelResolved = JsonField.ofNullable(modelResolved);
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code prior_context} property.
         *
         * @param priorContext the value
         * @return this builder
         */
        public Builder priorContext(RedTeamPriorContext priorContext) {
            this.priorContext = priorContext;
            return this;
        }

        /**
         * The {@code profile} property.
         *
         * @param profile the value
         * @return this builder
         */
        public Builder profile(RedTeamProfile profile) {
            this.profile = profile;
            return this;
        }

        /**
         * The {@code progress} property.
         *
         * @param progress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder progress(RedTeamRunProgressResponse progress) {
            this.progress = JsonField.ofNullable(progress);
            return this;
        }

        /**
         * Absent: the repository's tracked ref.
         *
         * @param ref the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ref(String ref) {
            this.ref = JsonField.ofNullable(ref);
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
         * The {@code requested_by} property.
         *
         * @param requestedBy the value
         * @return this builder
         */
        public Builder requestedBy(UUID requestedBy) {
            this.requestedBy = requestedBy;
            return this;
        }

        /**
         * The {@code requested_by_kind} property.
         *
         * @param requestedByKind the value
         * @return this builder
         */
        public Builder requestedByKind(RedTeamPrincipalKind requestedByKind) {
            this.requestedByKind = requestedByKind;
            return this;
        }

        /**
         * The {@code scope_diff_base} property.
         *
         * @param scopeDiffBase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scopeDiffBase(String scopeDiffBase) {
            this.scopeDiffBase = JsonField.ofNullable(scopeDiffBase);
            return this;
        }

        /**
         * Empty on a re-test: its scope is the file paths of a finding record, which only <code>
         * red_team:findings_read</code> reads.
         *
         * @param scopePaths the value
         * @return this builder
         */
        public Builder scopePaths(List<String> scopePaths) {
            this.scopePaths = Utils.mutableList(scopePaths);
            return this;
        }

        /**
         * Adds an item to {@code scope_paths}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScopePathsItem(String item) {
            if (this.scopePaths == null) {
                this.scopePaths = new ArrayList<>();
            }
            this.scopePaths.add(item);
            return this;
        }

        /**
         * The {@code skill_commit} property.
         *
         * @param skillCommit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder skillCommit(String skillCommit) {
            this.skillCommit = JsonField.ofNullable(skillCommit);
            return this;
        }

        /**
         * The {@code skill_commit_mismatch} property.
         *
         * @param skillCommitMismatch the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder skillCommitMismatch(Boolean skillCommitMismatch) {
            this.skillCommitMismatch = JsonField.ofNullable(skillCommitMismatch);
            return this;
        }

        /**
         * The commit the clone step reported (hex).
         *
         * @param sourceCommit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sourceCommit(String sourceCommit) {
            this.sourceCommit = JsonField.ofNullable(sourceCommit);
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
        public Builder status(RedTeamRunState status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code summary} property.
         *
         * @param summary the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder summary(RedTeamRunSummary summary) {
            this.summary = JsonField.ofNullable(summary);
            return this;
        }

        /**
         * The {@code trigger} property.
         *
         * @param trigger the value
         * @return this builder
         */
        public Builder trigger(RedTeamRunTrigger trigger) {
            this.trigger = trigger;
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
         * The {@code RedTeamRunResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RedTeamRunResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(deadlineAt, "deadline_at");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(keyRevoked, "key_revoked");
            Utils.checkRequired(lineage, "lineage");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(priorContext, "prior_context");
            Utils.checkRequired(profile, "profile");
            Utils.checkRequired(repositoryId, "repository_id");
            Utils.checkRequired(requestedBy, "requested_by");
            Utils.checkRequired(requestedByKind, "requested_by_kind");
            Utils.checkRequired(scopePaths, "scope_paths");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(trigger, "trigger");
            return new RedTeamRunResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RedTeamRunResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RedTeamRunResponse fromJson(String json) {
        return Utils.parse(json, RedTeamRunResponse.class);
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
