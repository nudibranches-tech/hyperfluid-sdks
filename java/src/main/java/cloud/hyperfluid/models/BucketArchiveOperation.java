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
public final class BucketArchiveOperation {
    @JsonProperty("bucket_name")
    private String bucketName;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("deduping_strategy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DedupingStrategy> dedupingStrategy = JsonField.missing();

    @JsonProperty("destination_bucket_name")
    private String destinationBucketName;

    @JsonProperty("error_message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> errorMessage = JsonField.missing();

    @JsonProperty("file_name")
    private String fileName;

    @JsonProperty("file_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> filePath = JsonField.missing();

    @JsonProperty("file_size")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> fileSize = JsonField.missing();

    @JsonProperty("file_type")
    private ArchiveFileType fileType;

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("operation_type")
    private ArchiveOperationType operationType;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> prefix = JsonField.missing();

    @JsonProperty("status")
    private ArchiveOperationStatus status;

    @JsonProperty("strip_prefix")
    private Boolean stripPrefix;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BucketArchiveOperation() {}

    private BucketArchiveOperation(Builder builder) {
        this.bucketName = builder.bucketName;
        this.createdAt = builder.createdAt;
        this.dedupingStrategy = builder.dedupingStrategy;
        this.destinationBucketName = builder.destinationBucketName;
        this.errorMessage = builder.errorMessage;
        this.fileName = builder.fileName;
        this.filePath = builder.filePath;
        this.fileSize = builder.fileSize;
        this.fileType = builder.fileType;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.operationType = builder.operationType;
        this.organizationId = builder.organizationId;
        this.prefix = builder.prefix;
        this.status = builder.status;
        this.stripPrefix = builder.stripPrefix;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BucketArchiveOperation}.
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
        builder.createdAt = createdAt;
        builder.dedupingStrategy = dedupingStrategy;
        builder.destinationBucketName = destinationBucketName;
        builder.errorMessage = errorMessage;
        builder.fileName = fileName;
        builder.filePath = filePath;
        builder.fileSize = fileSize;
        builder.fileType = fileType;
        builder.harborId = harborId;
        builder.id = id;
        builder.operationType = operationType;
        builder.organizationId = organizationId;
        builder.prefix = prefix;
        builder.status = status;
        builder.stripPrefix = stripPrefix;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The bucket the operation acts on: export source / import target.
     *
     * @return the value, never null
     */
    public String bucketName() {
        return Utils.required(bucketName, "bucket_name");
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
     * The {@code deduping_strategy} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DedupingStrategy> dedupingStrategy() {
        return dedupingStrategy.asOptional();
    }

    /**
     * The staging bucket holding the archive object: export destination / import source.
     *
     * @return the value, never null
     */
    public String destinationBucketName() {
        return Utils.required(destinationBucketName, "destination_bucket_name");
    }

    /**
     * The {@code error_message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> errorMessage() {
        return errorMessage.asOptional();
    }

    /**
     * The name of the archive file
     *
     * @return the value, never null
     */
    public String fileName() {
        return Utils.required(fileName, "file_name");
    }

    /**
     * The path of the archive file
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> filePath() {
        return filePath.asOptional();
    }

    /**
     * The size of the archive file
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> fileSize() {
        return fileSize.asOptional();
    }

    /**
     * The {@code file_type} property.
     *
     * @return the value, never null
     */
    public ArchiveFileType fileType() {
        return Utils.required(fileType, "file_type");
    }

    /**
     * The Harbor owning both the operated bucket and the staging bucket.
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
     * The {@code operation_type} property.
     *
     * @return the value, never null
     */
    public ArchiveOperationType operationType() {
        return Utils.required(operationType, "operation_type");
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
     * If the operation is an import, the prefix to add to all files when extracting the archive If
     * the operation is an export, the prefix to filter which files to include in the export (only
     * files matching this prefix will be exported)
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> prefix() {
        return prefix.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public ArchiveOperationStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * Whether to strip the prefix from file paths when creating the archive (export only)
     *
     * @return the value, never null
     */
    public Boolean stripPrefix() {
        return Utils.required(stripPrefix, "strip_prefix");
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
        BucketArchiveOperation that = (BucketArchiveOperation) o;
        return Objects.equals(bucketName, that.bucketName)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(dedupingStrategy, that.dedupingStrategy)
                && Objects.equals(destinationBucketName, that.destinationBucketName)
                && Objects.equals(errorMessage, that.errorMessage)
                && Objects.equals(fileName, that.fileName)
                && Objects.equals(filePath, that.filePath)
                && Objects.equals(fileSize, that.fileSize)
                && Objects.equals(fileType, that.fileType)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(operationType, that.operationType)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(prefix, that.prefix)
                && Objects.equals(status, that.status)
                && Objects.equals(stripPrefix, that.stripPrefix)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucketName,
                createdAt,
                dedupingStrategy,
                destinationBucketName,
                errorMessage,
                fileName,
                filePath,
                fileSize,
                fileType,
                harborId,
                id,
                operationType,
                organizationId,
                prefix,
                status,
                stripPrefix,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BucketArchiveOperation{"
                + "bucketName="
                + bucketName
                + ", createdAt="
                + createdAt
                + ", dedupingStrategy="
                + dedupingStrategy
                + ", destinationBucketName="
                + destinationBucketName
                + ", errorMessage="
                + errorMessage
                + ", fileName="
                + fileName
                + ", filePath="
                + filePath
                + ", fileSize="
                + fileSize
                + ", fileType="
                + fileType
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", operationType="
                + operationType
                + ", organizationId="
                + organizationId
                + ", prefix="
                + prefix
                + ", status="
                + status
                + ", stripPrefix="
                + stripPrefix
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BucketArchiveOperation}. */
    public static final class Builder {
        private String bucketName;
        private OffsetDateTime createdAt;
        private JsonField<DedupingStrategy> dedupingStrategy = JsonField.missing();
        private String destinationBucketName;
        private JsonField<String> errorMessage = JsonField.missing();
        private String fileName;
        private JsonField<String> filePath = JsonField.missing();
        private JsonField<Long> fileSize = JsonField.missing();
        private ArchiveFileType fileType;
        private UUID harborId;
        private UUID id;
        private ArchiveOperationType operationType;
        private UUID organizationId;
        private JsonField<String> prefix = JsonField.missing();
        private ArchiveOperationStatus status;
        private Boolean stripPrefix;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The bucket the operation acts on: export source / import target.
         *
         * @param bucketName the value
         * @return this builder
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = bucketName;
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
         * The {@code deduping_strategy} property.
         *
         * @param dedupingStrategy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dedupingStrategy(DedupingStrategy dedupingStrategy) {
            this.dedupingStrategy = JsonField.ofNullable(dedupingStrategy);
            return this;
        }

        /**
         * The staging bucket holding the archive object: export destination / import source.
         *
         * @param destinationBucketName the value
         * @return this builder
         */
        public Builder destinationBucketName(String destinationBucketName) {
            this.destinationBucketName = destinationBucketName;
            return this;
        }

        /**
         * The {@code error_message} property.
         *
         * @param errorMessage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = JsonField.ofNullable(errorMessage);
            return this;
        }

        /**
         * The name of the archive file
         *
         * @param fileName the value
         * @return this builder
         */
        public Builder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        /**
         * The path of the archive file
         *
         * @param filePath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder filePath(String filePath) {
            this.filePath = JsonField.ofNullable(filePath);
            return this;
        }

        /**
         * The size of the archive file
         *
         * @param fileSize the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fileSize(Long fileSize) {
            this.fileSize = JsonField.ofNullable(fileSize);
            return this;
        }

        /**
         * The {@code file_type} property.
         *
         * @param fileType the value
         * @return this builder
         */
        public Builder fileType(ArchiveFileType fileType) {
            this.fileType = fileType;
            return this;
        }

        /**
         * The Harbor owning both the operated bucket and the staging bucket.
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
         * The {@code operation_type} property.
         *
         * @param operationType the value
         * @return this builder
         */
        public Builder operationType(ArchiveOperationType operationType) {
            this.operationType = operationType;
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
         * If the operation is an import, the prefix to add to all files when extracting the archive
         * If the operation is an export, the prefix to filter which files to include in the export
         * (only files matching this prefix will be exported)
         *
         * @param prefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder prefix(String prefix) {
            this.prefix = JsonField.ofNullable(prefix);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(ArchiveOperationStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Whether to strip the prefix from file paths when creating the archive (export only)
         *
         * @param stripPrefix the value
         * @return this builder
         */
        public Builder stripPrefix(Boolean stripPrefix) {
            this.stripPrefix = stripPrefix;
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
         * The {@code BucketArchiveOperation}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BucketArchiveOperation build() {
            Utils.checkRequired(bucketName, "bucket_name");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(destinationBucketName, "destination_bucket_name");
            Utils.checkRequired(fileName, "file_name");
            Utils.checkRequired(fileType, "file_type");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(operationType, "operation_type");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(stripPrefix, "strip_prefix");
            Utils.checkRequired(updatedAt, "updated_at");
            return new BucketArchiveOperation(this);
        }
    }

    /**
     * Parse {@code json} as {@code BucketArchiveOperation}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BucketArchiveOperation fromJson(String json) {
        return Utils.parse(json, BucketArchiveOperation.class);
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
