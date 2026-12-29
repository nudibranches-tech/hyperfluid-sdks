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
 * A copy or a move of selected objects. It counts them, and never lists their keys.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BucketTransferLog {
    @JsonProperty("actor")
    private String actor;

    @JsonProperty("bucket_name")
    private String bucketName;

    @JsonProperty("destination_bucket_name")
    private String destinationBucketName;

    @JsonProperty("destination_prefix")
    private String destinationPrefix;

    @JsonProperty("entry_count")
    private Long entryCount;

    @JsonProperty("error_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> errorCode = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("objects_copied")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> objectsCopied = JsonField.missing();

    @JsonProperty("objects_skipped")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> objectsSkipped = JsonField.missing();

    @JsonProperty("objects_unconfirmed")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> objectsUnconfirmed = JsonField.missing();

    @JsonProperty("on_conflict")
    private String onConflict;

    @JsonProperty("operation_id")
    private UUID operationId;

    @JsonProperty("organization_id")
    private UUID organizationId;

    @JsonProperty("result")
    private BucketTransferResult result;

    @JsonProperty("sources_deleted")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> sourcesDeleted = JsonField.missing();

    @JsonProperty("sources_kept")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> sourcesKept = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BucketTransferLog() {}

    private BucketTransferLog(Builder builder) {
        this.actor = builder.actor;
        this.bucketName = builder.bucketName;
        this.destinationBucketName = builder.destinationBucketName;
        this.destinationPrefix = builder.destinationPrefix;
        this.entryCount = builder.entryCount;
        this.errorCode = builder.errorCode;
        this.harborId = builder.harborId;
        this.objectsCopied = builder.objectsCopied;
        this.objectsSkipped = builder.objectsSkipped;
        this.objectsUnconfirmed = builder.objectsUnconfirmed;
        this.onConflict = builder.onConflict;
        this.operationId = builder.operationId;
        this.organizationId = builder.organizationId;
        this.result = builder.result;
        this.sourcesDeleted = builder.sourcesDeleted;
        this.sourcesKept = builder.sourcesKept;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BucketTransferLog}.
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
        builder.actor = actor;
        builder.bucketName = bucketName;
        builder.destinationBucketName = destinationBucketName;
        builder.destinationPrefix = destinationPrefix;
        builder.entryCount = entryCount;
        builder.errorCode = errorCode;
        builder.harborId = harborId;
        builder.objectsCopied = objectsCopied;
        builder.objectsSkipped = objectsSkipped;
        builder.objectsUnconfirmed = objectsUnconfirmed;
        builder.onConflict = onConflict;
        builder.operationId = operationId;
        builder.organizationId = organizationId;
        builder.result = result;
        builder.sourcesDeleted = sourcesDeleted;
        builder.sourcesKept = sourcesKept;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The principal behind the operation as <code>&lt;kind&gt;:&lt;console id&gt;</code>, as <code>
     * ArchiveTransferLog.actor</code>.
     *
     * @return the value, never null
     */
    public String actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * The bucket the objects are read from.
     *
     * @return the value, never null
     */
    public String bucketName() {
        return Utils.required(bucketName, "bucket_name");
    }

    /**
     * The {@code destination_bucket_name} property.
     *
     * @return the value, never null
     */
    public String destinationBucketName() {
        return Utils.required(destinationBucketName, "destination_bucket_name");
    }

    /**
     * The folder they are written under; <code>""</code> for the root of the bucket.
     *
     * @return the value, never null
     */
    public String destinationPrefix() {
        return Utils.required(destinationPrefix, "destination_prefix");
    }

    /**
     * The objects and folders the principal selected.
     *
     * @return the value, never null
     */
    public Long entryCount() {
        return Utils.required(entryCount, "entry_count");
    }

    /**
     * Why it failed, or what a completed one left undone.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> errorCode() {
        return errorCode.asOptional();
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The counts below are set once the operation ended.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> objectsCopied() {
        return objectsCopied.asOptional();
    }

    /**
     * The {@code objects_skipped} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> objectsSkipped() {
        return objectsSkipped.asOptional();
    }

    /**
     * The objects a copy or a move wrote without the storage confirming it. Their originals were
     * kept, and they count in none of the above.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> objectsUnconfirmed() {
        return objectsUnconfirmed.asOptional();
    }

    /**
     * <code>fail</code>, <code>skip</code> or <code>overwrite</code>.
     *
     * @return the value, never null
     */
    public String onConflict() {
        return Utils.required(onConflict, "on_conflict");
    }

    /**
     * The {@code operation_id} property.
     *
     * @return the value, never null
     */
    public UUID operationId() {
        return Utils.required(operationId, "operation_id");
    }

    /**
     * The {@code organization_id} property.
     *
     * @return the value, never null
     */
    public UUID organizationId() {
        return Utils.required(organizationId, "organization_id");
    }

    /**
     * The {@code result} property.
     *
     * @return the value, never null
     */
    public BucketTransferResult result() {
        return Utils.required(result, "result");
    }

    /**
     * The {@code sources_deleted} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> sourcesDeleted() {
        return sourcesDeleted.asOptional();
    }

    /**
     * The {@code sources_kept} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> sourcesKept() {
        return sourcesKept.asOptional();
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
        BucketTransferLog that = (BucketTransferLog) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(bucketName, that.bucketName)
                && Objects.equals(destinationBucketName, that.destinationBucketName)
                && Objects.equals(destinationPrefix, that.destinationPrefix)
                && Objects.equals(entryCount, that.entryCount)
                && Objects.equals(errorCode, that.errorCode)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(objectsCopied, that.objectsCopied)
                && Objects.equals(objectsSkipped, that.objectsSkipped)
                && Objects.equals(objectsUnconfirmed, that.objectsUnconfirmed)
                && Objects.equals(onConflict, that.onConflict)
                && Objects.equals(operationId, that.operationId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(result, that.result)
                && Objects.equals(sourcesDeleted, that.sourcesDeleted)
                && Objects.equals(sourcesKept, that.sourcesKept)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actor,
                bucketName,
                destinationBucketName,
                destinationPrefix,
                entryCount,
                errorCode,
                harborId,
                objectsCopied,
                objectsSkipped,
                objectsUnconfirmed,
                onConflict,
                operationId,
                organizationId,
                result,
                sourcesDeleted,
                sourcesKept,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "BucketTransferLog{"
                + "actor="
                + actor
                + ", bucketName="
                + bucketName
                + ", destinationBucketName="
                + destinationBucketName
                + ", destinationPrefix="
                + destinationPrefix
                + ", entryCount="
                + entryCount
                + ", errorCode="
                + errorCode
                + ", harborId="
                + harborId
                + ", objectsCopied="
                + objectsCopied
                + ", objectsSkipped="
                + objectsSkipped
                + ", objectsUnconfirmed="
                + objectsUnconfirmed
                + ", onConflict="
                + onConflict
                + ", operationId="
                + operationId
                + ", organizationId="
                + organizationId
                + ", result="
                + result
                + ", sourcesDeleted="
                + sourcesDeleted
                + ", sourcesKept="
                + sourcesKept
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BucketTransferLog}. */
    public static final class Builder {
        private String actor;
        private String bucketName;
        private String destinationBucketName;
        private String destinationPrefix;
        private Long entryCount;
        private JsonField<String> errorCode = JsonField.missing();
        private UUID harborId;
        private JsonField<Long> objectsCopied = JsonField.missing();
        private JsonField<Long> objectsSkipped = JsonField.missing();
        private JsonField<Long> objectsUnconfirmed = JsonField.missing();
        private String onConflict;
        private UUID operationId;
        private UUID organizationId;
        private BucketTransferResult result;
        private JsonField<Long> sourcesDeleted = JsonField.missing();
        private JsonField<Long> sourcesKept = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The principal behind the operation as <code>&lt;kind&gt;:&lt;console id&gt;</code>, as
         * <code>ArchiveTransferLog.actor</code>.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(String actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The bucket the objects are read from.
         *
         * @param bucketName the value
         * @return this builder
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }

        /**
         * The {@code destination_bucket_name} property.
         *
         * @param destinationBucketName the value
         * @return this builder
         */
        public Builder destinationBucketName(String destinationBucketName) {
            this.destinationBucketName = destinationBucketName;
            return this;
        }

        /**
         * The folder they are written under; <code>""</code> for the root of the bucket.
         *
         * @param destinationPrefix the value
         * @return this builder
         */
        public Builder destinationPrefix(String destinationPrefix) {
            this.destinationPrefix = destinationPrefix;
            return this;
        }

        /**
         * The objects and folders the principal selected.
         *
         * @param entryCount the value
         * @return this builder
         */
        public Builder entryCount(Long entryCount) {
            this.entryCount = entryCount;
            return this;
        }

        /**
         * Why it failed, or what a completed one left undone.
         *
         * @param errorCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = JsonField.ofNullable(errorCode);
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The counts below are set once the operation ended.
         *
         * @param objectsCopied the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder objectsCopied(Long objectsCopied) {
            this.objectsCopied = JsonField.ofNullable(objectsCopied);
            return this;
        }

        /**
         * The {@code objects_skipped} property.
         *
         * @param objectsSkipped the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder objectsSkipped(Long objectsSkipped) {
            this.objectsSkipped = JsonField.ofNullable(objectsSkipped);
            return this;
        }

        /**
         * The objects a copy or a move wrote without the storage confirming it. Their originals
         * were kept, and they count in none of the above.
         *
         * @param objectsUnconfirmed the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder objectsUnconfirmed(Long objectsUnconfirmed) {
            this.objectsUnconfirmed = JsonField.ofNullable(objectsUnconfirmed);
            return this;
        }

        /**
         * <code>fail</code>, <code>skip</code> or <code>overwrite</code>.
         *
         * @param onConflict the value
         * @return this builder
         */
        public Builder onConflict(String onConflict) {
            this.onConflict = onConflict;
            return this;
        }

        /**
         * The {@code operation_id} property.
         *
         * @param operationId the value
         * @return this builder
         */
        public Builder operationId(UUID operationId) {
            this.operationId = operationId;
            return this;
        }

        /**
         * The {@code organization_id} property.
         *
         * @param organizationId the value
         * @return this builder
         */
        public Builder organizationId(UUID organizationId) {
            this.organizationId = organizationId;
            return this;
        }

        /**
         * The {@code result} property.
         *
         * @param result the value
         * @return this builder
         */
        public Builder result(BucketTransferResult result) {
            this.result = result;
            return this;
        }

        /**
         * The {@code sources_deleted} property.
         *
         * @param sourcesDeleted the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sourcesDeleted(Long sourcesDeleted) {
            this.sourcesDeleted = JsonField.ofNullable(sourcesDeleted);
            return this;
        }

        /**
         * The {@code sources_kept} property.
         *
         * @param sourcesKept the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder sourcesKept(Long sourcesKept) {
            this.sourcesKept = JsonField.ofNullable(sourcesKept);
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
         * The {@code BucketTransferLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BucketTransferLog build() {
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(bucketName, "bucket_name");
            Utils.checkRequired(destinationBucketName, "destination_bucket_name");
            Utils.checkRequired(destinationPrefix, "destination_prefix");
            Utils.checkRequired(entryCount, "entry_count");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(onConflict, "on_conflict");
            Utils.checkRequired(operationId, "operation_id");
            Utils.checkRequired(organizationId, "organization_id");
            Utils.checkRequired(result, "result");
            return new BucketTransferLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code BucketTransferLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BucketTransferLog fromJson(String json) {
        return Utils.parse(json, BucketTransferLog.class);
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
