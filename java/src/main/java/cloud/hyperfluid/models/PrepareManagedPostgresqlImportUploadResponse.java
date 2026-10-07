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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PrepareManagedPostgresqlImportUploadResponse {
    @JsonProperty("bucket_name")
    private String bucketName;

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    @JsonProperty("file_name")
    private String fileName;

    @JsonProperty("object_key")
    private String objectKey;

    @JsonProperty("upload")
    private ManagedPostgresqlImportUpload upload;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PrepareManagedPostgresqlImportUploadResponse() {}

    private PrepareManagedPostgresqlImportUploadResponse(Builder builder) {
        this.bucketName = builder.bucketName;
        this.expiresAt = builder.expiresAt;
        this.fileName = builder.fileName;
        this.objectKey = builder.objectKey;
        this.upload = builder.upload;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PrepareManagedPostgresqlImportUploadResponse}.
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
        builder.expiresAt = expiresAt;
        builder.fileName = fileName;
        builder.objectKey = objectKey;
        builder.upload = upload;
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
     * When the upload URLs stop working.
     *
     * @return the value, never null
     */
    public OffsetDateTime expiresAt() {
        return Utils.required(expiresAt, "expires_at");
    }

    /**
     * The sanitised file name the key ends with.
     *
     * @return the value, never null
     */
    public String fileName() {
        return Utils.required(fileName, "file_name");
    }

    /**
     * Key to pass as <code>object_key</code> when creating the import.
     *
     * @return the value, never null
     */
    public String objectKey() {
        return Utils.required(objectKey, "object_key");
    }

    /**
     * The {@code upload} property.
     *
     * @return the value, never null
     */
    public ManagedPostgresqlImportUpload upload() {
        return Utils.required(upload, "upload");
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
        PrepareManagedPostgresqlImportUploadResponse that =
                (PrepareManagedPostgresqlImportUploadResponse) o;
        return Objects.equals(bucketName, that.bucketName)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(fileName, that.fileName)
                && Objects.equals(objectKey, that.objectKey)
                && Objects.equals(upload, that.upload)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucketName, expiresAt, fileName, objectKey, upload, additionalProperties);
    }

    @Override
    public String toString() {
        return "PrepareManagedPostgresqlImportUploadResponse{"
                + "bucketName="
                + bucketName
                + ", expiresAt="
                + expiresAt
                + ", fileName="
                + fileName
                + ", objectKey="
                + objectKey
                + ", upload="
                + upload
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PrepareManagedPostgresqlImportUploadResponse}. */
    public static final class Builder {
        private String bucketName;
        private OffsetDateTime expiresAt;
        private String fileName;
        private String objectKey;
        private ManagedPostgresqlImportUpload upload;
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
         * When the upload URLs stop working.
         *
         * @param expiresAt the value
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        /**
         * The sanitised file name the key ends with.
         *
         * @param fileName the value
         * @return this builder
         */
        public Builder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        /**
         * Key to pass as <code>object_key</code> when creating the import.
         *
         * @param objectKey the value
         * @return this builder
         */
        public Builder objectKey(String objectKey) {
            this.objectKey = objectKey;
            return this;
        }

        /**
         * The {@code upload} property.
         *
         * @param upload the value
         * @return this builder
         */
        public Builder upload(ManagedPostgresqlImportUpload upload) {
            this.upload = upload;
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
         * The {@code PrepareManagedPostgresqlImportUploadResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PrepareManagedPostgresqlImportUploadResponse build() {
            Utils.checkRequired(bucketName, "bucket_name");
            Utils.checkRequired(expiresAt, "expires_at");
            Utils.checkRequired(fileName, "file_name");
            Utils.checkRequired(objectKey, "object_key");
            Utils.checkRequired(upload, "upload");
            return new PrepareManagedPostgresqlImportUploadResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code PrepareManagedPostgresqlImportUploadResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PrepareManagedPostgresqlImportUploadResponse fromJson(String json) {
        return Utils.parse(json, PrepareManagedPostgresqlImportUploadResponse.class);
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
