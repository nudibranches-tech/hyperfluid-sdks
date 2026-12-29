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
import java.util.UUID;

/**
 * Simple single PUT upload for files below the multipart threshold.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PrepareArchiveImportResponseSimpleVariant {
    @JsonProperty("bucket")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> bucket = JsonField.missing();

    @JsonProperty("file_path")
    private String filePath;

    @JsonProperty("upload_operation_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> uploadOperationId = JsonField.missing();

    @JsonProperty("upload_type")
    private String uploadType = "simple";

    @JsonProperty("upload_url")
    private String uploadUrl;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PrepareArchiveImportResponseSimpleVariant() {}

    private PrepareArchiveImportResponseSimpleVariant(Builder builder) {
        this.bucket = builder.bucket;
        this.filePath = builder.filePath;
        this.uploadOperationId = builder.uploadOperationId;
        this.uploadType = builder.uploadType;
        this.uploadUrl = builder.uploadUrl;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PrepareArchiveImportResponseSimpleVariant}.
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
        builder.uploadOperationId = uploadOperationId;
        builder.uploadType = uploadType;
        builder.uploadUrl = uploadUrl;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The explicit staging bucket; absent for a transit upload.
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
     * The {@code upload_url} property.
     *
     * @return the value, never null
     */
    public String uploadUrl() {
        return Utils.required(uploadUrl, "upload_url");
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
        PrepareArchiveImportResponseSimpleVariant that =
                (PrepareArchiveImportResponseSimpleVariant) o;
        return Objects.equals(bucket, that.bucket)
                && Objects.equals(filePath, that.filePath)
                && Objects.equals(uploadOperationId, that.uploadOperationId)
                && Objects.equals(uploadType, that.uploadType)
                && Objects.equals(uploadUrl, that.uploadUrl)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucket, filePath, uploadOperationId, uploadType, uploadUrl, additionalProperties);
    }

    @Override
    public String toString() {
        return "PrepareArchiveImportResponseSimpleVariant{"
                + "bucket="
                + bucket
                + ", filePath="
                + filePath
                + ", uploadOperationId="
                + uploadOperationId
                + ", uploadType="
                + uploadType
                + ", uploadUrl="
                + uploadUrl
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PrepareArchiveImportResponseSimpleVariant}. */
    public static final class Builder {
        private JsonField<String> bucket = JsonField.missing();
        private String filePath;
        private JsonField<UUID> uploadOperationId = JsonField.missing();
        private String uploadType = "simple";
        private String uploadUrl;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The explicit staging bucket; absent for a transit upload.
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
         * The {@code upload_url} property.
         *
         * @param uploadUrl the value
         * @return this builder
         */
        public Builder uploadUrl(String uploadUrl) {
            this.uploadUrl = uploadUrl;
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
         * The {@code PrepareArchiveImportResponseSimpleVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PrepareArchiveImportResponseSimpleVariant build() {
            Utils.checkRequired(filePath, "file_path");
            Utils.checkRequired(uploadType, "upload_type");
            Utils.checkRequired(uploadUrl, "upload_url");
            return new PrepareArchiveImportResponseSimpleVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code PrepareArchiveImportResponseSimpleVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PrepareArchiveImportResponseSimpleVariant fromJson(String json) {
        return Utils.parse(json, PrepareArchiveImportResponseSimpleVariant.class);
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
