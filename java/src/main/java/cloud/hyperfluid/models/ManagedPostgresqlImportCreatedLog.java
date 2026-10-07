// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Audit payload for an import started into a managed PostgreSQL instance. The actor is the
 * enclosing request's <code>oauth_id</code>.
 *
 * <p>Identifies what was loaded and as whom; never the object's contents or a presigned URL.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ManagedPostgresqlImportCreatedLog {
    @JsonProperty("bucket_name")
    private String bucketName;

    @JsonProperty("compression")
    private String compression;

    @JsonProperty("db_username")
    private String dbUsername;

    @JsonProperty("format")
    private String format;

    @JsonProperty("import_id")
    private UUID importId;

    @JsonProperty("managed_postgresql_id")
    private UUID managedPostgresqlId;

    @JsonProperty("object_key")
    private String objectKey;

    @JsonProperty("resource_id")
    private String resourceId;

    @JsonProperty("size_bytes")
    private Long sizeBytes;

    @JsonProperty("target_database")
    private String targetDatabase;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ManagedPostgresqlImportCreatedLog() {}

    private ManagedPostgresqlImportCreatedLog(Builder builder) {
        this.bucketName = builder.bucketName;
        this.compression = builder.compression;
        this.dbUsername = builder.dbUsername;
        this.format = builder.format;
        this.importId = builder.importId;
        this.managedPostgresqlId = builder.managedPostgresqlId;
        this.objectKey = builder.objectKey;
        this.resourceId = builder.resourceId;
        this.sizeBytes = builder.sizeBytes;
        this.targetDatabase = builder.targetDatabase;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ManagedPostgresqlImportCreatedLog}.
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
        builder.dbUsername = dbUsername;
        builder.format = format;
        builder.importId = importId;
        builder.managedPostgresqlId = managedPostgresqlId;
        builder.objectKey = objectKey;
        builder.resourceId = resourceId;
        builder.sizeBytes = sizeBytes;
        builder.targetDatabase = targetDatabase;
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
     * <code>none</code> or <code>gzip</code>.
     *
     * @return the value, never null
     */
    public String compression() {
        return Utils.required(compression, "compression");
    }

    /**
     * PostgreSQL role the import runs as.
     *
     * @return the value, never null
     */
    public String dbUsername() {
        return Utils.required(dbUsername, "db_username");
    }

    /**
     * <code>plain</code>, <code>custom</code> or <code>tar</code>.
     *
     * @return the value, never null
     */
    public String format() {
        return Utils.required(format, "format");
    }

    /**
     * The {@code import_id} property.
     *
     * @return the value, never null
     */
    public UUID importId() {
        return Utils.required(importId, "import_id");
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
     * The {@code object_key} property.
     *
     * @return the value, never null
     */
    public String objectKey() {
        return Utils.required(objectKey, "object_key");
    }

    /**
     * <code>&lt;harbor_slug&gt;/&lt;managed_postgresql_id&gt;/&lt;import_id&gt;</code>, the
     * import's HRN path, named <code>resource_id</code> so the audit-log API's existing <code>
     * event-&gt;'data'-&gt;&gt;'resource_id'</code> filter reaches this event.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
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
     * Database the import writes into.
     *
     * @return the value, never null
     */
    public String targetDatabase() {
        return Utils.required(targetDatabase, "target_database");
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
        ManagedPostgresqlImportCreatedLog that = (ManagedPostgresqlImportCreatedLog) o;
        return Objects.equals(bucketName, that.bucketName)
                && Objects.equals(compression, that.compression)
                && Objects.equals(dbUsername, that.dbUsername)
                && Objects.equals(format, that.format)
                && Objects.equals(importId, that.importId)
                && Objects.equals(managedPostgresqlId, that.managedPostgresqlId)
                && Objects.equals(objectKey, that.objectKey)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(sizeBytes, that.sizeBytes)
                && Objects.equals(targetDatabase, that.targetDatabase)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucketName,
                compression,
                dbUsername,
                format,
                importId,
                managedPostgresqlId,
                objectKey,
                resourceId,
                sizeBytes,
                targetDatabase,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ManagedPostgresqlImportCreatedLog{"
                + "bucketName="
                + bucketName
                + ", compression="
                + compression
                + ", dbUsername="
                + dbUsername
                + ", format="
                + format
                + ", importId="
                + importId
                + ", managedPostgresqlId="
                + managedPostgresqlId
                + ", objectKey="
                + objectKey
                + ", resourceId="
                + resourceId
                + ", sizeBytes="
                + sizeBytes
                + ", targetDatabase="
                + targetDatabase
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ManagedPostgresqlImportCreatedLog}. */
    public static final class Builder {
        private String bucketName;
        private String compression;
        private String dbUsername;
        private String format;
        private UUID importId;
        private UUID managedPostgresqlId;
        private String objectKey;
        private String resourceId;
        private Long sizeBytes;
        private String targetDatabase;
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
         * <code>none</code> or <code>gzip</code>.
         *
         * @param compression the value
         * @return this builder
         */
        public Builder compression(String compression) {
            this.compression = compression;
            return this;
        }

        /**
         * PostgreSQL role the import runs as.
         *
         * @param dbUsername the value
         * @return this builder
         */
        public Builder dbUsername(String dbUsername) {
            this.dbUsername = dbUsername;
            return this;
        }

        /**
         * <code>plain</code>, <code>custom</code> or <code>tar</code>.
         *
         * @param format the value
         * @return this builder
         */
        public Builder format(String format) {
            this.format = format;
            return this;
        }

        /**
         * The {@code import_id} property.
         *
         * @param importId the value
         * @return this builder
         */
        public Builder importId(UUID importId) {
            this.importId = importId;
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
         * <code>&lt;harbor_slug&gt;/&lt;managed_postgresql_id&gt;/&lt;import_id&gt;</code>, the
         * import's HRN path, named <code>resource_id</code> so the audit-log API's existing <code>
         * event-&gt;'data'-&gt;&gt;'resource_id'</code> filter reaches this event.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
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
         * Database the import writes into.
         *
         * @param targetDatabase the value
         * @return this builder
         */
        public Builder targetDatabase(String targetDatabase) {
            this.targetDatabase = targetDatabase;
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
         * The {@code ManagedPostgresqlImportCreatedLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ManagedPostgresqlImportCreatedLog build() {
            Utils.checkRequired(bucketName, "bucket_name");
            Utils.checkRequired(compression, "compression");
            Utils.checkRequired(dbUsername, "db_username");
            Utils.checkRequired(format, "format");
            Utils.checkRequired(importId, "import_id");
            Utils.checkRequired(managedPostgresqlId, "managed_postgresql_id");
            Utils.checkRequired(objectKey, "object_key");
            Utils.checkRequired(resourceId, "resource_id");
            Utils.checkRequired(sizeBytes, "size_bytes");
            Utils.checkRequired(targetDatabase, "target_database");
            return new ManagedPostgresqlImportCreatedLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ManagedPostgresqlImportCreatedLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ManagedPostgresqlImportCreatedLog fromJson(String json) {
        return Utils.parse(json, ManagedPostgresqlImportCreatedLog.class);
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
