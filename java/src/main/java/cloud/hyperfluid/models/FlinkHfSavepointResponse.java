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
public final class FlinkHfSavepointResponse {
    @JsonProperty("completed_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> completedAt = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("created_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> createdBy = JsonField.missing();

    @JsonProperty("deployment_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> deploymentId = JsonField.missing();

    @JsonProperty("deployment_name")
    private String deploymentName;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> path = JsonField.missing();

    @JsonProperty("phase")
    private String phase;

    @JsonProperty("trigger")
    private FlinkSavepointTriggerDto trigger;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FlinkHfSavepointResponse() {}

    private FlinkHfSavepointResponse(Builder builder) {
        this.completedAt = builder.completedAt;
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.deploymentId = builder.deploymentId;
        this.deploymentName = builder.deploymentName;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.message = builder.message;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.path = builder.path;
        this.phase = builder.phase;
        this.trigger = builder.trigger;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FlinkHfSavepointResponse}.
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
        builder.completedAt = completedAt;
        builder.createdAt = createdAt;
        builder.createdBy = createdBy;
        builder.deploymentId = deploymentId;
        builder.deploymentName = deploymentName;
        builder.harborId = harborId;
        builder.id = id;
        builder.message = message;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.path = path;
        builder.phase = phase;
        builder.trigger = trigger;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code completed_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> completedAt() {
        return completedAt.asOptional();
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
     * Absent once the deployment is deleted: the savepoint stays and can be restored from.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> deploymentId() {
        return deploymentId.asOptional();
    }

    /**
     * The {@code deployment_name} property.
     *
     * @return the value, never null
     */
    public String deploymentName() {
        return Utils.required(deploymentName, "deployment_name");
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
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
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
     * The {@code path} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> path() {
        return path.asOptional();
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
     * The {@code trigger} property.
     *
     * @return the value, never null
     */
    public FlinkSavepointTriggerDto trigger() {
        return Utils.required(trigger, "trigger");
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
        FlinkHfSavepointResponse that = (FlinkHfSavepointResponse) o;
        return Objects.equals(completedAt, that.completedAt)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(createdBy, that.createdBy)
                && Objects.equals(deploymentId, that.deploymentId)
                && Objects.equals(deploymentName, that.deploymentName)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(message, that.message)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(path, that.path)
                && Objects.equals(phase, that.phase)
                && Objects.equals(trigger, that.trigger)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                completedAt,
                createdAt,
                createdBy,
                deploymentId,
                deploymentName,
                harborId,
                id,
                message,
                name,
                organizationId,
                path,
                phase,
                trigger,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "FlinkHfSavepointResponse{"
                + "completedAt="
                + completedAt
                + ", createdAt="
                + createdAt
                + ", createdBy="
                + createdBy
                + ", deploymentId="
                + deploymentId
                + ", deploymentName="
                + deploymentName
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", message="
                + message
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", path="
                + path
                + ", phase="
                + phase
                + ", trigger="
                + trigger
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FlinkHfSavepointResponse}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> completedAt = JsonField.missing();
        private OffsetDateTime createdAt;
        private JsonField<UUID> createdBy = JsonField.missing();
        private JsonField<UUID> deploymentId = JsonField.missing();
        private String deploymentName;
        private UUID harborId;
        private UUID id;
        private JsonField<String> message = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private UUID organizationId;
        private JsonField<String> path = JsonField.missing();
        private String phase;
        private FlinkSavepointTriggerDto trigger;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code completed_at} property.
         *
         * @param completedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder completedAt(OffsetDateTime completedAt) {
            this.completedAt = JsonField.ofNullable(completedAt);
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
         * Absent once the deployment is deleted: the savepoint stays and can be restored from.
         *
         * @param deploymentId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder deploymentId(UUID deploymentId) {
            this.deploymentId = JsonField.ofNullable(deploymentId);
            return this;
        }

        /**
         * The {@code deployment_name} property.
         *
         * @param deploymentName the value
         * @return this builder
         */
        public Builder deploymentName(String deploymentName) {
            this.deploymentName = deploymentName;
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
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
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
         * The {@code path} property.
         *
         * @param path the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder path(String path) {
            this.path = JsonField.ofNullable(path);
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
         * The {@code trigger} property.
         *
         * @param trigger the value
         * @return this builder
         */
        public Builder trigger(FlinkSavepointTriggerDto trigger) {
            this.trigger = trigger;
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
         * The {@code FlinkHfSavepointResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FlinkHfSavepointResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(deploymentName, "deployment_name");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(trigger, "trigger");
            Utils.checkRequired(updatedAt, "updated_at");
            return new FlinkHfSavepointResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code FlinkHfSavepointResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static FlinkHfSavepointResponse fromJson(String json) {
        return Utils.parse(json, FlinkHfSavepointResponse.class);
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
