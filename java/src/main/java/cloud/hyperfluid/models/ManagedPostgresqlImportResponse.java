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
public final class ManagedPostgresqlImportResponse {
    @JsonProperty("bucket_name")
    private String bucketName;

    @JsonProperty("compression")
    private ManagedPostgresqlImportCompression compression;

    @JsonProperty("conditions")
    private Object conditions;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("db_username")
    private String dbUsername;

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("error_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> errorCode = JsonField.missing();

    @JsonProperty("etag")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> etag = JsonField.missing();

    @JsonProperty("file_name")
    private String fileName;

    @JsonProperty("format")
    private ManagedPostgresqlImportFormat format;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("managed_postgresql_id")
    private UUID managedPostgresqlId;

    @JsonProperty("managed_postgresql_user_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> managedPostgresqlUserId = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("object_key")
    private String objectKey;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("phase")
    private ManagedPostgresqlImportPhase phase;

    @JsonProperty("size_bytes")
    private Long sizeBytes;

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("source_deleted_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> sourceDeletedAt = JsonField.missing();

    @JsonProperty("started_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> startedAt = JsonField.missing();

    @JsonProperty("stopped_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> stoppedAt = JsonField.missing();

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ManagedPostgresqlImportResponse() {}

    private ManagedPostgresqlImportResponse(Builder builder) {
        this.bucketName = builder.bucketName;
        this.compression = builder.compression;
        this.conditions = builder.conditions;
        this.createdAt = builder.createdAt;
        this.dbUsername = builder.dbUsername;
        this.error = builder.error;
        this.errorCode = builder.errorCode;
        this.etag = builder.etag;
        this.fileName = builder.fileName;
        this.format = builder.format;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.managedPostgresqlId = builder.managedPostgresqlId;
        this.managedPostgresqlUserId = builder.managedPostgresqlUserId;
        this.name = builder.name;
        this.objectKey = builder.objectKey;
        this.organizationId = builder.organizationId;
        this.phase = builder.phase;
        this.sizeBytes = builder.sizeBytes;
        this.slug = builder.slug;
        this.sourceDeletedAt = builder.sourceDeletedAt;
        this.startedAt = builder.startedAt;
        this.stoppedAt = builder.stoppedAt;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ManagedPostgresqlImportResponse}.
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
        builder.bucketName = bucketName;
        builder.compression = compression;
        builder.conditions = conditions;
        builder.createdAt = createdAt;
        builder.dbUsername = dbUsername;
        builder.error = error;
        builder.errorCode = errorCode;
        builder.etag = etag;
        builder.fileName = fileName;
        builder.format = format;
        builder.harborId = harborId;
        builder.id = id;
        builder.managedPostgresqlId = managedPostgresqlId;
        builder.managedPostgresqlUserId = managedPostgresqlUserId;
        builder.name = name;
        builder.objectKey = objectKey;
        builder.organizationId = organizationId;
        builder.phase = phase;
        builder.sizeBytes = sizeBytes;
        builder.slug = slug;
        builder.sourceDeletedAt = sourceDeletedAt;
        builder.startedAt = startedAt;
        builder.stoppedAt = stoppedAt;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code bucket_name} property.
     *
     * @return the value, never null
     */
    public String bucketName() {
        return Utils.required(bucketName, "bucket_name");
    }

    /**
     * The {@code compression} property.
     *
     * @return the value, never null
     */
    public ManagedPostgresqlImportCompression compression() {
        return Utils.required(compression, "compression");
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
     * The {@code db_username} property.
     *
     * @return the value, never null
     */
    public String dbUsername() {
        return Utils.required(dbUsername, "db_username");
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
     * Stable machine-readable failure code, for clients to translate.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> errorCode() {
        return errorCode.asOptional();
    }

    /**
     * The {@code etag} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> etag() {
        return etag.asOptional();
    }

    /**
     * The {@code file_name} property.
     *
     * @return the value, never null
     */
    public String fileName() {
        return Utils.required(fileName, "file_name");
    }

    /**
     * The {@code format} property.
     *
     * @return the value, never null
     */
    public ManagedPostgresqlImportFormat format() {
        return Utils.required(format, "format");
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
     * The <code>ManagedPostgreSQLUser</code> the import runs as; null once that user has been
     * deleted (<code>db_username</code> still names the role).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> managedPostgresqlUserId() {
        return managedPostgresqlUserId.asOptional();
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
     * The {@code object_key} property.
     *
     * @return the value, never null
     */
    public String objectKey() {
        return Utils.required(objectKey, "object_key");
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
    public ManagedPostgresqlImportPhase phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * The {@code size_bytes} property.
     *
     * @return the value, never null
     */
    public Long sizeBytes() {
        return Utils.required(sizeBytes, "size_bytes");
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
     * When the staged object was removed from the bucket.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> sourceDeletedAt() {
        return sourceDeletedAt.asOptional();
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
        ManagedPostgresqlImportResponse that = (ManagedPostgresqlImportResponse) o;
        return Objects.equals(bucketName, that.bucketName)
                && Objects.equals(compression, that.compression)
                && Objects.equals(conditions, that.conditions)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(dbUsername, that.dbUsername)
                && Objects.equals(error, that.error)
                && Objects.equals(errorCode, that.errorCode)
                && Objects.equals(etag, that.etag)
                && Objects.equals(fileName, that.fileName)
                && Objects.equals(format, that.format)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(managedPostgresqlId, that.managedPostgresqlId)
                && Objects.equals(managedPostgresqlUserId, that.managedPostgresqlUserId)
                && Objects.equals(name, that.name)
                && Objects.equals(objectKey, that.objectKey)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(phase, that.phase)
                && Objects.equals(sizeBytes, that.sizeBytes)
                && Objects.equals(slug, that.slug)
                && Objects.equals(sourceDeletedAt, that.sourceDeletedAt)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(stoppedAt, that.stoppedAt)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucketName,
                compression,
                conditions,
                createdAt,
                dbUsername,
                error,
                errorCode,
                etag,
                fileName,
                format,
                harborId,
                id,
                managedPostgresqlId,
                managedPostgresqlUserId,
                name,
                objectKey,
                organizationId,
                phase,
                sizeBytes,
                slug,
                sourceDeletedAt,
                startedAt,
                stoppedAt,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ManagedPostgresqlImportResponse{"
                + "bucketName="
                + bucketName
                + ", compression="
                + compression
                + ", conditions="
                + conditions
                + ", createdAt="
                + createdAt
                + ", dbUsername="
                + dbUsername
                + ", error="
                + error
                + ", errorCode="
                + errorCode
                + ", etag="
                + etag
                + ", fileName="
                + fileName
                + ", format="
                + format
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", managedPostgresqlId="
                + managedPostgresqlId
                + ", managedPostgresqlUserId="
                + managedPostgresqlUserId
                + ", name="
                + name
                + ", objectKey="
                + objectKey
                + ", organizationId="
                + organizationId
                + ", phase="
                + phase
                + ", sizeBytes="
                + sizeBytes
                + ", slug="
                + slug
                + ", sourceDeletedAt="
                + sourceDeletedAt
                + ", startedAt="
                + startedAt
                + ", stoppedAt="
                + stoppedAt
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ManagedPostgresqlImportResponse}. */
    public static final class Builder {
        private String bucketName;
        private ManagedPostgresqlImportCompression compression;
        private Object conditions;
        private OffsetDateTime createdAt;
        private String dbUsername;
        private JsonField<String> error = JsonField.missing();
        private JsonField<String> errorCode = JsonField.missing();
        private JsonField<String> etag = JsonField.missing();
        private String fileName;
        private ManagedPostgresqlImportFormat format;
        private UUID harborId;
        private UUID id;
        private UUID managedPostgresqlId;
        private JsonField<UUID> managedPostgresqlUserId = JsonField.missing();
        private String name;
        private String objectKey;
        private UUID organizationId;
        private ManagedPostgresqlImportPhase phase;
        private Long sizeBytes;
        private String slug;
        private JsonField<OffsetDateTime> sourceDeletedAt = JsonField.missing();
        private JsonField<OffsetDateTime> startedAt = JsonField.missing();
        private JsonField<OffsetDateTime> stoppedAt = JsonField.missing();
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code bucket_name} property.
         *
         * @param bucketName the value
         * @return this builder
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }

        /**
         * The {@code compression} property.
         *
         * @param compression the value
         * @return this builder
         */
        public Builder compression(ManagedPostgresqlImportCompression compression) {
            this.compression = compression;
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
         * The {@code db_username} property.
         *
         * @param dbUsername the value
         * @return this builder
         */
        public Builder dbUsername(String dbUsername) {
            this.dbUsername = dbUsername;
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
         * Stable machine-readable failure code, for clients to translate.
         *
         * @param errorCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = JsonField.ofNullable(errorCode);
            return this;
        }

        /**
         * The {@code etag} property.
         *
         * @param etag the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder etag(String etag) {
            this.etag = JsonField.ofNullable(etag);
            return this;
        }

        /**
         * The {@code file_name} property.
         *
         * @param fileName the value
         * @return this builder
         */
        public Builder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        /**
         * The {@code format} property.
         *
         * @param format the value
         * @return this builder
         */
        public Builder format(ManagedPostgresqlImportFormat format) {
            this.format = format;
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
         * The <code>ManagedPostgreSQLUser</code> the import runs as; null once that user has been
         * deleted (<code>db_username</code> still names the role).
         *
         * @param managedPostgresqlUserId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder managedPostgresqlUserId(UUID managedPostgresqlUserId) {
            this.managedPostgresqlUserId = JsonField.ofNullable(managedPostgresqlUserId);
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
         * The {@code object_key} property.
         *
         * @param objectKey the value
         * @return this builder
         */
        public Builder objectKey(String objectKey) {
            this.objectKey = objectKey;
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
        public Builder phase(ManagedPostgresqlImportPhase phase) {
            this.phase = phase;
            return this;
        }

        /**
         * The {@code size_bytes} property.
         *
         * @param sizeBytes the value
         * @return this builder
         */
        public Builder sizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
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
         * When the staged object was removed from the bucket.
         *
         * @param sourceDeletedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sourceDeletedAt(OffsetDateTime sourceDeletedAt) {
            this.sourceDeletedAt = JsonField.ofNullable(sourceDeletedAt);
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
         * The {@code ManagedPostgresqlImportResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ManagedPostgresqlImportResponse build() {
            Utils.checkRequired(bucketName, "bucket_name");
            Utils.checkRequired(compression, "compression");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(dbUsername, "db_username");
            Utils.checkRequired(fileName, "file_name");
            Utils.checkRequired(format, "format");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(managedPostgresqlId, "managed_postgresql_id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(objectKey, "object_key");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(sizeBytes, "size_bytes");
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(updatedAt, "updated_at");
            return new ManagedPostgresqlImportResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ManagedPostgresqlImportResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ManagedPostgresqlImportResponse fromJson(String json) {
        return Utils.parse(json, ManagedPostgresqlImportResponse.class);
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
