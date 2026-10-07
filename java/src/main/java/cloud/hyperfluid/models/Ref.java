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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * A reference to a file in a storage bucket This reference is created upon scanning a bucket and is
 * used to track the status of the file through the pipeline.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Ref {
    @JsonProperty("attempts")
    private Long attempts;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("error_message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> errorMessage = JsonField.missing();

    @JsonProperty("key")
    private String key;

    @JsonProperty("labels")
    private List<String> labels;

    @JsonProperty("locked_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> lockedAt = JsonField.missing();

    @JsonProperty("locked_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> lockedBy = JsonField.missing();

    @JsonProperty("pipeline_checksum")
    private String pipelineChecksum;

    @JsonProperty("pipeline_id")
    private UUID pipelineId;

    @JsonProperty("status")
    private RefStatus status;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Ref() {}

    private Ref(Builder builder) {
        this.attempts = builder.attempts;
        this.createdAt = builder.createdAt;
        this.errorMessage = builder.errorMessage;
        this.key = builder.key;
        this.labels = Utils.copyList(builder.labels);
        this.lockedAt = builder.lockedAt;
        this.lockedBy = builder.lockedBy;
        this.pipelineChecksum = builder.pipelineChecksum;
        this.pipelineId = builder.pipelineId;
        this.status = builder.status;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Ref}.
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
        builder.attempts = attempts;
        builder.createdAt = createdAt;
        builder.errorMessage = errorMessage;
        builder.key = key;
        builder.labels = Utils.mutableList(labels);
        builder.lockedAt = lockedAt;
        builder.lockedBy = lockedBy;
        builder.pipelineChecksum = pipelineChecksum;
        builder.pipelineId = pipelineId;
        builder.status = status;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code attempts} property.
     *
     * @return the value, never null
     */
    public Long attempts() {
        return Utils.required(attempts, "attempts");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code error_message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> errorMessage() {
        return errorMessage.asOptional();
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
     * ARN-style metadata accumulated per step for this ref. Append-only. Format <code>
     * hf:pipelines:{kind}[:{qualifier}]::{value}</code> — see <code>crate::models::labels</code>
     * for builders. Used by retriable steps to skip already-completed work and by routing steps to
     * record produced paths.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> labels() {
        return Optional.ofNullable(labels);
    }

    /**
     * The {@code locked_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> lockedAt() {
        return lockedAt.asOptional();
    }

    /**
     * The ID of the pipeline run that locked the reference This is used to track the progress of
     * the pipeline run If the pipeline run is unhealthy (missed a heartbeat), the reference will be
     * unlocked and the pipeline run will be considered failed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> lockedBy() {
        return lockedBy.asOptional();
    }

    /**
     * The {@code pipeline_checksum} property.
     *
     * @return the value, never null
     */
    public String pipelineChecksum() {
        return Utils.required(pipelineChecksum, "pipeline_checksum");
    }

    /**
     * The {@code pipeline_id} property.
     *
     * @return the value, never null
     */
    public UUID pipelineId() {
        return Utils.required(pipelineId, "pipeline_id");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public RefStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        Ref that = (Ref) o;
        return Objects.equals(attempts, that.attempts)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(errorMessage, that.errorMessage)
                && Objects.equals(key, that.key)
                && Objects.equals(labels, that.labels)
                && Objects.equals(lockedAt, that.lockedAt)
                && Objects.equals(lockedBy, that.lockedBy)
                && Objects.equals(pipelineChecksum, that.pipelineChecksum)
                && Objects.equals(pipelineId, that.pipelineId)
                && Objects.equals(status, that.status)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                attempts,
                createdAt,
                errorMessage,
                key,
                labels,
                lockedAt,
                lockedBy,
                pipelineChecksum,
                pipelineId,
                status,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Ref{"
                + "attempts="
                + attempts
                + ", createdAt="
                + createdAt
                + ", errorMessage="
                + errorMessage
                + ", key="
                + key
                + ", labels="
                + labels
                + ", lockedAt="
                + lockedAt
                + ", lockedBy="
                + lockedBy
                + ", pipelineChecksum="
                + pipelineChecksum
                + ", pipelineId="
                + pipelineId
                + ", status="
                + status
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Ref}. */
    public static final class Builder {
        private Long attempts;
        private OffsetDateTime createdAt;
        private JsonField<String> errorMessage = JsonField.missing();
        private String key;
        private List<String> labels;
        private JsonField<OffsetDateTime> lockedAt = JsonField.missing();
        private JsonField<UUID> lockedBy = JsonField.missing();
        private String pipelineChecksum;
        private UUID pipelineId;
        private RefStatus status;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code attempts} property.
         *
         * @param attempts the value
         * @return this builder
         */
        public Builder attempts(Long attempts) {
            this.attempts = attempts;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code error_message} property.
         *
         * @param errorMessage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = JsonField.ofNullable(errorMessage);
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
         * ARN-style metadata accumulated per step for this ref. Append-only. Format <code>
         * hf:pipelines:{kind}[:{qualifier}]::{value}</code> — see <code>crate::models::labels
         * </code> for builders. Used by retriable steps to skip already-completed work and by
         * routing steps to record produced paths.
         *
         * @param labels the value
         * @return this builder
         */
        public Builder labels(List<String> labels) {
            this.labels = Utils.mutableList(labels);
            return this;
        }

        /**
         * Adds an item to {@code labels}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLabelsItem(String item) {
            if (this.labels == null) {
                this.labels = new ArrayList<>();
            }
            this.labels.add(item);
            return this;
        }

        /**
         * The {@code locked_at} property.
         *
         * @param lockedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lockedAt(OffsetDateTime lockedAt) {
            this.lockedAt = JsonField.ofNullable(lockedAt);
            return this;
        }

        /**
         * The ID of the pipeline run that locked the reference This is used to track the progress
         * of the pipeline run If the pipeline run is unhealthy (missed a heartbeat), the reference
         * will be unlocked and the pipeline run will be considered failed.
         *
         * @param lockedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lockedBy(UUID lockedBy) {
            this.lockedBy = JsonField.ofNullable(lockedBy);
            return this;
        }

        /**
         * The {@code pipeline_checksum} property.
         *
         * @param pipelineChecksum the value
         * @return this builder
         */
        public Builder pipelineChecksum(String pipelineChecksum) {
            this.pipelineChecksum = pipelineChecksum;
            return this;
        }

        /**
         * The {@code pipeline_id} property.
         *
         * @param pipelineId the value
         * @return this builder
         */
        public Builder pipelineId(UUID pipelineId) {
            this.pipelineId = pipelineId;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(RefStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code Ref}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Ref build() {
            Utils.checkRequired(attempts, "attempts");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(pipelineChecksum, "pipeline_checksum");
            Utils.checkRequired(pipelineId, "pipeline_id");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(updatedAt, "updated_at");
            return new Ref(this);
        }
    }

    /**
     * Parse {@code json} as {@code Ref}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Ref fromJson(String json) {
        return Utils.parse(json, Ref.class);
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
