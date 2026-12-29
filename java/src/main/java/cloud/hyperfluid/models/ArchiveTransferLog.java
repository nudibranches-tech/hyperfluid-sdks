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
 * An archive transfer of a bucket. It never carries an object key.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArchiveTransferLog {
    @JsonProperty("action")
    private ArchiveTransferAction action;

    @JsonProperty("actor")
    private String actor;

    @JsonProperty("bucket_name")
    private String bucketName;

    @JsonProperty("destination_is_transit")
    private Boolean destinationIsTransit;

    @JsonProperty("entry_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> entryCount = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("operation_id")
    private UUID operationId;

    @JsonProperty("organization_id")
    private UUID organizationId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArchiveTransferLog() {}

    private ArchiveTransferLog(Builder builder) {
        this.action = builder.action;
        this.actor = builder.actor;
        this.bucketName = builder.bucketName;
        this.destinationIsTransit = builder.destinationIsTransit;
        this.entryCount = builder.entryCount;
        this.harborId = builder.harborId;
        this.operationId = builder.operationId;
        this.organizationId = builder.organizationId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArchiveTransferLog}.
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
        builder.action = action;
        builder.actor = actor;
        builder.bucketName = bucketName;
        builder.destinationIsTransit = destinationIsTransit;
        builder.entryCount = entryCount;
        builder.harborId = harborId;
        builder.operationId = operationId;
        builder.organizationId = organizationId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public ArchiveTransferAction action() {
        return Utils.required(action, "action");
    }

    /**
     * The principal behind the transfer as <code>&lt;kind&gt;:&lt;console id&gt;</code> (<code>
     * user:&lt;uuid&gt;</code>, <code>service_account:&lt;uuid&gt;</code>), as <code>
     * VolumeLifecycleLog.actor</code>.
     *
     * @return the value, never null
     */
    public String actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * The bucket the transfer exports from or imports into.
     *
     * @return the value, never null
     */
    public String bucketName() {
        return Utils.required(bucketName, "bucket_name");
    }

    /**
     * Whether the archive object lives in the environment's transit bucket.
     *
     * @return the value, never null
     */
    public Boolean destinationIsTransit() {
        return Utils.required(destinationIsTransit, "destination_is_transit");
    }

    /**
     * The number of entries the transfer names, when it names them (a selection); absent for a
     * prefix or a whole bucket.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> entryCount() {
        return entryCount.asOptional();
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
        ArchiveTransferLog that = (ArchiveTransferLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(actor, that.actor)
                && Objects.equals(bucketName, that.bucketName)
                && Objects.equals(destinationIsTransit, that.destinationIsTransit)
                && Objects.equals(entryCount, that.entryCount)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(operationId, that.operationId)
                && Objects.equals(organizationId, that.organizationId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                actor,
                bucketName,
                destinationIsTransit,
                entryCount,
                harborId,
                operationId,
                organizationId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ArchiveTransferLog{"
                + "action="
                + action
                + ", actor="
                + actor
                + ", bucketName="
                + bucketName
                + ", destinationIsTransit="
                + destinationIsTransit
                + ", entryCount="
                + entryCount
                + ", harborId="
                + harborId
                + ", operationId="
                + operationId
                + ", organizationId="
                + organizationId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArchiveTransferLog}. */
    public static final class Builder {
        private ArchiveTransferAction action;
        private String actor;
        private String bucketName;
        private Boolean destinationIsTransit;
        private JsonField<Long> entryCount = JsonField.missing();
        private UUID harborId;
        private UUID operationId;
        private UUID organizationId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(ArchiveTransferAction action) {
            this.action = action;
            return this;
        }

        /**
         * The principal behind the transfer as <code>&lt;kind&gt;:&lt;console id&gt;</code> (<code>
         * user:&lt;uuid&gt;</code>, <code>service_account:&lt;uuid&gt;</code>), as <code>
         * VolumeLifecycleLog.actor</code>.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(String actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The bucket the transfer exports from or imports into.
         *
         * @param bucketName the value
         * @return this builder
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }

        /**
         * Whether the archive object lives in the environment's transit bucket.
         *
         * @param destinationIsTransit the value
         * @return this builder
         */
        public Builder destinationIsTransit(Boolean destinationIsTransit) {
            this.destinationIsTransit = destinationIsTransit;
            return this;
        }

        /**
         * The number of entries the transfer names, when it names them (a selection); absent for a
         * prefix or a whole bucket.
         *
         * @param entryCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entryCount(Long entryCount) {
            this.entryCount = JsonField.ofNullable(entryCount);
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
         * The {@code ArchiveTransferLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArchiveTransferLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(bucketName, "bucket_name");
            Utils.checkRequired(destinationIsTransit, "destination_is_transit");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(operationId, "operation_id");
            Utils.checkRequired(organizationId, "organization_id");
            return new ArchiveTransferLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArchiveTransferLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArchiveTransferLog fromJson(String json) {
        return Utils.parse(json, ArchiveTransferLog.class);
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
