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
public final class PrepareArchiveImportRequest {
    @JsonProperty("destination_bucket_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> destinationBucketName = JsonField.missing();

    @JsonProperty("destination_file_name")
    private String destinationFileName;

    @JsonProperty("destination_file_path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> destinationFilePath = JsonField.missing();

    @JsonProperty("file_size")
    private Long fileSize;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PrepareArchiveImportRequest() {}

    private PrepareArchiveImportRequest(Builder builder) {
        this.destinationBucketName = builder.destinationBucketName;
        this.destinationFileName = builder.destinationFileName;
        this.destinationFilePath = builder.destinationFilePath;
        this.fileSize = builder.fileSize;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PrepareArchiveImportRequest}.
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
        builder.destinationBucketName = destinationBucketName;
        builder.destinationFileName = destinationFileName;
        builder.destinationFilePath = destinationFilePath;
        builder.fileSize = fileSize;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Staging bucket the archive object is uploaded to (same Harbor). Absent: the environment's
     * transit space.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> destinationBucketName() {
        return destinationBucketName.asOptional();
    }

    /**
     * The name of the archive file.
     *
     * @return the value, never null
     */
    public String destinationFileName() {
        return Utils.required(destinationFileName, "destination_file_name");
    }

    /**
     * Optional path prefix within the staging bucket. Refused with transit.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> destinationFilePath() {
        return destinationFilePath.asOptional();
    }

    /**
     * The size of the file in bytes — determines the upload strategy.
     *
     * @return the value, never null
     */
    public Long fileSize() {
        return Utils.required(fileSize, "file_size");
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
        PrepareArchiveImportRequest that = (PrepareArchiveImportRequest) o;
        return Objects.equals(destinationBucketName, that.destinationBucketName)
                && Objects.equals(destinationFileName, that.destinationFileName)
                && Objects.equals(destinationFilePath, that.destinationFilePath)
                && Objects.equals(fileSize, that.fileSize)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                destinationBucketName,
                destinationFileName,
                destinationFilePath,
                fileSize,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PrepareArchiveImportRequest{"
                + "destinationBucketName="
                + destinationBucketName
                + ", destinationFileName="
                + destinationFileName
                + ", destinationFilePath="
                + destinationFilePath
                + ", fileSize="
                + fileSize
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PrepareArchiveImportRequest}. */
    public static final class Builder {
        private JsonField<String> destinationBucketName = JsonField.missing();
        private String destinationFileName;
        private JsonField<String> destinationFilePath = JsonField.missing();
        private Long fileSize;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Staging bucket the archive object is uploaded to (same Harbor). Absent: the environment's
         * transit space.
         *
         * @param destinationBucketName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder destinationBucketName(String destinationBucketName) {
            this.destinationBucketName = JsonField.ofNullable(destinationBucketName);
            return this;
        }

        /**
         * The name of the archive file.
         *
         * @param destinationFileName the value
         * @return this builder
         */
        public Builder destinationFileName(String destinationFileName) {
            this.destinationFileName = destinationFileName;
            return this;
        }

        /**
         * Optional path prefix within the staging bucket. Refused with transit.
         *
         * @param destinationFilePath the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder destinationFilePath(String destinationFilePath) {
            this.destinationFilePath = JsonField.ofNullable(destinationFilePath);
            return this;
        }

        /**
         * The size of the file in bytes — determines the upload strategy.
         *
         * @param fileSize the value
         * @return this builder
         */
        public Builder fileSize(Long fileSize) {
            this.fileSize = fileSize;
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
         * The {@code PrepareArchiveImportRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PrepareArchiveImportRequest build() {
            Utils.checkRequired(destinationFileName, "destination_file_name");
            Utils.checkRequired(fileSize, "file_size");
            return new PrepareArchiveImportRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code PrepareArchiveImportRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PrepareArchiveImportRequest fromJson(String json) {
        return Utils.parse(json, PrepareArchiveImportRequest.class);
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
