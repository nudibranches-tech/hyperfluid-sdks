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
public final class PipelineRun {
    @JsonProperty("average_step_duration_millis")
    private Long averageStepDurationMillis;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("failures")
    private Long failures;

    @JsonProperty("files_processed")
    private Long filesProcessed;

    @JsonProperty("files_scanned")
    private Long filesScanned;

    @JsonProperty("heartbeat_lost")
    private Boolean heartbeatLost;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("last_heartbeat_at")
    private OffsetDateTime lastHeartbeatAt;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("pipeline_id")
    private UUID pipelineId;

    @JsonProperty("pod_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> podName = JsonField.missing();

    @JsonProperty("run_duration_millis")
    private Long runDurationMillis;

    @JsonProperty("status")
    private PipelineRunStatus status;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PipelineRun() {}

    private PipelineRun(Builder builder) {
        this.averageStepDurationMillis = builder.averageStepDurationMillis;
        this.createdAt = builder.createdAt;
        this.failures = builder.failures;
        this.filesProcessed = builder.filesProcessed;
        this.filesScanned = builder.filesScanned;
        this.heartbeatLost = builder.heartbeatLost;
        this.id = builder.id;
        this.lastHeartbeatAt = builder.lastHeartbeatAt;
        this.organizationId = builder.organizationId;
        this.pipelineId = builder.pipelineId;
        this.podName = builder.podName;
        this.runDurationMillis = builder.runDurationMillis;
        this.status = builder.status;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PipelineRun}.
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
        builder.averageStepDurationMillis = averageStepDurationMillis;
        builder.createdAt = createdAt;
        builder.failures = failures;
        builder.filesProcessed = filesProcessed;
        builder.filesScanned = filesScanned;
        builder.heartbeatLost = heartbeatLost;
        builder.id = id;
        builder.lastHeartbeatAt = lastHeartbeatAt;
        builder.organizationId = organizationId;
        builder.pipelineId = pipelineId;
        builder.podName = podName;
        builder.runDurationMillis = runDurationMillis;
        builder.status = status;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code average_step_duration_millis} property.
     *
     * @return the value, never null
     */
    public Long averageStepDurationMillis() {
        return Utils.required(averageStepDurationMillis, "average_step_duration_millis");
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
     * The {@code failures} property.
     *
     * @return the value, never null
     */
    public Long failures() {
        return Utils.required(failures, "failures");
    }

    /**
     * The {@code files_processed} property.
     *
     * @return the value, never null
     */
    public Long filesProcessed() {
        return Utils.required(filesProcessed, "files_processed");
    }

    /**
     * The {@code files_scanned} property.
     *
     * @return the value, never null
     */
    public Long filesScanned() {
        return Utils.required(filesScanned, "files_scanned");
    }

    /**
     * The run still says <code>Running</code> but stopped sending heartbeats long enough ago that
     * the console has given its in-flight references to someone else.
     *
     * <p>Nothing ever flips such a row to a terminal status — a pod killed outright simply stops
     * beating — so without this a dead run is indistinguishable from a working one. Computed on
     * read, so it is true of rows written long before this field existed. Always <code>false</code>
     * for a run that is not <code>Running</code>.
     *
     * <p>Optional on the wire: a client built from this spec must still be able to read a console
     * that predates the field, which is the normal state during a rolling deploy, or whenever
     * someone's CLI is newer than their cluster. Absent means "no opinion", which reads the same as
     * <code>false</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> heartbeatLost() {
        return Optional.ofNullable(heartbeatLost);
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
     * The {@code last_heartbeat_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime lastHeartbeatAt() {
        return Utils.required(lastHeartbeatAt, "last_heartbeat_at");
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
     * The {@code pipeline_id} property.
     *
     * @return the value, never null
     */
    public UUID pipelineId() {
        return Utils.required(pipelineId, "pipeline_id");
    }

    /**
     * Name of the pod that executed the run, reported by the executor via the downward API. Scopes
     * the run's log query to that pod's collected stream (ADR-0020); <code>None</code> falls back
     * to the console-written stream.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> podName() {
        return podName.asOptional();
    }

    /**
     * The {@code run_duration_millis} property.
     *
     * @return the value, never null
     */
    public Long runDurationMillis() {
        return Utils.required(runDurationMillis, "run_duration_millis");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public PipelineRunStatus status() {
        return Utils.required(status, "status");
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
        PipelineRun that = (PipelineRun) o;
        return Objects.equals(averageStepDurationMillis, that.averageStepDurationMillis)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(failures, that.failures)
                && Objects.equals(filesProcessed, that.filesProcessed)
                && Objects.equals(filesScanned, that.filesScanned)
                && Objects.equals(heartbeatLost, that.heartbeatLost)
                && Objects.equals(id, that.id)
                && Objects.equals(lastHeartbeatAt, that.lastHeartbeatAt)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(pipelineId, that.pipelineId)
                && Objects.equals(podName, that.podName)
                && Objects.equals(runDurationMillis, that.runDurationMillis)
                && Objects.equals(status, that.status)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                averageStepDurationMillis,
                createdAt,
                failures,
                filesProcessed,
                filesScanned,
                heartbeatLost,
                id,
                lastHeartbeatAt,
                organizationId,
                pipelineId,
                podName,
                runDurationMillis,
                status,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PipelineRun{"
                + "averageStepDurationMillis="
                + averageStepDurationMillis
                + ", createdAt="
                + createdAt
                + ", failures="
                + failures
                + ", filesProcessed="
                + filesProcessed
                + ", filesScanned="
                + filesScanned
                + ", heartbeatLost="
                + heartbeatLost
                + ", id="
                + id
                + ", lastHeartbeatAt="
                + lastHeartbeatAt
                + ", organizationId="
                + organizationId
                + ", pipelineId="
                + pipelineId
                + ", podName="
                + podName
                + ", runDurationMillis="
                + runDurationMillis
                + ", status="
                + status
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PipelineRun}. */
    public static final class Builder {
        private Long averageStepDurationMillis;
        private OffsetDateTime createdAt;
        private Long failures;
        private Long filesProcessed;
        private Long filesScanned;
        private Boolean heartbeatLost;
        private UUID id;
        private OffsetDateTime lastHeartbeatAt;
        private UUID organizationId;
        private UUID pipelineId;
        private JsonField<String> podName = JsonField.missing();
        private Long runDurationMillis;
        private PipelineRunStatus status;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code average_step_duration_millis} property.
         *
         * @param averageStepDurationMillis the value
         * @return this builder
         */
        public Builder averageStepDurationMillis(Long averageStepDurationMillis) {
            this.averageStepDurationMillis = averageStepDurationMillis;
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
         * The {@code failures} property.
         *
         * @param failures the value
         * @return this builder
         */
        public Builder failures(Long failures) {
            this.failures = failures;
            return this;
        }

        /**
         * The {@code files_processed} property.
         *
         * @param filesProcessed the value
         * @return this builder
         */
        public Builder filesProcessed(Long filesProcessed) {
            this.filesProcessed = filesProcessed;
            return this;
        }

        /**
         * The {@code files_scanned} property.
         *
         * @param filesScanned the value
         * @return this builder
         */
        public Builder filesScanned(Long filesScanned) {
            this.filesScanned = filesScanned;
            return this;
        }

        /**
         * The run still says <code>Running</code> but stopped sending heartbeats long enough ago
         * that the console has given its in-flight references to someone else.
         *
         * <p>Nothing ever flips such a row to a terminal status — a pod killed outright simply
         * stops beating — so without this a dead run is indistinguishable from a working one.
         * Computed on read, so it is true of rows written long before this field existed. Always
         * <code>false</code> for a run that is not <code>Running</code>.
         *
         * <p>Optional on the wire: a client built from this spec must still be able to read a
         * console that predates the field, which is the normal state during a rolling deploy, or
         * whenever someone's CLI is newer than their cluster. Absent means "no opinion", which
         * reads the same as <code>false</code>.
         *
         * @param heartbeatLost the value
         * @return this builder
         */
        public Builder heartbeatLost(Boolean heartbeatLost) {
            this.heartbeatLost = heartbeatLost;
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
         * The {@code last_heartbeat_at} property.
         *
         * @param lastHeartbeatAt the value
         * @return this builder
         */
        public Builder lastHeartbeatAt(OffsetDateTime lastHeartbeatAt) {
            this.lastHeartbeatAt = lastHeartbeatAt;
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
         * The {@code pipeline_id} property.
         *
         * @param pipelineId the value
         * @return this builder
         */
        public Builder pipelineId(UUID pipelineId) {
            this.pipelineId = pipelineId;
            return this;
        }

        /**
         * Name of the pod that executed the run, reported by the executor via the downward API.
         * Scopes the run's log query to that pod's collected stream (ADR-0020); <code>None</code>
         * falls back to the console-written stream.
         *
         * @param podName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder podName(String podName) {
            this.podName = JsonField.ofNullable(podName);
            return this;
        }

        /**
         * The {@code run_duration_millis} property.
         *
         * @param runDurationMillis the value
         * @return this builder
         */
        public Builder runDurationMillis(Long runDurationMillis) {
            this.runDurationMillis = runDurationMillis;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(PipelineRunStatus status) {
            this.status = status;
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
         * The {@code PipelineRun}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PipelineRun build() {
            Utils.checkRequired(averageStepDurationMillis, "average_step_duration_millis");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(failures, "failures");
            Utils.checkRequired(filesProcessed, "files_processed");
            Utils.checkRequired(filesScanned, "files_scanned");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(lastHeartbeatAt, "last_heartbeat_at");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(pipelineId, "pipeline_id");
            Utils.checkRequired(runDurationMillis, "run_duration_millis");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(updatedAt, "updated_at");
            return new PipelineRun(this);
        }
    }

    /**
     * Parse {@code json} as {@code PipelineRun}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PipelineRun fromJson(String json) {
        return Utils.parse(json, PipelineRun.class);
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
