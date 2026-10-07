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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PrepareManagedPostgresqlImportUploadRequestBody {
    @JsonProperty("bucket_name")
    private String bucketName;

    @JsonProperty("file_name")
    private String fileName;

    @JsonProperty("size_bytes")
    private Long sizeBytes;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PrepareManagedPostgresqlImportUploadRequestBody() {}

    private PrepareManagedPostgresqlImportUploadRequestBody(Builder builder) {
        this.bucketName = builder.bucketName;
        this.fileName = builder.fileName;
        this.sizeBytes = builder.sizeBytes;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PrepareManagedPostgresqlImportUploadRequestBody}.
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
        builder.fileName = fileName;
        builder.sizeBytes = sizeBytes;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * One of the instance's harbor's buckets, where the file is staged.
     *
     * @return the value, never null
     */
    public String bucketName() {
        return Utils.required(bucketName, "bucket_name");
    }

    /**
     * Name of the file being uploaded. Sanitised server-side: the returned <code>file_name</code>
     * is what the object key actually carries.
     *
     * @return the value, never null
     */
    public String fileName() {
        return Utils.required(fileName, "file_name");
    }

    /**
     * Exact size of the file in bytes (at most 2 GiB). Decides between a single PUT and a multipart
     * upload.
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
        PrepareManagedPostgresqlImportUploadRequestBody that =
                (PrepareManagedPostgresqlImportUploadRequestBody) o;
        return Objects.equals(bucketName, that.bucketName)
                && Objects.equals(fileName, that.fileName)
                && Objects.equals(sizeBytes, that.sizeBytes)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bucketName, fileName, sizeBytes, additionalProperties);
    }

    @Override
    public String toString() {
        return "PrepareManagedPostgresqlImportUploadRequestBody{"
                + "bucketName="
                + bucketName
                + ", fileName="
                + fileName
                + ", sizeBytes="
                + sizeBytes
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PrepareManagedPostgresqlImportUploadRequestBody}. */
    public static final class Builder {
        private String bucketName;
        private String fileName;
        private Long sizeBytes;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * One of the instance's harbor's buckets, where the file is staged.
         *
         * @param bucketName the value
         * @return this builder
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }

        /**
         * Name of the file being uploaded. Sanitised server-side: the returned <code>file_name
         * </code> is what the object key actually carries.
         *
         * @param fileName the value
         * @return this builder
         */
        public Builder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        /**
         * Exact size of the file in bytes (at most 2 GiB). Decides between a single PUT and a
         * multipart upload.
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
         * The {@code PrepareManagedPostgresqlImportUploadRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PrepareManagedPostgresqlImportUploadRequestBody build() {
            Utils.checkRequired(bucketName, "bucket_name");
            Utils.checkRequired(fileName, "file_name");
            Utils.checkRequired(sizeBytes, "size_bytes");
            return new PrepareManagedPostgresqlImportUploadRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code PrepareManagedPostgresqlImportUploadRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PrepareManagedPostgresqlImportUploadRequestBody fromJson(String json) {
        return Utils.parse(json, PrepareManagedPostgresqlImportUploadRequestBody.class);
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
