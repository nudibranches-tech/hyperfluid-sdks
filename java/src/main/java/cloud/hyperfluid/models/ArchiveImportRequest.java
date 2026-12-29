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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArchiveImportRequest {
    @JsonProperty("deduping_strategy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DedupingStrategy> dedupingStrategy = JsonField.missing();

    @JsonProperty("destination_bucket_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> destinationBucketName = JsonField.missing();

    @JsonProperty("file_path")
    private String filePath;

    @JsonProperty("prefix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> prefix = JsonField.missing();

    @JsonProperty("upload_operation_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> uploadOperationId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArchiveImportRequest() {}

    private ArchiveImportRequest(Builder builder) {
        this.dedupingStrategy = builder.dedupingStrategy;
        this.destinationBucketName = builder.destinationBucketName;
        this.filePath = builder.filePath;
        this.prefix = builder.prefix;
        this.uploadOperationId = builder.uploadOperationId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArchiveImportRequest}.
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
        builder.dedupingStrategy = dedupingStrategy;
        builder.destinationBucketName = destinationBucketName;
        builder.filePath = filePath;
        builder.prefix = prefix;
        builder.uploadOperationId = uploadOperationId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * Staging bucket the archive was uploaded to (from prepare); absent for a transit upload.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> destinationBucketName() {
        return destinationBucketName.asOptional();
    }

    /**
     * Full path to the uploaded archive (from the prepare response).
     *
     * @return the value, never null
     */
    public String filePath() {
        return Utils.required(filePath, "file_path");
    }

    /**
     * Optional prefix files are extracted under in the target bucket.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> prefix() {
        return prefix.asOptional();
    }

    /**
     * The transit upload reservation prepare returned; required for transit.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> uploadOperationId() {
        return uploadOperationId.asOptional();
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
        ArchiveImportRequest that = (ArchiveImportRequest) o;
        return Objects.equals(dedupingStrategy, that.dedupingStrategy)
                && Objects.equals(destinationBucketName, that.destinationBucketName)
                && Objects.equals(filePath, that.filePath)
                && Objects.equals(prefix, that.prefix)
                && Objects.equals(uploadOperationId, that.uploadOperationId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                dedupingStrategy,
                destinationBucketName,
                filePath,
                prefix,
                uploadOperationId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ArchiveImportRequest{"
                + "dedupingStrategy="
                + dedupingStrategy
                + ", destinationBucketName="
                + destinationBucketName
                + ", filePath="
                + filePath
                + ", prefix="
                + prefix
                + ", uploadOperationId="
                + uploadOperationId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArchiveImportRequest}. */
    public static final class Builder {
        private JsonField<DedupingStrategy> dedupingStrategy = JsonField.missing();
        private JsonField<String> destinationBucketName = JsonField.missing();
        private String filePath;
        private JsonField<String> prefix = JsonField.missing();
        private JsonField<UUID> uploadOperationId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * Staging bucket the archive was uploaded to (from prepare); absent for a transit upload.
         *
         * @param destinationBucketName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder destinationBucketName(String destinationBucketName) {
            this.destinationBucketName = JsonField.ofNullable(destinationBucketName);
            return this;
        }

        /**
         * Full path to the uploaded archive (from the prepare response).
         *
         * @param filePath the value
         * @return this builder
         */
        public Builder filePath(String filePath) {
            this.filePath = filePath;
            return this;
        }

        /**
         * Optional prefix files are extracted under in the target bucket.
         *
         * @param prefix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder prefix(String prefix) {
            this.prefix = JsonField.ofNullable(prefix);
            return this;
        }

        /**
         * The transit upload reservation prepare returned; required for transit.
         *
         * @param uploadOperationId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder uploadOperationId(UUID uploadOperationId) {
            this.uploadOperationId = JsonField.ofNullable(uploadOperationId);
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
         * The {@code ArchiveImportRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArchiveImportRequest build() {
            Utils.checkRequired(filePath, "file_path");
            return new ArchiveImportRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArchiveImportRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArchiveImportRequest fromJson(String json) {
        return Utils.parse(json, ArchiveImportRequest.class);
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
