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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CompleteManagedPostgresqlImportUploadRequestBody {
    @JsonProperty("bucket_name")
    private String bucketName;

    @JsonProperty("object_key")
    private String objectKey;

    @JsonProperty("parts")
    private List<CompletedPartInfo> parts;

    @JsonProperty("upload_id")
    private String uploadId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CompleteManagedPostgresqlImportUploadRequestBody() {}

    private CompleteManagedPostgresqlImportUploadRequestBody(Builder builder) {
        this.bucketName = builder.bucketName;
        this.objectKey = builder.objectKey;
        this.parts = Utils.copyList(builder.parts);
        this.uploadId = builder.uploadId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CompleteManagedPostgresqlImportUploadRequestBody}.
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
        builder.objectKey = objectKey;
        builder.parts = Utils.mutableList(parts);
        builder.uploadId = uploadId;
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
     * The <code>object_key</code> prepare-upload returned.
     *
     * @return the value, never null
     */
    public String objectKey() {
        return Utils.required(objectKey, "object_key");
    }

    /**
     * The {@code parts} property.
     *
     * @return the value, never null
     */
    public List<CompletedPartInfo> parts() {
        return Utils.required(parts, "parts");
    }

    /**
     * The {@code upload_id} property.
     *
     * @return the value, never null
     */
    public String uploadId() {
        return Utils.required(uploadId, "upload_id");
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
        CompleteManagedPostgresqlImportUploadRequestBody that =
                (CompleteManagedPostgresqlImportUploadRequestBody) o;
        return Objects.equals(bucketName, that.bucketName)
                && Objects.equals(objectKey, that.objectKey)
                && Objects.equals(parts, that.parts)
                && Objects.equals(uploadId, that.uploadId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bucketName, objectKey, parts, uploadId, additionalProperties);
    }

    @Override
    public String toString() {
        return "CompleteManagedPostgresqlImportUploadRequestBody{"
                + "bucketName="
                + bucketName
                + ", objectKey="
                + objectKey
                + ", parts="
                + parts
                + ", uploadId="
                + uploadId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CompleteManagedPostgresqlImportUploadRequestBody}. */
    public static final class Builder {
        private String bucketName;
        private String objectKey;
        private List<CompletedPartInfo> parts;
        private String uploadId;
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
         * The <code>object_key</code> prepare-upload returned.
         *
         * @param objectKey the value
         * @return this builder
         */
        public Builder objectKey(String objectKey) {
            this.objectKey = objectKey;
            return this;
        }

        /**
         * The {@code parts} property.
         *
         * @param parts the value
         * @return this builder
         */
        public Builder parts(List<CompletedPartInfo> parts) {
            this.parts = Utils.mutableList(parts);
            return this;
        }

        /**
         * Adds an item to {@code parts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPartsItem(CompletedPartInfo item) {
            if (this.parts == null) {
                this.parts = new ArrayList<>();
            }
            this.parts.add(item);
            return this;
        }

        /**
         * The {@code upload_id} property.
         *
         * @param uploadId the value
         * @return this builder
         */
        public Builder uploadId(String uploadId) {
            this.uploadId = uploadId;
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
         * The {@code CompleteManagedPostgresqlImportUploadRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CompleteManagedPostgresqlImportUploadRequestBody build() {
            Utils.checkRequired(bucketName, "bucket_name");
            Utils.checkRequired(objectKey, "object_key");
            Utils.checkRequired(parts, "parts");
            Utils.checkRequired(uploadId, "upload_id");
            return new CompleteManagedPostgresqlImportUploadRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CompleteManagedPostgresqlImportUploadRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CompleteManagedPostgresqlImportUploadRequestBody fromJson(String json) {
        return Utils.parse(json, CompleteManagedPostgresqlImportUploadRequestBody.class);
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
