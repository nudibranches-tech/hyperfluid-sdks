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
public final class ManagedPostgresqlBackupResponse {
    @JsonProperty("backup_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> backupId = JsonField.missing();

    @JsonProperty("backup_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> backupName = JsonField.missing();

    @JsonProperty("cnpg_backup_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cnpgBackupName = JsonField.missing();

    @JsonProperty("conditions")
    private Object conditions;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("managed_postgresql_id")
    private UUID managedPostgresqlId;

    @JsonProperty("method")
    private String method;

    @JsonProperty("name")
    private String name;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("origin")
    private BackupOrigin origin;

    @JsonProperty("phase")
    private String phase;

    @JsonProperty("scheduled_backup_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> scheduledBackupName = JsonField.missing();

    @JsonProperty("size_bytes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> sizeBytes = JsonField.missing();

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("started_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> startedAt = JsonField.missing();

    @JsonProperty("stopped_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> stoppedAt = JsonField.missing();

    @JsonProperty("target")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> target = JsonField.missing();

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ManagedPostgresqlBackupResponse() {}

    private ManagedPostgresqlBackupResponse(Builder builder) {
        this.backupId = builder.backupId;
        this.backupName = builder.backupName;
        this.cnpgBackupName = builder.cnpgBackupName;
        this.conditions = builder.conditions;
        this.createdAt = builder.createdAt;
        this.error = builder.error;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.managedPostgresqlId = builder.managedPostgresqlId;
        this.method = builder.method;
        this.name = builder.name;
        this.organizationId = builder.organizationId;
        this.origin = builder.origin;
        this.phase = builder.phase;
        this.scheduledBackupName = builder.scheduledBackupName;
        this.sizeBytes = builder.sizeBytes;
        this.slug = builder.slug;
        this.startedAt = builder.startedAt;
        this.stoppedAt = builder.stoppedAt;
        this.target = builder.target;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ManagedPostgresqlBackupResponse}.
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
        builder.backupId = backupId;
        builder.backupName = backupName;
        builder.cnpgBackupName = cnpgBackupName;
        builder.conditions = conditions;
        builder.createdAt = createdAt;
        builder.error = error;
        builder.harborId = harborId;
        builder.id = id;
        builder.managedPostgresqlId = managedPostgresqlId;
        builder.method = method;
        builder.name = name;
        builder.organizationId = organizationId;
        builder.origin = origin;
        builder.phase = phase;
        builder.scheduledBackupName = scheduledBackupName;
        builder.sizeBytes = sizeBytes;
        builder.slug = slug;
        builder.startedAt = startedAt;
        builder.stoppedAt = stoppedAt;
        builder.target = target;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code backup_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> backupId() {
        return backupId.asOptional();
    }

    /**
     * The {@code backup_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> backupName() {
        return backupName.asOptional();
    }

    /**
     * The {@code cnpg_backup_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cnpgBackupName() {
        return cnpgBackupName.asOptional();
    }

    /**
     * The {@code conditions} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> conditions() {
        return Optional.ofNullable(conditions);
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
     * The {@code error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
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
     * The {@code managed_postgresql_id} property.
     *
     * @return the value, never null
     */
    public UUID managedPostgresqlId() {
        return Utils.required(managedPostgresqlId, "managed_postgresql_id");
    }

    /**
     * The {@code method} property.
     *
     * @return the value, never null
     */
    public String method() {
        return Utils.required(method, "method");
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
     * The {@code origin} property.
     *
     * @return the value, never null
     */
    public BackupOrigin origin() {
        return Utils.required(origin, "origin");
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
     * The {@code scheduled_backup_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> scheduledBackupName() {
        return scheduledBackupName.asOptional();
    }

    /**
     * The {@code size_bytes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> sizeBytes() {
        return sizeBytes.asOptional();
    }

    /**
     * The {@code slug} property.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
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
     * The {@code stopped_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> stoppedAt() {
        return stoppedAt.asOptional();
    }

    /**
     * The {@code target} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> target() {
        return target.asOptional();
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
        ManagedPostgresqlBackupResponse that = (ManagedPostgresqlBackupResponse) o;
        return Objects.equals(backupId, that.backupId)
                && Objects.equals(backupName, that.backupName)
                && Objects.equals(cnpgBackupName, that.cnpgBackupName)
                && Objects.equals(conditions, that.conditions)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(error, that.error)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(managedPostgresqlId, that.managedPostgresqlId)
                && Objects.equals(method, that.method)
                && Objects.equals(name, that.name)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(origin, that.origin)
                && Objects.equals(phase, that.phase)
                && Objects.equals(scheduledBackupName, that.scheduledBackupName)
                && Objects.equals(sizeBytes, that.sizeBytes)
                && Objects.equals(slug, that.slug)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(stoppedAt, that.stoppedAt)
                && Objects.equals(target, that.target)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backupId,
                backupName,
                cnpgBackupName,
                conditions,
                createdAt,
                error,
                harborId,
                id,
                managedPostgresqlId,
                method,
                name,
                organizationId,
                origin,
                phase,
                scheduledBackupName,
                sizeBytes,
                slug,
                startedAt,
                stoppedAt,
                target,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ManagedPostgresqlBackupResponse{"
                + "backupId="
                + backupId
                + ", backupName="
                + backupName
                + ", cnpgBackupName="
                + cnpgBackupName
                + ", conditions="
                + conditions
                + ", createdAt="
                + createdAt
                + ", error="
                + error
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", managedPostgresqlId="
                + managedPostgresqlId
                + ", method="
                + method
                + ", name="
                + name
                + ", organizationId="
                + organizationId
                + ", origin="
                + origin
                + ", phase="
                + phase
                + ", scheduledBackupName="
                + scheduledBackupName
                + ", sizeBytes="
                + sizeBytes
                + ", slug="
                + slug
                + ", startedAt="
                + startedAt
                + ", stoppedAt="
                + stoppedAt
                + ", target="
                + target
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ManagedPostgresqlBackupResponse}. */
    public static final class Builder {
        private JsonField<String> backupId = JsonField.missing();
        private JsonField<String> backupName = JsonField.missing();
        private JsonField<String> cnpgBackupName = JsonField.missing();
        private Object conditions;
        private OffsetDateTime createdAt;
        private JsonField<String> error = JsonField.missing();
        private UUID harborId;
        private UUID id;
        private UUID managedPostgresqlId;
        private String method;
        private String name;
        private UUID organizationId;
        private BackupOrigin origin;
        private String phase;
        private JsonField<String> scheduledBackupName = JsonField.missing();
        private JsonField<Long> sizeBytes = JsonField.missing();
        private String slug;
        private JsonField<OffsetDateTime> startedAt = JsonField.missing();
        private JsonField<OffsetDateTime> stoppedAt = JsonField.missing();
        private JsonField<String> target = JsonField.missing();
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code backup_id} property.
         *
         * @param backupId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backupId(String backupId) {
            this.backupId = JsonField.ofNullable(backupId);
            return this;
        }

        /**
         * The {@code backup_name} property.
         *
         * @param backupName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backupName(String backupName) {
            this.backupName = JsonField.ofNullable(backupName);
            return this;
        }

        /**
         * The {@code cnpg_backup_name} property.
         *
         * @param cnpgBackupName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cnpgBackupName(String cnpgBackupName) {
            this.cnpgBackupName = JsonField.ofNullable(cnpgBackupName);
            return this;
        }

        /**
         * The {@code conditions} property.
         *
         * @param conditions the value
         * @return this builder
         */
        public Builder conditions(Object conditions) {
            this.conditions = conditions;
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
         * The {@code error} property.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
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
         * The {@code managed_postgresql_id} property.
         *
         * @param managedPostgresqlId the value
         * @return this builder
         */
        public Builder managedPostgresqlId(UUID managedPostgresqlId) {
            this.managedPostgresqlId = managedPostgresqlId;
            return this;
        }

        /**
         * The {@code method} property.
         *
         * @param method the value
         * @return this builder
         */
        public Builder method(String method) {
            this.method = method;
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
         * The {@code origin} property.
         *
         * @param origin the value
         * @return this builder
         */
        public Builder origin(BackupOrigin origin) {
            this.origin = origin;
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
         * The {@code scheduled_backup_name} property.
         *
         * @param scheduledBackupName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder scheduledBackupName(String scheduledBackupName) {
            this.scheduledBackupName = JsonField.ofNullable(scheduledBackupName);
            return this;
        }

        /**
         * The {@code size_bytes} property.
         *
         * @param sizeBytes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sizeBytes(Long sizeBytes) {
            this.sizeBytes = JsonField.ofNullable(sizeBytes);
            return this;
        }

        /**
         * The {@code slug} property.
         *
         * @param slug the value
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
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
         * The {@code stopped_at} property.
         *
         * @param stoppedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder stoppedAt(OffsetDateTime stoppedAt) {
            this.stoppedAt = JsonField.ofNullable(stoppedAt);
            return this;
        }

        /**
         * The {@code target} property.
         *
         * @param target the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder target(String target) {
            this.target = JsonField.ofNullable(target);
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
         * The {@code ManagedPostgresqlBackupResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ManagedPostgresqlBackupResponse build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(managedPostgresqlId, "managed_postgresql_id");
            Utils.checkRequired(method, "method");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(origin, "origin");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(updatedAt, "updated_at");
            return new ManagedPostgresqlBackupResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ManagedPostgresqlBackupResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ManagedPostgresqlBackupResponse fromJson(String json) {
        return Utils.parse(json, ManagedPostgresqlBackupResponse.class);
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
