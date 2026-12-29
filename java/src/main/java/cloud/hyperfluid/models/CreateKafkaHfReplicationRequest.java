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
public final class CreateKafkaHfReplicationRequest {
    @JsonProperty("groups_pattern")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> groupsPattern = JsonField.missing();

    @JsonProperty("name")
    private String name;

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

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateKafkaHfReplicationRequest() {}

    private CreateKafkaHfReplicationRequest(Builder builder) {
        this.groupsPattern = builder.groupsPattern;
        this.name = builder.name;
        this.replicationFactor = builder.replicationFactor;
        this.sourceKafkaServiceId = builder.sourceKafkaServiceId;
        this.syncGroupOffsets = builder.syncGroupOffsets;
        this.targetKafkaServiceId = builder.targetKafkaServiceId;
        this.topicsExcludePattern = builder.topicsExcludePattern;
        this.topicsPattern = builder.topicsPattern;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateKafkaHfReplicationRequest}.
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
        builder.groupsPattern = groupsPattern;
        builder.name = name;
        builder.replicationFactor = replicationFactor;
        builder.sourceKafkaServiceId = sourceKafkaServiceId;
        builder.syncGroupOffsets = syncGroupOffsets;
        builder.targetKafkaServiceId = targetKafkaServiceId;
        builder.topicsExcludePattern = topicsExcludePattern;
        builder.topicsPattern = topicsPattern;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The consumer groups to replicate, in the grammar of <code>topics_pattern</code>. Absent:
     * none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> groupsPattern() {
        return groupsPattern.asOptional();
    }

    /**
     * A DNS label of at most 63 characters, unique in the environment.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * 1 to 10. Absent: the target's effective replication factor.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> replicationFactor() {
        return replicationFactor.asOptional();
    }

    /**
     * The cluster to replicate from: of the same organization, in this environment or another (then
     * the caller needs <code>kafka_hf_topic:read_messages</code> and <code>kafka_hf_access:create
     * </code> on it). In <code>grants</code> authorization mode.
     *
     * @return the value, never null
     */
    public UUID sourceKafkaServiceId() {
        return Utils.required(sourceKafkaServiceId, "source_kafka_service_id");
    }

    /**
     * Absent: true.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> syncGroupOffsets() {
        return syncGroupOffsets.asOptional();
    }

    /**
     * The cluster to replicate into: in this environment, in <code>grants</code> authorization
     * mode.
     *
     * @return the value, never null
     */
    public UUID targetKafkaServiceId() {
        return Utils.required(targetKafkaServiceId, "target_kafka_service_id");
    }

    /**
     * A regular expression of topics to leave out; the platform's internal topics are always left
     * out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> topicsExcludePattern() {
        return topicsExcludePattern.asOptional();
    }

    /**
     * <code>|</code>-separated terms, each a name of letters, digits, <code>.</code>, <code>_
     * </code> and <code>-</code>, optionally followed by <code>.*</code> (a prefix). Anything else
     * is a 422 <code>KAFKA_REPLICATION_PATTERN_UNSUPPORTED</code>.
     *
     * @return the value, never null
     */
    public String topicsPattern() {
        return Utils.required(topicsPattern, "topics_pattern");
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
        CreateKafkaHfReplicationRequest that = (CreateKafkaHfReplicationRequest) o;
        return Objects.equals(groupsPattern, that.groupsPattern)
                && Objects.equals(name, that.name)
                && Objects.equals(replicationFactor, that.replicationFactor)
                && Objects.equals(sourceKafkaServiceId, that.sourceKafkaServiceId)
                && Objects.equals(syncGroupOffsets, that.syncGroupOffsets)
                && Objects.equals(targetKafkaServiceId, that.targetKafkaServiceId)
                && Objects.equals(topicsExcludePattern, that.topicsExcludePattern)
                && Objects.equals(topicsPattern, that.topicsPattern)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                groupsPattern,
                name,
                replicationFactor,
                sourceKafkaServiceId,
                syncGroupOffsets,
                targetKafkaServiceId,
                topicsExcludePattern,
                topicsPattern,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateKafkaHfReplicationRequest{"
                + "groupsPattern="
                + groupsPattern
                + ", name="
                + name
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
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateKafkaHfReplicationRequest}. */
    public static final class Builder {
        private JsonField<String> groupsPattern = JsonField.missing();
        private String name;
        private JsonField<Integer> replicationFactor = JsonField.missing();
        private UUID sourceKafkaServiceId;
        private JsonField<Boolean> syncGroupOffsets = JsonField.missing();
        private UUID targetKafkaServiceId;
        private JsonField<String> topicsExcludePattern = JsonField.missing();
        private String topicsPattern;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The consumer groups to replicate, in the grammar of <code>topics_pattern</code>. Absent:
         * none.
         *
         * @param groupsPattern the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder groupsPattern(String groupsPattern) {
            this.groupsPattern = JsonField.ofNullable(groupsPattern);
            return this;
        }

        /**
         * A DNS label of at most 63 characters, unique in the environment.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * 1 to 10. Absent: the target's effective replication factor.
         *
         * @param replicationFactor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder replicationFactor(Integer replicationFactor) {
            this.replicationFactor = JsonField.ofNullable(replicationFactor);
            return this;
        }

        /**
         * The cluster to replicate from: of the same organization, in this environment or another
         * (then the caller needs <code>kafka_hf_topic:read_messages</code> and <code>
         * kafka_hf_access:create</code> on it). In <code>grants</code> authorization mode.
         *
         * @param sourceKafkaServiceId the value
         * @return this builder
         */
        public Builder sourceKafkaServiceId(UUID sourceKafkaServiceId) {
            this.sourceKafkaServiceId = sourceKafkaServiceId;
            return this;
        }

        /**
         * Absent: true.
         *
         * @param syncGroupOffsets the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder syncGroupOffsets(Boolean syncGroupOffsets) {
            this.syncGroupOffsets = JsonField.ofNullable(syncGroupOffsets);
            return this;
        }

        /**
         * The cluster to replicate into: in this environment, in <code>grants</code> authorization
         * mode.
         *
         * @param targetKafkaServiceId the value
         * @return this builder
         */
        public Builder targetKafkaServiceId(UUID targetKafkaServiceId) {
            this.targetKafkaServiceId = targetKafkaServiceId;
            return this;
        }

        /**
         * A regular expression of topics to leave out; the platform's internal topics are always
         * left out.
         *
         * @param topicsExcludePattern the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder topicsExcludePattern(String topicsExcludePattern) {
            this.topicsExcludePattern = JsonField.ofNullable(topicsExcludePattern);
            return this;
        }

        /**
         * <code>|</code>-separated terms, each a name of letters, digits, <code>.</code>, <code>_
         * </code> and <code>-</code>, optionally followed by <code>.*</code> (a prefix). Anything
         * else is a 422 <code>KAFKA_REPLICATION_PATTERN_UNSUPPORTED</code>.
         *
         * @param topicsPattern the value
         * @return this builder
         */
        public Builder topicsPattern(String topicsPattern) {
            this.topicsPattern = topicsPattern;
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
         * The {@code CreateKafkaHfReplicationRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateKafkaHfReplicationRequest build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(sourceKafkaServiceId, "source_kafka_service_id");
            Utils.checkRequired(targetKafkaServiceId, "target_kafka_service_id");
            Utils.checkRequired(topicsPattern, "topics_pattern");
            return new CreateKafkaHfReplicationRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateKafkaHfReplicationRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateKafkaHfReplicationRequest fromJson(String json) {
        return Utils.parse(json, CreateKafkaHfReplicationRequest.class);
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
