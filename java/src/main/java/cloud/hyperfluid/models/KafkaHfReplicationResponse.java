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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class KafkaHfReplicationResponse {
    @JsonProperty("connectors")
    private List<ReplicationConnectorResponse> connectors;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("groups_pattern")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> groupsPattern = JsonField.missing();

    @JsonProperty("harbor_id")
    private UUID harborId;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> message = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("phase")
    private KafkaHfReplicationPhase phase;

    @JsonProperty("replication_factor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> replicationFactor = JsonField.missing();

    @JsonProperty("source_kafka_service_id")
    private UUID sourceKafkaServiceId;

    @JsonProperty("sync_group_offsets")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> syncGroupOffsets = JsonField.missing();

    @JsonProperty("target_kafka_service_id")
    private UUID targetKafkaServiceId;

    @JsonProperty("topics_exclude_pattern")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> topicsExcludePattern = JsonField.missing();

    @JsonProperty("topics_pattern")
    private String topicsPattern;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private KafkaHfReplicationResponse() {}

    private KafkaHfReplicationResponse(Builder builder) {
        this.connectors = Utils.copyList(builder.connectors);
        this.createdAt = builder.createdAt;
        this.groupsPattern = builder.groupsPattern;
        this.harborId = builder.harborId;
        this.id = builder.id;
        this.message = builder.message;
        this.name = builder.name;
        this.phase = builder.phase;
        this.replicationFactor = builder.replicationFactor;
        this.sourceKafkaServiceId = builder.sourceKafkaServiceId;
        this.syncGroupOffsets = builder.syncGroupOffsets;
        this.targetKafkaServiceId = builder.targetKafkaServiceId;
        this.topicsExcludePattern = builder.topicsExcludePattern;
        this.topicsPattern = builder.topicsPattern;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code KafkaHfReplicationResponse}.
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
        builder.connectors = Utils.mutableList(connectors);
        builder.createdAt = createdAt;
        builder.groupsPattern = groupsPattern;
        builder.harborId = harborId;
        builder.id = id;
        builder.message = message;
        builder.name = name;
        builder.phase = phase;
        builder.replicationFactor = replicationFactor;
        builder.sourceKafkaServiceId = sourceKafkaServiceId;
        builder.syncGroupOffsets = syncGroupOffsets;
        builder.targetKafkaServiceId = targetKafkaServiceId;
        builder.topicsExcludePattern = topicsExcludePattern;
        builder.topicsPattern = topicsPattern;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The MirrorMaker 2 connectors and their tasks, as the platform last reported them.
     *
     * @return the value, never null
     */
    public List<ReplicationConnectorResponse> connectors() {
        return Utils.required(connectors, "connectors");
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
     * The {@code groups_pattern} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> groupsPattern() {
        return groupsPattern.asOptional();
    }

    /**
     * The environment of the target cluster, where the replication lives.
     *
     * @return the value, never null
     */
    public UUID harborId() {
        return Utils.required(harborId, "harbor_id");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code message} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> message() {
        return message.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, never null
     */
    public KafkaHfReplicationPhase phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * As set; absent means the target's effective replication factor.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> replicationFactor() {
        return replicationFactor.asOptional();
    }

    /**
     * The {@code source_kafka_service_id} property.
     *
     * @return the value, never null
     */
    public UUID sourceKafkaServiceId() {
        return Utils.required(sourceKafkaServiceId, "source_kafka_service_id");
    }

    /**
     * As set; absent means the group offsets are synchronized.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> syncGroupOffsets() {
        return syncGroupOffsets.asOptional();
    }

    /**
     * The {@code target_kafka_service_id} property.
     *
     * @return the value, never null
     */
    public UUID targetKafkaServiceId() {
        return Utils.required(targetKafkaServiceId, "target_kafka_service_id");
    }

    /**
     * The {@code topics_exclude_pattern} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> topicsExcludePattern() {
        return topicsExcludePattern.asOptional();
    }

    /**
     * The {@code topics_pattern} property.
     *
     * @return the value, never null
     */
    public String topicsPattern() {
        return Utils.required(topicsPattern, "topics_pattern");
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
        KafkaHfReplicationResponse that = (KafkaHfReplicationResponse) o;
        return Objects.equals(connectors, that.connectors)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(groupsPattern, that.groupsPattern)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(id, that.id)
                && Objects.equals(message, that.message)
                && Objects.equals(name, that.name)
                && Objects.equals(phase, that.phase)
                && Objects.equals(replicationFactor, that.replicationFactor)
                && Objects.equals(sourceKafkaServiceId, that.sourceKafkaServiceId)
                && Objects.equals(syncGroupOffsets, that.syncGroupOffsets)
                && Objects.equals(targetKafkaServiceId, that.targetKafkaServiceId)
                && Objects.equals(topicsExcludePattern, that.topicsExcludePattern)
                && Objects.equals(topicsPattern, that.topicsPattern)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                connectors,
                createdAt,
                groupsPattern,
                harborId,
                id,
                message,
                name,
                phase,
                replicationFactor,
                sourceKafkaServiceId,
                syncGroupOffsets,
                targetKafkaServiceId,
                topicsExcludePattern,
                topicsPattern,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "KafkaHfReplicationResponse{"
                + "connectors="
                + connectors
                + ", createdAt="
                + createdAt
                + ", groupsPattern="
                + groupsPattern
                + ", harborId="
                + harborId
                + ", id="
                + id
                + ", message="
                + message
                + ", name="
                + name
                + ", phase="
                + phase
                + ", replicationFactor="
                + replicationFactor
                + ", sourceKafkaServiceId="
                + sourceKafkaServiceId
                + ", syncGroupOffsets="
                + syncGroupOffsets
                + ", targetKafkaServiceId="
                + targetKafkaServiceId
                + ", topicsExcludePattern="
                + topicsExcludePattern
                + ", topicsPattern="
                + topicsPattern
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link KafkaHfReplicationResponse}. */
    public static final class Builder {
        private List<ReplicationConnectorResponse> connectors;
        private OffsetDateTime createdAt;
        private JsonField<String> groupsPattern = JsonField.missing();
        private UUID harborId;
        private UUID id;
        private JsonField<String> message = JsonField.missing();
        private String name;
        private KafkaHfReplicationPhase phase;
        private JsonField<Integer> replicationFactor = JsonField.missing();
        private UUID sourceKafkaServiceId;
        private JsonField<Boolean> syncGroupOffsets = JsonField.missing();
        private UUID targetKafkaServiceId;
        private JsonField<String> topicsExcludePattern = JsonField.missing();
        private String topicsPattern;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The MirrorMaker 2 connectors and their tasks, as the platform last reported them.
         *
         * @param connectors the value
         * @return this builder
         */
        public Builder connectors(List<ReplicationConnectorResponse> connectors) {
            this.connectors = Utils.mutableList(connectors);
            return this;
        }

        /**
         * Adds an item to {@code connectors}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addConnectorsItem(ReplicationConnectorResponse item) {
            if (this.connectors == null) {
                this.connectors = new ArrayList<>();
            }
            this.connectors.add(item);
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
         * The {@code groups_pattern} property.
         *
         * @param groupsPattern the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder groupsPattern(String groupsPattern) {
            this.groupsPattern = JsonField.ofNullable(groupsPattern);
            return this;
        }

        /**
         * The environment of the target cluster, where the replication lives.
         *
         * @param harborId the value
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = harborId;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code message} property.
         *
         * @param message the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder message(String message) {
            this.message = JsonField.ofNullable(message);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(KafkaHfReplicationPhase phase) {
            this.phase = phase;
            return this;
        }

        /**
         * As set; absent means the target's effective replication factor.
         *
         * @param replicationFactor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder replicationFactor(Integer replicationFactor) {
            this.replicationFactor = JsonField.ofNullable(replicationFactor);
            return this;
        }

        /**
         * The {@code source_kafka_service_id} property.
         *
         * @param sourceKafkaServiceId the value
         * @return this builder
         */
        public Builder sourceKafkaServiceId(UUID sourceKafkaServiceId) {
            this.sourceKafkaServiceId = sourceKafkaServiceId;
            return this;
        }

        /**
         * As set; absent means the group offsets are synchronized.
         *
         * @param syncGroupOffsets the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder syncGroupOffsets(Boolean syncGroupOffsets) {
            this.syncGroupOffsets = JsonField.ofNullable(syncGroupOffsets);
            return this;
        }

        /**
         * The {@code target_kafka_service_id} property.
         *
         * @param targetKafkaServiceId the value
         * @return this builder
         */
        public Builder targetKafkaServiceId(UUID targetKafkaServiceId) {
            this.targetKafkaServiceId = targetKafkaServiceId;
            return this;
        }

        /**
         * The {@code topics_exclude_pattern} property.
         *
         * @param topicsExcludePattern the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder topicsExcludePattern(String topicsExcludePattern) {
            this.topicsExcludePattern = JsonField.ofNullable(topicsExcludePattern);
            return this;
        }

        /**
         * The {@code topics_pattern} property.
         *
         * @param topicsPattern the value
         * @return this builder
         */
        public Builder topicsPattern(String topicsPattern) {
            this.topicsPattern = topicsPattern;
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
         * The {@code KafkaHfReplicationResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public KafkaHfReplicationResponse build() {
            Utils.checkRequired(connectors, "connectors");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(harborId, "harbor_id");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(sourceKafkaServiceId, "source_kafka_service_id");
            Utils.checkRequired(targetKafkaServiceId, "target_kafka_service_id");
            Utils.checkRequired(topicsPattern, "topics_pattern");
            Utils.checkRequired(updatedAt, "updated_at");
            return new KafkaHfReplicationResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code KafkaHfReplicationResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static KafkaHfReplicationResponse fromJson(String json) {
        return Utils.parse(json, KafkaHfReplicationResponse.class);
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
