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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UploadManagedPostgresqlImportResponse {
    @JsonProperty("bucket_name")
    private String bucketName;

    @JsonProperty("etag")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> etag = JsonField.missing();

    @JsonProperty("file_name")
    private String fileName;

    @JsonProperty("object_key")
    private String objectKey;

    @JsonProperty("size_bytes")
    private Long sizeBytes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UploadManagedPostgresqlImportResponse() {}

    private UploadManagedPostgresqlImportResponse(Builder builder) {
        this.bucketName = builder.bucketName;
        this.etag = builder.etag;
        this.fileName = builder.fileName;
        this.objectKey = builder.objectKey;
        this.sizeBytes = builder.sizeBytes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UploadManagedPostgresqlImportResponse}.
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
        builder.etag = etag;
        builder.fileName = fileName;
        builder.objectKey = objectKey;
        builder.sizeBytes = sizeBytes;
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
     * ETag of the stored object.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> etag() {
        return etag.asOptional();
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
     * Bytes written, equal to the declared <code>size_bytes</code>.
     *
     * @return the value, never null
     */
    public Long sizeBytes() {
        return Utils.required(sizeBytes, "size_bytes");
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
        UploadManagedPostgresqlImportResponse that = (UploadManagedPostgresqlImportResponse) o;
        return Objects.equals(bucketName, that.bucketName)
                && Objects.equals(etag, that.etag)
                && Objects.equals(fileName, that.fileName)
                && Objects.equals(objectKey, that.objectKey)
                && Objects.equals(sizeBytes, that.sizeBytes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bucketName, etag, fileName, objectKey, sizeBytes, additionalProperties);
    }

    @Override
    public String toString() {
        return "UploadManagedPostgresqlImportResponse{"
                + "bucketName="
                + bucketName
                + ", etag="
                + etag
                + ", fileName="
                + fileName
                + ", objectKey="
                + objectKey
                + ", sizeBytes="
                + sizeBytes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UploadManagedPostgresqlImportResponse}. */
    public static final class Builder {
        private String bucketName;
        private JsonField<String> etag = JsonField.missing();
        private String fileName;
        private String objectKey;
        private Long sizeBytes;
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
         * ETag of the stored object.
         *
         * @param etag the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder etag(String etag) {
            this.etag = JsonField.ofNullable(etag);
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
         * Bytes written, equal to the declared <code>size_bytes</code>.
         *
         * @param sizeBytes the value
         * @return this builder
         */
        public Builder sizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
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
         * The {@code UploadManagedPostgresqlImportResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UploadManagedPostgresqlImportResponse build() {
            Utils.checkRequired(bucketName, "bucket_name");
            Utils.checkRequired(fileName, "file_name");
            Utils.checkRequired(objectKey, "object_key");
            Utils.checkRequired(sizeBytes, "size_bytes");
            return new UploadManagedPostgresqlImportResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code UploadManagedPostgresqlImportResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UploadManagedPostgresqlImportResponse fromJson(String json) {
        return Utils.parse(json, UploadManagedPostgresqlImportResponse.class);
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
