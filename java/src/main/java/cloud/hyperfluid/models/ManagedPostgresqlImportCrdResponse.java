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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ManagedPostgresqlImportCrdResponse {
    @JsonProperty("bucket_name")
    private String bucketName;

    @JsonProperty("cluster_name")
    private String clusterName;

    @JsonProperty("completed_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> completedAt = JsonField.missing();

    @JsonProperty("compression")
    private ManagedPostgresqlImportCompression compression;

    @JsonProperty("conditions")
    private List<ManagedPostgresqlImportCondition> conditions;

    @JsonProperty("error")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> error = JsonField.missing();

    @JsonProperty("error_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> errorCode = JsonField.missing();

    @JsonProperty("file_name")
    private String fileName;

    @JsonProperty("format")
    private ManagedPostgresqlImportFormat format;

    @JsonProperty("job_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> jobName = JsonField.missing();

    @JsonProperty("object_key")
    private String objectKey;

    @JsonProperty("phase")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ManagedPostgresqlImportPhase> phase = JsonField.missing();

    @JsonProperty("size_bytes")
    private Long sizeBytes;

    @JsonProperty("started_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> startedAt = JsonField.missing();

    @JsonProperty("user_name")
    private String userName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ManagedPostgresqlImportCrdResponse() {}

    private ManagedPostgresqlImportCrdResponse(Builder builder) {
        this.bucketName = builder.bucketName;
        this.clusterName = builder.clusterName;
        this.completedAt = builder.completedAt;
        this.compression = builder.compression;
        this.conditions = Utils.copyList(builder.conditions);
        this.error = builder.error;
        this.errorCode = builder.errorCode;
        this.fileName = builder.fileName;
        this.format = builder.format;
        this.jobName = builder.jobName;
        this.objectKey = builder.objectKey;
        this.phase = builder.phase;
        this.sizeBytes = builder.sizeBytes;
        this.startedAt = builder.startedAt;
        this.userName = builder.userName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ManagedPostgresqlImportCrdResponse}.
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
        builder.clusterName = clusterName;
        builder.completedAt = completedAt;
        builder.compression = compression;
        builder.conditions = Utils.mutableList(conditions);
        builder.error = error;
        builder.errorCode = errorCode;
        builder.fileName = fileName;
        builder.format = format;
        builder.jobName = jobName;
        builder.objectKey = objectKey;
        builder.phase = phase;
        builder.sizeBytes = sizeBytes;
        builder.startedAt = startedAt;
        builder.userName = userName;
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
     * The {@code cluster_name} property.
     *
     * @return the value, never null
     */
    public String clusterName() {
        return Utils.required(clusterName, "cluster_name");
    }

    /**
     * The {@code completed_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> completedAt() {
        return completedAt.asOptional();
    }

    /**
     * The {@code compression} property.
     *
     * @return the value, never null
     */
    public ManagedPostgresqlImportCompression compression() {
        return Utils.required(compression, "compression");
    }

    /**
     * The {@code conditions} property.
     *
     * @return the value, never null
     */
    public List<ManagedPostgresqlImportCondition> conditions() {
        return Utils.required(conditions, "conditions");
    }

    /**
     * The {@code error} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> error() {
        return error.asOptional();
    }

    /**
     * The {@code error_code} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> errorCode() {
        return errorCode.asOptional();
    }

    /**
     * The {@code file_name} property.
     *
     * @return the value, never null
     */
    public String fileName() {
        return Utils.required(fileName, "file_name");
    }

    /**
     * The {@code format} property.
     *
     * @return the value, never null
     */
    public ManagedPostgresqlImportFormat format() {
        return Utils.required(format, "format");
    }

    /**
     * The {@code job_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> jobName() {
        return jobName.asOptional();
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
     * The {@code phase} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ManagedPostgresqlImportPhase> phase() {
        return phase.asOptional();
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
     * The {@code started_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> startedAt() {
        return startedAt.asOptional();
    }

    /**
     * The {@code user_name} property.
     *
     * @return the value, never null
     */
    public String userName() {
        return Utils.required(userName, "user_name");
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
        ManagedPostgresqlImportCrdResponse that = (ManagedPostgresqlImportCrdResponse) o;
        return Objects.equals(bucketName, that.bucketName)
                && Objects.equals(clusterName, that.clusterName)
                && Objects.equals(completedAt, that.completedAt)
                && Objects.equals(compression, that.compression)
                && Objects.equals(conditions, that.conditions)
                && Objects.equals(error, that.error)
                && Objects.equals(errorCode, that.errorCode)
                && Objects.equals(fileName, that.fileName)
                && Objects.equals(format, that.format)
                && Objects.equals(jobName, that.jobName)
                && Objects.equals(objectKey, that.objectKey)
                && Objects.equals(phase, that.phase)
                && Objects.equals(sizeBytes, that.sizeBytes)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(userName, that.userName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bucketName,
                clusterName,
                completedAt,
                compression,
                conditions,
                error,
                errorCode,
                fileName,
                format,
                jobName,
                objectKey,
                phase,
                sizeBytes,
                startedAt,
                userName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ManagedPostgresqlImportCrdResponse{"
                + "bucketName="
                + bucketName
                + ", clusterName="
                + clusterName
                + ", completedAt="
                + completedAt
                + ", compression="
                + compression
                + ", conditions="
                + conditions
                + ", error="
                + error
                + ", errorCode="
                + errorCode
                + ", fileName="
                + fileName
                + ", format="
                + format
                + ", jobName="
                + jobName
                + ", objectKey="
                + objectKey
                + ", phase="
                + phase
                + ", sizeBytes="
                + sizeBytes
                + ", startedAt="
                + startedAt
                + ", userName="
                + userName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ManagedPostgresqlImportCrdResponse}. */
    public static final class Builder {
        private String bucketName;
        private String clusterName;
        private JsonField<String> completedAt = JsonField.missing();
        private ManagedPostgresqlImportCompression compression;
        private List<ManagedPostgresqlImportCondition> conditions;
        private JsonField<String> error = JsonField.missing();
        private JsonField<String> errorCode = JsonField.missing();
        private String fileName;
        private ManagedPostgresqlImportFormat format;
        private JsonField<String> jobName = JsonField.missing();
        private String objectKey;
        private JsonField<ManagedPostgresqlImportPhase> phase = JsonField.missing();
        private Long sizeBytes;
        private JsonField<String> startedAt = JsonField.missing();
        private String userName;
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
         * The {@code cluster_name} property.
         *
         * @param clusterName the value
         * @return this builder
         */
        public Builder clusterName(String clusterName) {
            this.clusterName = clusterName;
            return this;
        }

        /**
         * The {@code completed_at} property.
         *
         * @param completedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder completedAt(String completedAt) {
            this.completedAt = JsonField.ofNullable(completedAt);
            return this;
        }

        /**
         * The {@code compression} property.
         *
         * @param compression the value
         * @return this builder
         */
        public Builder compression(ManagedPostgresqlImportCompression compression) {
            this.compression = compression;
            return this;
        }

        /**
         * The {@code conditions} property.
         *
         * @param conditions the value
         * @return this builder
         */
        public Builder conditions(List<ManagedPostgresqlImportCondition> conditions) {
            this.conditions = Utils.mutableList(conditions);
            return this;
        }

        /**
         * Adds an item to {@code conditions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addConditionsItem(ManagedPostgresqlImportCondition item) {
            if (this.conditions == null) {
                this.conditions = new ArrayList<>();
            }
            this.conditions.add(item);
            return this;
        }

        /**
         * The {@code error} property.
         *
         * @param error the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder error(String error) {
            this.error = JsonField.ofNullable(error);
            return this;
        }

        /**
         * The {@code error_code} property.
         *
         * @param errorCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = JsonField.ofNullable(errorCode);
            return this;
        }

        /**
         * The {@code file_name} property.
         *
         * @param fileName the value
         * @return this builder
         */
        public Builder fileName(String fileName) {
            this.fileName = fileName;
            return this;
        }

        /**
         * The {@code format} property.
         *
         * @param format the value
         * @return this builder
         */
        public Builder format(ManagedPostgresqlImportFormat format) {
            this.format = format;
            return this;
        }

        /**
         * The {@code job_name} property.
         *
         * @param jobName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder jobName(String jobName) {
            this.jobName = JsonField.ofNullable(jobName);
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
         * The {@code phase} property.
         *
         * @param phase the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phase(ManagedPostgresqlImportPhase phase) {
            this.phase = JsonField.ofNullable(phase);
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
         * The {@code started_at} property.
         *
         * @param startedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder startedAt(String startedAt) {
            this.startedAt = JsonField.ofNullable(startedAt);
            return this;
        }

        /**
         * The {@code user_name} property.
         *
         * @param userName the value
         * @return this builder
         */
        public Builder userName(String userName) {
            this.userName = userName;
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
         * The {@code ManagedPostgresqlImportCrdResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ManagedPostgresqlImportCrdResponse build() {
            Utils.checkRequired(bucketName, "bucket_name");
            Utils.checkRequired(clusterName, "cluster_name");
            Utils.checkRequired(compression, "compression");
            Utils.checkRequired(conditions, "conditions");
            Utils.checkRequired(fileName, "file_name");
            Utils.checkRequired(format, "format");
            Utils.checkRequired(objectKey, "object_key");
            Utils.checkRequired(sizeBytes, "size_bytes");
            Utils.checkRequired(userName, "user_name");
            return new ManagedPostgresqlImportCrdResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ManagedPostgresqlImportCrdResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ManagedPostgresqlImportCrdResponse fromJson(String json) {
        return Utils.parse(json, ManagedPostgresqlImportCrdResponse.class);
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
