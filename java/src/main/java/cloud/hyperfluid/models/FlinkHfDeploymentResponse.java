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
public final class FlinkHfDeploymentResponse {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("created_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> createdBy = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("job_state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> jobState = JsonField.missing();

    @JsonProperty("last_checkpoint_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lastCheckpointAt = JsonField.missing();

    @JsonProperty("last_savepoint_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastSavepointPath = JsonField.missing();

    @JsonProperty("lifecycle_state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lifecycleState = JsonField.missing();

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("mode")
    private FlinkDeploymentModeDto mode;

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("phase")
    private String phase;

    @JsonProperty("ram_mib")
    private Long ramMib;

    @JsonProperty("spec")
    private Map<String, Object> spec;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("vcpu_millis")
    private Long vcpuMillis;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FlinkHfDeploymentResponse() {}

    private FlinkHfDeploymentResponse(Builder builder) {
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.jobState = builder.jobState;
        this.lastCheckpointAt = builder.lastCheckpointAt;
        this.lastSavepointPath = builder.lastSavepointPath;
        this.lifecycleState = builder.lifecycleState;
        this.message = builder.message;
        this.mode = builder.mode;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.phase = builder.phase;
        this.ramMib = builder.ramMib;
        this.spec = Utils.copyMap(builder.spec);
        this.updatedAt = builder.updatedAt;
        this.vcpuMillis = builder.vcpuMillis;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FlinkHfDeploymentResponse}.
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
        builder.createdBy = createdBy;
        builder.harborId = harborId;
        builder.id = id;
        builder.jobState = jobState;
        builder.lastCheckpointAt = lastCheckpointAt;
        builder.lastSavepointPath = lastSavepointPath;
        builder.lifecycleState = lifecycleState;
        builder.message = message;
        builder.mode = mode;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.phase = phase;
        builder.ramMib = ramMib;
        builder.spec = Utils.mutableMap(spec);
        builder.updatedAt = updatedAt;
        builder.vcpuMillis = vcpuMillis;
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
     * The {@code created_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> createdBy() {
        return createdBy.asOptional();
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
     * The {@code job_state} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> jobState() {
        return jobState.asOptional();
    }

    /**
     * The {@code last_checkpoint_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lastCheckpointAt() {
        return lastCheckpointAt.asOptional();
    }

    /**
     * The {@code last_savepoint_path} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastSavepointPath() {
        return lastSavepointPath.asOptional();
    }

    /**
     * The {@code lifecycle_state} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lifecycleState() {
        return lifecycleState.asOptional();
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
     * The {@code mode} property.
     *
     * @return the value, never null
     */
    public FlinkDeploymentModeDto mode() {
        return Utils.required(mode, "mode");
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
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, never null
     */
    public String phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * The {@code ram_mib} property.
     *
     * @return the value, never null
     */
    public Long ramMib() {
        return Utils.required(ramMib, "ram_mib");
    }

    /**
     * The request as it was sent: no default is added to it.
     *
     * @return the value, never null
     */
    public Map<String, Object> spec() {
        return Utils.required(spec, "spec");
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
     * The footprint counted against the organization's compute quota, at the deployment's ceiling.
     *
     * @return the value, never null
     */
    public Long vcpuMillis() {
        return Utils.required(vcpuMillis, "vcpu_millis");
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
        FlinkHfDeploymentResponse that = (FlinkHfDeploymentResponse) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(createdBy, that.createdBy)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(jobState, that.jobState)
                && Objects.equals(lastCheckpointAt, that.lastCheckpointAt)
                && Objects.equals(lastSavepointPath, that.lastSavepointPath)
                && Objects.equals(lifecycleState, that.lifecycleState)
                && Objects.equals(message, that.message)
                && Objects.equals(mode, that.mode)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(phase, that.phase)
                && Objects.equals(ramMib, that.ramMib)
                && Objects.equals(spec, that.spec)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(vcpuMillis, that.vcpuMillis)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt,
                createdBy,
                harborId,
                id,
                jobState,
                lastCheckpointAt,
                lastSavepointPath,
                lifecycleState,
                message,
                mode,
                name,
                organizationId,
                phase,
                ramMib,
                spec,
                updatedAt,
                vcpuMillis,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "FlinkHfDeploymentResponse{"
                + "createdAt="
                + createdAt
                + ", createdBy="
                + createdBy
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", jobState="
                + jobState
                + ", lastCheckpointAt="
                + lastCheckpointAt
                + ", lastSavepointPath="
                + lastSavepointPath
                + ", lifecycleState="
                + lifecycleState
                + ", message="
                + message
                + ", mode="
                + mode
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", phase="
                + phase
                + ", ramMib="
                + ramMib
                + ", spec="
                + spec
                + ", updatedAt="
                + updatedAt
                + ", vcpuMillis="
                + vcpuMillis
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FlinkHfDeploymentResponse}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private JsonField<UUID> createdBy = JsonField.missing();
        private UUID harborId;
        private UUID id;
        private JsonField<String> jobState = JsonField.missing();
        private JsonField<OffsetDateTime> lastCheckpointAt = JsonField.missing();
        private JsonField<String> lastSavepointPath = JsonField.missing();
        private JsonField<String> lifecycleState = JsonField.missing();
        private JsonField<String> message = JsonField.missing();
        private FlinkDeploymentModeDto mode;
        private String name;
        private UUID organizationId;
        private String phase;
        private Long ramMib;
        private Map<String, Object> spec;
        private OffsetDateTime updatedAt;
        private Long vcpuMillis;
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
         * The {@code created_by} property.
         *
         * @param createdBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder createdBy(UUID createdBy) {
            this.createdBy = JsonField.ofNullable(createdBy);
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
         * The {@code job_state} property.
         *
         * @param jobState the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder jobState(String jobState) {
            this.jobState = JsonField.ofNullable(jobState);
            return this;
        }

        /**
         * The {@code last_checkpoint_at} property.
         *
         * @param lastCheckpointAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastCheckpointAt(OffsetDateTime lastCheckpointAt) {
            this.lastCheckpointAt = JsonField.ofNullable(lastCheckpointAt);
            return this;
        }

        /**
         * The {@code last_savepoint_path} property.
         *
         * @param lastSavepointPath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSavepointPath(String lastSavepointPath) {
            this.lastSavepointPath = JsonField.ofNullable(lastSavepointPath);
            return this;
        }

        /**
         * The {@code lifecycle_state} property.
         *
         * @param lifecycleState the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lifecycleState(String lifecycleState) {
            this.lifecycleState = JsonField.ofNullable(lifecycleState);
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
         * The {@code mode} property.
         *
         * @param mode the value
         * @return this builder
         */
        public Builder mode(FlinkDeploymentModeDto mode) {
            this.mode = mode;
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
         * The {@code phase} property.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /**
         * The {@code ram_mib} property.
         *
         * @param ramMib the value
         * @return this builder
         */
        public Builder ramMib(Long ramMib) {
            this.ramMib = ramMib;
            return this;
        }

        /**
         * The request as it was sent: no default is added to it.
         *
         * @param spec the value
         * @return this builder
         */
        public Builder spec(Map<String, Object> spec) {
            this.spec = Utils.mutableMap(spec);
            return this;
        }

        /**
         * Puts an entry in {@code spec}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putSpecItem(String key, Object item) {
            if (this.spec == null) {
                this.spec = new LinkedHashMap<>();
            }
            this.spec.put(key, item);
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
         * The footprint counted against the organization's compute quota, at the deployment's
         * ceiling.
         *
         * @param vcpuMillis the value
         * @return this builder
         */
        public Builder vcpuMillis(Long vcpuMillis) {
            this.vcpuMillis = vcpuMillis;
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
         * The {@code FlinkHfDeploymentResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FlinkHfDeploymentResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(mode, "mode");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(ramMib, "ram_mib");
            Utils.checkRequired(spec, "spec");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(vcpuMillis, "vcpu_millis");
            return new FlinkHfDeploymentResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code FlinkHfDeploymentResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FlinkHfDeploymentResponse fromJson(String json) {
        return Utils.parse(json, FlinkHfDeploymentResponse.class);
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
