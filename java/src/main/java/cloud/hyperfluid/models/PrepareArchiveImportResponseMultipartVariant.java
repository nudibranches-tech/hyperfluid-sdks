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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Multipart upload for large files.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PrepareArchiveImportResponseMultipartVariant {
    @JsonProperty("bucket")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bucket = JsonField.missing();

    @JsonProperty("file_path")
    private String filePath;

    @JsonProperty("key")
    private String key;

    @JsonProperty("part_size")
    private Long partSize;

    @JsonProperty("part_urls")
    private List<MultipartPartUrl> partUrls;

    @JsonProperty("upload_id")
    private String uploadId;

    @JsonProperty("upload_operation_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> uploadOperationId = JsonField.missing();

    @JsonProperty("upload_type")
    private String uploadType = "multipart";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PrepareArchiveImportResponseMultipartVariant() {}

    private PrepareArchiveImportResponseMultipartVariant(Builder builder) {
        this.bucket = builder.bucket;
        this.filePath = builder.filePath;
        this.key = builder.key;
        this.partSize = builder.partSize;
        this.partUrls = Utils.copyList(builder.partUrls);
        this.uploadId = builder.uploadId;
        this.uploadOperationId = builder.uploadOperationId;
        this.uploadType = builder.uploadType;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PrepareArchiveImportResponseMultipartVariant}.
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
        builder.bucket = bucket;
        builder.filePath = filePath;
        builder.key = key;
        builder.partSize = partSize;
        builder.partUrls = Utils.mutableList(partUrls);
        builder.uploadId = uploadId;
        builder.uploadOperationId = uploadOperationId;
        builder.uploadType = uploadType;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The explicit staging bucket; absent for a transit upload, in which case complete and abort
     * omit it too.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> bucket() {
        return bucket.asOptional();
    }

    /**
     * The {@code file_path} property.
     *
     * @return the value, never null
     */
    public String filePath() {
        return Utils.required(filePath, "file_path");
    }

    /**
     * The {@code key} property.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code part_size} property.
     *
     * @return the value, never null
     */
    public Long partSize() {
        return Utils.required(partSize, "part_size");
    }

    /**
     * The {@code part_urls} property.
     *
     * @return the value, never null
     */
    public List<MultipartPartUrl> partUrls() {
        return Utils.required(partUrls, "part_urls");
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
     * The transit upload reservation <code>archive-import</code> names.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> uploadOperationId() {
        return uploadOperationId.asOptional();
    }

    /**
     * The {@code upload_type} property.
     *
     * @return the value, never null
     */
    public String uploadType() {
        return Utils.required(uploadType, "upload_type");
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
        PrepareArchiveImportResponseMultipartVariant that =
                (PrepareArchiveImportResponseMultipartVariant) o;
        return Objects.equals(bucket, that.bucket)
                && Objects.equals(filePath, that.filePath)
                && Objects.equals(key, that.key)
                && Objects.equals(partSize, that.partSize)
                && Objects.equals(partUrls, that.partUrls)
                && Objects.equals(uploadId, that.uploadId)
                && Objects.equals(uploadOperationId, that.uploadOperationId)
                && Objects.equals(uploadType, that.uploadType)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucket,
                filePath,
                key,
                partSize,
                partUrls,
                uploadId,
                uploadOperationId,
                uploadType,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PrepareArchiveImportResponseMultipartVariant{"
                + "bucket="
                + bucket
                + ", filePath="
                + filePath
                + ", key="
                + key
                + ", partSize="
                + partSize
                + ", partUrls="
                + partUrls
                + ", uploadId="
                + uploadId
                + ", uploadOperationId="
                + uploadOperationId
                + ", uploadType="
                + uploadType
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PrepareArchiveImportResponseMultipartVariant}. */
    public static final class Builder {
        private JsonField<String> bucket = JsonField.missing();
        private String filePath;
        private String key;
        private Long partSize;
        private List<MultipartPartUrl> partUrls;
        private String uploadId;
        private JsonField<UUID> uploadOperationId = JsonField.missing();
        private String uploadType = "multipart";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The explicit staging bucket; absent for a transit upload, in which case complete and
         * abort omit it too.
         *
         * @param bucket the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder bucket(String bucket) {
            this.bucket = JsonField.ofNullable(bucket);
            return this;
        }

        /**
         * The {@code file_path} property.
         *
         * @param filePath the value
         * @return this builder
         */
        public Builder filePath(String filePath) {
            this.filePath = filePath;
            return this;
        }

        /**
         * The {@code key} property.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code part_size} property.
         *
         * @param partSize the value
         * @return this builder
         */
        public Builder partSize(Long partSize) {
            this.partSize = partSize;
            return this;
        }

        /**
         * The {@code part_urls} property.
         *
         * @param partUrls the value
         * @return this builder
         */
        public Builder partUrls(List<MultipartPartUrl> partUrls) {
            this.partUrls = Utils.mutableList(partUrls);
            return this;
        }

        /**
         * Adds an item to {@code part_urls}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPartUrlsItem(MultipartPartUrl item) {
            if (this.partUrls == null) {
                this.partUrls = new ArrayList<>();
            }
            this.partUrls.add(item);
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
         * The transit upload reservation <code>archive-import</code> names.
         *
         * @param uploadOperationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder uploadOperationId(UUID uploadOperationId) {
            this.uploadOperationId = JsonField.ofNullable(uploadOperationId);
            return this;
        }

        /**
         * The {@code upload_type} property.
         *
         * @param uploadType the value
         * @return this builder
         */
        public Builder uploadType(String uploadType) {
            this.uploadType = uploadType;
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
         * The {@code PrepareArchiveImportResponseMultipartVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PrepareArchiveImportResponseMultipartVariant build() {
            Utils.checkRequired(filePath, "file_path");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(partSize, "part_size");
            Utils.checkRequired(partUrls, "part_urls");
            Utils.checkRequired(uploadId, "upload_id");
            Utils.checkRequired(uploadType, "upload_type");
            return new PrepareArchiveImportResponseMultipartVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code PrepareArchiveImportResponseMultipartVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PrepareArchiveImportResponseMultipartVariant fromJson(String json) {
        return Utils.parse(json, PrepareArchiveImportResponseMultipartVariant.class);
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
