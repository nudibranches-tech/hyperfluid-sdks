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
 * A run's DB row plus the fields only the CR carries: the spec's pipeline-execution parameters
 * (never mirrored to the DB) and the status fields the operator writes as the head progresses (read
 * straight off the CR here for the freshest value, ahead of the internal API's next call).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class NextflowRunDetailResponse {
    @JsonProperty("cleanup")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> cleanup = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("exit_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> exitCode = JsonField.missing();

    @JsonProperty("finished_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> finishedAt = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("head_job")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> headJob = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("launch_root")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> launchRoot = JsonField.missing();

    @JsonProperty("launched_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> launchedBy = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("nextflow_id")
    private UUID nextflowId;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("params")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> params = JsonField.missing();

    @JsonProperty("pipeline")
    private String pipeline;

    @JsonProperty("profiles")
    private List<String> profiles;

    @JsonProperty("resume_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resumeFrom = JsonField.missing();

    @JsonProperty("revision")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> revision = JsonField.missing();

    @JsonProperty("session_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> sessionId = JsonField.missing();

    @JsonProperty("started_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> startedAt = JsonField.missing();

    @JsonProperty("status")
    private String status;

    @JsonProperty("timeout_minutes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> timeoutMinutes = JsonField.missing();

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NextflowRunDetailResponse() {}

    private NextflowRunDetailResponse(Builder builder) {
        this.cleanup = builder.cleanup;
        this.createdAt = builder.createdAt;
        this.exitCode = builder.exitCode;
        this.finishedAt = builder.finishedAt;
        this.harborId = builder.harborId;
        this.headJob = builder.headJob;
        this.id = builder.id;
        this.launchRoot = builder.launchRoot;
        this.launchedBy = builder.launchedBy;
        this.message = builder.message;
        this.name = builder.name;
        this.nextflowId = builder.nextflowId;
        this.organizationId = builder.organizationId;
        this.params = builder.params;
        this.pipeline = builder.pipeline;
        this.profiles = Utils.copyList(builder.profiles);
        this.resumeFrom = builder.resumeFrom;
        this.revision = builder.revision;
        this.sessionId = builder.sessionId;
        this.startedAt = builder.startedAt;
        this.status = builder.status;
        this.timeoutMinutes = builder.timeoutMinutes;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NextflowRunDetailResponse}.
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
        builder.cleanup = cleanup;
        builder.createdAt = createdAt;
        builder.exitCode = exitCode;
        builder.finishedAt = finishedAt;
        builder.harborId = harborId;
        builder.headJob = headJob;
        builder.id = id;
        builder.launchRoot = launchRoot;
        builder.launchedBy = launchedBy;
        builder.message = message;
        builder.name = name;
        builder.nextflowId = nextflowId;
        builder.organizationId = organizationId;
        builder.params = params;
        builder.pipeline = pipeline;
        builder.profiles = Utils.mutableList(profiles);
        builder.resumeFrom = resumeFrom;
        builder.revision = revision;
        builder.sessionId = sessionId;
        builder.startedAt = startedAt;
        builder.status = status;
        builder.timeoutMinutes = timeoutMinutes;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Delete intermediate work files on success (CR-only).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> cleanup() {
        return cleanup.asOptional();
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
     * The {@code exit_code} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> exitCode() {
        return exitCode.asOptional();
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
     * Head Job name.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> headJob() {
        return headJob.asOptional();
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
     * Root of the resume chain: the run whose launch directory this run uses.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> launchRoot() {
        return launchRoot.asOptional();
    }

    /**
     * The {@code launched_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> launchedBy() {
        return launchedBy.asOptional();
    }

    /**
     * The {@code message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code nextflow_id} property.
     *
     * @return the value, never null
     */
    public UUID nextflowId() {
        return Utils.required(nextflowId, "nextflow_id");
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
     * Pipeline parameters as a JSON object (CR-only, not mirrored to the DB).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> params() {
        return params.asOptional();
    }

    /**
     * The {@code pipeline} property.
     *
     * @return the value, never null
     */
    public String pipeline() {
        return Utils.required(pipeline, "pipeline");
    }

    /**
     * The {@code profiles} property.
     *
     * @return the value, never null
     */
    public List<String> profiles() {
        return Utils.required(profiles, "profiles");
    }

    /**
     * The {@code resume_from} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resumeFrom() {
        return resumeFrom.asOptional();
    }

    /**
     * The {@code revision} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> revision() {
        return revision.asOptional();
    }

    /**
     * The {@code session_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> sessionId() {
        return sessionId.asOptional();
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
    public String status() {
        return Utils.required(status, "status");
    }

    /**
     * Wall-clock ceiling of the head, in minutes (CR-only).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> timeoutMinutes() {
        return timeoutMinutes.asOptional();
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
        NextflowRunDetailResponse that = (NextflowRunDetailResponse) o;
        return Objects.equals(cleanup, that.cleanup)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(exitCode, that.exitCode)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(headJob, that.headJob)
                && Objects.equals(id, that.id)
                && Objects.equals(launchRoot, that.launchRoot)
                && Objects.equals(launchedBy, that.launchedBy)
                && Objects.equals(message, that.message)
                && Objects.equals(name, that.name)
                && Objects.equals(nextflowId, that.nextflowId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(params, that.params)
                && Objects.equals(pipeline, that.pipeline)
                && Objects.equals(profiles, that.profiles)
                && Objects.equals(resumeFrom, that.resumeFrom)
                && Objects.equals(revision, that.revision)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(status, that.status)
                && Objects.equals(timeoutMinutes, that.timeoutMinutes)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cleanup,
                createdAt,
                exitCode,
                finishedAt,
                harborId,
                headJob,
                id,
                launchRoot,
                launchedBy,
                message,
                name,
                nextflowId,
                organizationId,
                params,
                pipeline,
                profiles,
                resumeFrom,
                revision,
                sessionId,
                startedAt,
                status,
                timeoutMinutes,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "NextflowRunDetailResponse{"
                + "cleanup="
                + cleanup
                + ", createdAt="
                + createdAt
                + ", exitCode="
                + exitCode
                + ", finishedAt="
                + finishedAt
                + ", harborId="
                + harborId
                + ", headJob="
                + headJob
                + ", id="
                + id
                + ", launchRoot="
                + launchRoot
                + ", launchedBy="
                + launchedBy
                + ", message="
                + message
                + ", name="
                + name
                + ", nextflowId="
                + nextflowId
                + ", organizationId="
                + organizationId
                + ", params="
                + params
                + ", pipeline="
                + pipeline
                + ", profiles="
                + profiles
                + ", resumeFrom="
                + resumeFrom
                + ", revision="
                + revision
                + ", sessionId="
                + sessionId
                + ", startedAt="
                + startedAt
                + ", status="
                + status
                + ", timeoutMinutes="
                + timeoutMinutes
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NextflowRunDetailResponse}. */
    public static final class Builder {
        private JsonField<Boolean> cleanup = JsonField.missing();
        private OffsetDateTime createdAt;
        private JsonField<Integer> exitCode = JsonField.missing();
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private UUID harborId;
        private JsonField<String> headJob = JsonField.missing();
        private UUID id;
        private JsonField<String> launchRoot = JsonField.missing();
        private JsonField<String> launchedBy = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private String name;
        private UUID nextflowId;
        private UUID organizationId;
        private JsonField<String> params = JsonField.missing();
        private String pipeline;
        private List<String> profiles;
        private JsonField<String> resumeFrom = JsonField.missing();
        private JsonField<String> revision = JsonField.missing();
        private JsonField<String> sessionId = JsonField.missing();
        private JsonField<OffsetDateTime> startedAt = JsonField.missing();
        private String status;
        private JsonField<Integer> timeoutMinutes = JsonField.missing();
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Delete intermediate work files on success (CR-only).
         *
         * @param cleanup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cleanup(Boolean cleanup) {
            this.cleanup = JsonField.ofNullable(cleanup);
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
         * The {@code exit_code} property.
         *
         * @param exitCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder exitCode(Integer exitCode) {
            this.exitCode = JsonField.ofNullable(exitCode);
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
         * Head Job name.
         *
         * @param headJob the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder headJob(String headJob) {
            this.headJob = JsonField.ofNullable(headJob);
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
         * Root of the resume chain: the run whose launch directory this run uses.
         *
         * @param launchRoot the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder launchRoot(String launchRoot) {
            this.launchRoot = JsonField.ofNullable(launchRoot);
            return this;
        }

        /**
         * The {@code launched_by} property.
         *
         * @param launchedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder launchedBy(String launchedBy) {
            this.launchedBy = JsonField.ofNullable(launchedBy);
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code nextflow_id} property.
         *
         * @param nextflowId the value
         * @return this builder
         */
        public Builder nextflowId(UUID nextflowId) {
            this.nextflowId = nextflowId;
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
         * Pipeline parameters as a JSON object (CR-only, not mirrored to the DB).
         *
         * @param params the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder params(String params) {
            this.params = JsonField.ofNullable(params);
            return this;
        }

        /**
         * The {@code pipeline} property.
         *
         * @param pipeline the value
         * @return this builder
         */
        public Builder pipeline(String pipeline) {
            this.pipeline = pipeline;
            return this;
        }

        /**
         * The {@code profiles} property.
         *
         * @param profiles the value
         * @return this builder
         */
        public Builder profiles(List<String> profiles) {
            this.profiles = Utils.mutableList(profiles);
            return this;
        }

        /**
         * Adds an item to {@code profiles}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addProfilesItem(String item) {
            if (this.profiles == null) {
                this.profiles = new ArrayList<>();
            }
            this.profiles.add(item);
            return this;
        }

        /**
         * The {@code resume_from} property.
         *
         * @param resumeFrom the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resumeFrom(String resumeFrom) {
            this.resumeFrom = JsonField.ofNullable(resumeFrom);
            return this;
        }

        /**
         * The {@code revision} property.
         *
         * @param revision the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder revision(String revision) {
            this.revision = JsonField.ofNullable(revision);
            return this;
        }

        /**
         * The {@code session_id} property.
         *
         * @param sessionId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = JsonField.ofNullable(sessionId);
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
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * Wall-clock ceiling of the head, in minutes (CR-only).
         *
         * @param timeoutMinutes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder timeoutMinutes(Integer timeoutMinutes) {
            this.timeoutMinutes = JsonField.ofNullable(timeoutMinutes);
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
         * The {@code NextflowRunDetailResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NextflowRunDetailResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(nextflowId, "nextflow_id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(pipeline, "pipeline");
            Utils.checkRequired(profiles, "profiles");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(updatedAt, "updated_at");
            return new NextflowRunDetailResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code NextflowRunDetailResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NextflowRunDetailResponse fromJson(String json) {
        return Utils.parse(json, NextflowRunDetailResponse.class);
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
