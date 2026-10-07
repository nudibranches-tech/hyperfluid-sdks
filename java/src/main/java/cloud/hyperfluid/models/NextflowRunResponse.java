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
public final class NextflowRunResponse {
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

    @JsonProperty("id")
    private UUID id;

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

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NextflowRunResponse() {}

    private NextflowRunResponse(Builder builder) {
        this.createdAt = builder.createdAt;
        this.exitCode = builder.exitCode;
        this.finishedAt = builder.finishedAt;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.launchedBy = builder.launchedBy;
        this.message = builder.message;
        this.name = builder.name;
        this.nextflowId = builder.nextflowId;
        this.organizationId = builder.organizationId;
        this.pipeline = builder.pipeline;
        this.profiles = Utils.copyList(builder.profiles);
        this.resumeFrom = builder.resumeFrom;
        this.revision = builder.revision;
        this.sessionId = builder.sessionId;
        this.startedAt = builder.startedAt;
        this.status = builder.status;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NextflowRunResponse}.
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
        builder.exitCode = exitCode;
        builder.finishedAt = finishedAt;
        builder.harborId = harborId;
        builder.id = id;
        builder.launchedBy = launchedBy;
        builder.message = message;
        builder.name = name;
        builder.nextflowId = nextflowId;
        builder.organizationId = organizationId;
        builder.pipeline = pipeline;
        builder.profiles = Utils.mutableList(profiles);
        builder.resumeFrom = resumeFrom;
        builder.revision = revision;
        builder.sessionId = sessionId;
        builder.startedAt = startedAt;
        builder.status = status;
        builder.updatedAt = updatedAt;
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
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
        NextflowRunResponse that = (NextflowRunResponse) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(exitCode, that.exitCode)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(launchedBy, that.launchedBy)
                && Objects.equals(message, that.message)
                && Objects.equals(name, that.name)
                && Objects.equals(nextflowId, that.nextflowId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(pipeline, that.pipeline)
                && Objects.equals(profiles, that.profiles)
                && Objects.equals(resumeFrom, that.resumeFrom)
                && Objects.equals(revision, that.revision)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(status, that.status)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                exitCode,
                finishedAt,
                harborId,
                id,
                launchedBy,
                message,
                name,
                nextflowId,
                organizationId,
                pipeline,
                profiles,
                resumeFrom,
                revision,
                sessionId,
                startedAt,
                status,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "NextflowRunResponse{"
                + "createdAt="
                + createdAt
                + ", exitCode="
                + exitCode
                + ", finishedAt="
                + finishedAt
                + ", harborId="
                + harborId
                + ", id="
                + id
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
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NextflowRunResponse}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private JsonField<Integer> exitCode = JsonField.missing();
        private JsonField<OffsetDateTime> finishedAt = JsonField.missing();
        private UUID harborId;
        private UUID id;
        private JsonField<String> launchedBy = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private String name;
        private UUID nextflowId;
        private UUID organizationId;
        private String pipeline;
        private List<String> profiles;
        private JsonField<String> resumeFrom = JsonField.missing();
        private JsonField<String> revision = JsonField.missing();
        private JsonField<String> sessionId = JsonField.missing();
        private JsonField<OffsetDateTime> startedAt = JsonField.missing();
        private String status;
        private OffsetDateTime updatedAt;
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
         * The {@code NextflowRunResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NextflowRunResponse build() {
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
            return new NextflowRunResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code NextflowRunResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NextflowRunResponse fromJson(String json) {
        return Utils.parse(json, NextflowRunResponse.class);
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
